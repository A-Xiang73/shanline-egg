<template>
  <div class="app-container">
    <div class="header-section">
      <el-page-header @back="goBack" :content="`${warehouseName} - 操作日志`" />
    </div>

    <el-table v-loading="loading" :data="logList" style="width: 100%">
      <el-table-column prop="action" label="操作类型" width="120">
        <template slot-scope="scope">
          <el-tag :type="getActionType(scope.row.action)">
            <i :class="getLogIcon(scope.row.action)"></i>
            {{ scope.row.action }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="operator" label="操作人" width="120" />
      <el-table-column prop="details" label="操作详情" />
      <el-table-column prop="createTime" label="操作时间" width="180">
        <template slot-scope="scope">
          {{ parseTime(scope.row.createTime) }}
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
  </div>
</template>

<script>
import { listOperationLog } from "@/api/system/warehouse/loglist";
import { getWarehouse } from "@/api/system/warehouse";

export default {
  name: "WarehouseLogList",
  data() {
    return {
      warehouseId: null,
      warehouseName: "",
      loading: true,
      logList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        warehouseId: null,
      },
    };
  },
  created() {
    this.warehouseId = this.$route.params.id;
    this.queryParams.warehouseId = this.warehouseId;
    this.getWarehouseInfo();
    this.getList();
  },
  methods: {
    async getWarehouseInfo() {
      try {
        const response = await getWarehouse(this.warehouseId);
        this.warehouseName = response.data.name;
      } catch (error) {
        console.error("获取仓库信息失败：", error);
      }
    },

    getList() {
      this.loading = true;
      listOperationLog(this.queryParams)
        .then((response) => {
          this.logList = response.rows;
          this.total = response.total;
          this.loading = false;
        })
        .catch((error) => {
          console.error("获取日志列表失败：", error);
          this.loading = false;
        });
    },

    getActionType(action) {
      if (action.includes("新增")) return "success";
      if (action.includes("修改")) return "warning";
      if (action.includes("删除")) return "danger";
      if (action.includes("入库") || action.includes("出库")) return "primary";
      return "info";
    },

    getLogIcon(action) {
      if (action.includes("新增")) return "el-icon-circle-plus-outline";
      if (action.includes("修改")) return "el-icon-edit-outline";
      if (action.includes("删除")) return "el-icon-delete";
      if (action.includes("入库")) return "el-icon-top";
      if (action.includes("出库")) return "el-icon-bottom";
      return "el-icon-tickets";
    },

    goBack() {
      this.$router.go(-1);
    },
  },
};
</script>