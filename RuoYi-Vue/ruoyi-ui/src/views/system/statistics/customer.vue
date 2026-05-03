<template>
  <div class="app-container">
    <el-form
      :model="queryParams"
      ref="queryForm"
      size="small"
      :inline="true"
      v-show="showSearch"
      label-width="80px"
    >
      <el-form-item label="顾客姓名" prop="customerName">
        <el-input
          v-model="queryParams.customerName"
          placeholder="请输入顾客姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!-- 修改地区搜索为级联选择器 -->
      <el-form-item label="地区" prop="regionCode">
        <el-cascader
          v-model="queryParams.regionCode"
          :options="areaOptions"
          :props="areaProps"
          placeholder="请选择地区"
          clearable
          filterable
          size="small"
          @change="handleRegionChange"
        />
      </el-form-item>
      <el-form-item>
        <el-button
          type="primary"
          icon="el-icon-search"
          size="mini"
          @click="handleQuery"
          >搜索</el-button
        >
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery"
          >重置</el-button
        >
        <el-button
          v-if="orderColumn"
          icon="el-icon-close"
          size="mini"
          @click="resetSort"
          >取消排序</el-button
        >
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:customer:export']"
          >导出</el-button
        >
      </el-col>
      <right-toolbar
        :showSearch.sync="showSearch"
        @queryTable="getList"
      ></right-toolbar>
    </el-row>

    <!-- 统计汇总卡片 -->
    <el-row :gutter="20" class="mb8">
      <el-col :span="4">
        <div class="statistic-card">
          <div class="card-title">总消费金额</div>
          <div class="card-value">
            ¥{{ totalStatistics.totalMoney | currencyFilter }}
          </div>
        </div>
      </el-col>
      <el-col :span="4">
        <div class="statistic-card">
          <div class="card-title">未结算金额</div>
          <div class="card-value">
            ¥{{ totalStatistics.unsettledMoney | currencyFilter }}
          </div>
        </div>
      </el-col>
      <el-col :span="4">
        <div class="statistic-card">
          <div class="card-title">已结算金额</div>
          <div class="card-value">
            ¥{{ totalStatistics.settledMoney | currencyFilter }}
          </div>
        </div>
      </el-col>
      <el-col :span="4">
        <div class="statistic-card">
          <div class="card-title">总票数</div>
          <div class="card-value">{{ totalStatistics.totalTicket || 0 }}</div>
        </div>
      </el-col>
      <el-col :span="4">
        <div class="statistic-card">
          <div class="card-title">未结算票数</div>
          <div class="card-value">
            {{ totalStatistics.unsettledTicket || 0 }}
          </div>
        </div>
      </el-col>
      <el-col :span="4">
        <div class="statistic-card">
          <div class="card-title">已结算票数</div>
          <div class="card-value">{{ totalStatistics.settledTicket || 0 }}</div>
        </div>
      </el-col>
    </el-row>

    <el-table
      v-loading="loading"
      :data="statisticsList"
      @selection-change="handleSelectionChange"
      @sort-change="handleSort"
      :default-sort="{
        prop: orderColumn,
        order: isAsc === 'asc' ? 'ascending' : 'descending',
      }"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="顾客ID" align="center" prop="customerId" />
      <el-table-column label="顾客名称" align="center" prop="customerName" />
      <el-table-column
        label="总消费金额"
        align="center"
        prop="totalMoney"
        sortable="custom"
        :sort-orders="['ascending', 'descending']"
      >
        <template slot-scope="scope">
          <span>¥{{ scope.row.totalMoney | currencyFilter }}</span>
        </template>
      </el-table-column>
      <el-table-column
        label="未结算金额"
        align="center"
        prop="unsettledMoney"
        sortable="custom"
        :sort-orders="['ascending', 'descending']"
      >
        <template slot-scope="scope">
          <span>¥{{ scope.row.unsettledMoney | currencyFilter }}</span>
        </template>
      </el-table-column>
      <el-table-column
        label="已结算金额"
        align="center"
        prop="settledMoney"
        sortable="custom"
        :sort-orders="['ascending', 'descending']"
      >
        <template slot-scope="scope">
          <span>¥{{ scope.row.settledMoney | currencyFilter }}</span>
        </template>
      </el-table-column>
      <el-table-column
        label="总票数"
        align="center"
        prop="totalTicket"
        sortable="custom"
        :sort-orders="['ascending', 'descending']"
      />
      <el-table-column
        label="未结算票数"
        align="center"
        prop="unsettledTicket"
        sortable="custom"
        :sort-orders="['ascending', 'descending']"
      />
      <el-table-column
        label="已结算票数"
        align="center"
        prop="settledTicket"
        sortable="custom"
        :sort-orders="['ascending', 'descending']"
      />
      <el-table-column label="地区" align="center" prop="regionName" />
      <el-table-column
        label="操作"
        align="center"
        class-name="small-padding fixed-width"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
            v-hasPermi="['system:customer:view']"
            >查看</el-button
          >
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 查看顾客详情对话框 -->
    <el-dialog
      title="顾客详情"
      :visible.sync="open"
      width="600px"
      append-to-body
    >
      <el-form ref="form" :model="form" label-width="100px" size="mini">
        <el-form-item label="顾客ID：">{{ form.customerId }}</el-form-item>
        <el-form-item label="顾客名称：">{{ form.customerName }}</el-form-item>
        <el-form-item label="顾客状态：">
          <el-tag :type="getStatusType(form.status)" size="small">
            {{ getStatusLabel(form.status) }}
          </el-tag>
        </el-form-item>
        <el-form-item label="总消费金额："
          >¥{{ form.totalMoney | currencyFilter }}</el-form-item
        >
        <el-form-item label="未结算金额："
          >¥{{ form.unsettledMoney | currencyFilter }}</el-form-item
        >
        <el-form-item label="已结算金额："
          >¥{{ form.settledMoney | currencyFilter }}</el-form-item
        >
        <el-form-item label="总票数：">{{ form.totalTicket }}</el-form-item>
        <el-form-item label="未结算票数：">{{
          form.unsettledTicket
        }}</el-form-item>
        <el-form-item label="已结算票数：">{{
          form.settledTicket
        }}</el-form-item>
        <el-form-item label="地区：">{{ form.regionName }}</el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="open = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listCustomerStatistics,
  totalCustomerStatistics,
} from "@/api/system/customer";
import { listRegion } from "@/api/system/region";

export default {
  name: "CustomerStatistics",
  filters: {
    currencyFilter(value) {
      if (!value) return "0.00";
      return parseFloat(value).toFixed(2);
    },
  },
  data() {
    return {
      orderColumn: "", // 排序字段
      isAsc: "asc", // 排序方式：asc/desc
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 顾客统计表格数据
      statisticsList: [],
      // 统计汇总数据
      statistics: {
        totalMoney: 0,
        unsettledMoney: 0,
        settledMoney: 0,
        totalTicket: 0,
        unsettledTicket: 0,
        settledTicket: 0,
      },
      // 从接口获取的总体统计数据
      totalStatistics: {
        totalMoney: 0,
        unsettledMoney: 0,
        settledMoney: 0,
        totalTicket: 0,
        unsettledTicket: 0,
        settledTicket: 0,
      },
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 地区选项
      areaOptions: [],
      areaProps: {
        value: "code",
        label: "name",
        children: "children",
        checkStrictly: true, // 可以选择任意一级节点
      },
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        customerName: null,
        status: null,
        regionCode: null, // 改为regionCode
      },
      // 表单参数
      form: {},
    };
  },
  created() {
    this.getList();
    this.getTotalStatistics();
    this.loadAreaOptions();
  },
  methods: {
    /** 加载地区选项 */
    loadAreaOptions() {
      listRegion()
        .then((response) => {
          this.areaOptions = response.data || [];
        })
        .catch((error) => {
          console.error("加载地区数据失败:", error);
          this.$message.error("加载地区数据失败");
        });
    },

    /** 处理地区选择变化 */
    handleRegionChange(value) {
      // value是数组形式，取最后一个值作为实际的regionCode
      if (value && value.length > 0) {
        this.queryParams.regionCode = value[value.length - 1];
      } else {
        this.queryParams.regionCode = null;
      }
    },

    /** 处理排序 */
    handleSort(column) {
      // 如果点击的是同一个列，则切换排序方向
      if (this.orderColumn === column.prop) {
        this.isAsc = this.isAsc === "asc" ? "desc" : "asc";
      } else {
        // 点击新列，默认升序
        this.orderColumn = column.prop;
        this.isAsc = "asc";
      }

      // 重新获取列表数据
      this.getList();
    },

    /** 重置排序 */
    resetSort() {
      this.orderColumn = "";
      this.isAsc = "asc";
      this.getList();
    },

    /** 查询顾客统计列表 */
    getList() {
      this.loading = true;

      // 处理地区参数
      const params = {
        ...this.queryParams,
        orderColumn: this.orderColumn,
        isAsc: this.orderColumn ? this.isAsc : undefined,
      };

      listCustomerStatistics(params).then((response) => {
        this.statisticsList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },

    /** 查询总体统计数据 */
    getTotalStatistics() {
      totalCustomerStatistics(this.queryParams).then((response) => {
        this.totalStatistics = response.data || {
          totalMoney: 0,
          unsettledMoney: 0,
          settledMoney: 0,
          totalTicket: 0,
          unsettledTicket: 0,
          settledTicket: 0,
        };
      });
    },

    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
      this.getTotalStatistics(); // 同时更新汇总数据
    },

    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      // 重置地区选择器
      this.$nextTick(() => {
        this.queryParams.regionCode = null;
      });
      this.handleQuery();
    },

    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.customerId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },

    /** 查看按钮操作 */
    handleView(row) {
      this.form = Object.assign({}, row);
      this.open = true;
    },

    /** 导出按钮操作 */
    handleExport() {
      this.download(
        "system/customer/statistics/export",
        {
          ...this.queryParams,
          orderColumn: this.orderColumn, // Add sorting field
          isAsc: this.isAsc,
        },
        `customer_statistics_${new Date().getTime()}.xlsx`
      );
    },

    /** 获取状态标签 */
    getStatusLabel(status) {
      switch (status) {
        case "1":
          return "在卖";
        case "2":
          return "未上";
        case "3":
          return "未卖";
        default:
          return "未知";
      }
    },

    /** 获取状态类型 */
    getStatusType(status) {
      switch (status) {
        case "1":
          return "success";
        case "2":
          return "warning";
        case "3":
          return "info";
        default:
          return "info";
      }
    },
  },
};
</script>

<style lang="scss" scoped>
.app-container {
  padding: 20px;
}

.statistic-card {
  background: #ffffff;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  padding: 15px;
  text-align: center;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);

  .card-title {
    font-size: 14px;
    color: #909399;
    margin-bottom: 5px;
  }

  .card-value {
    font-size: 20px;
    font-weight: bold;
    color: #303133;
  }
}

.mb8 {
  margin-bottom: 15px;
}

.el-row {
  margin-bottom: 20px;
}
</style>