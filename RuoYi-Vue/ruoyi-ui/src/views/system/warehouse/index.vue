<template>
  <div class="app-container">
    <el-form
      :model="queryParams"
      ref="queryForm"
      size="small"
      :inline="true"
      v-show="showSearch"
      label-width="68px"
    >
      <el-form-item label="仓库名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入仓库名称"
          clearable
          @keyup.enter.native="handleQuery"
          style="width: 200px"
        />
      </el-form-item>
      <el-form-item label="负责人" prop="manager">
        <el-select
          v-model="queryParams.manager"
          placeholder="请选择负责人"
          clearable
          filterable
          style="width: 200px"
        >
          <el-option
            v-for="user in userList"
            :key="user.userId"
            :label="user.nickName"
            :value="user.userId"
          >
          </el-option>
        </el-select>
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
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:warehouse:add']"
          >新增</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:warehouse:edit']"
          >修改</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:warehouse:remove']"
          >删除</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:warehouse:export']"
          >导出</el-button
        >
      </el-col>
      <right-toolbar
        :showSearch.sync="showSearch"
        @queryTable="getList"
      ></right-toolbar>
    </el-row>

    <!-- 仓库流式布局展示 -->
    <div class="warehouse-container">
      <div
        v-for="warehouse in warehouseList"
        :key="warehouse.id"
        class="warehouse-card"
        @click="selectWarehouse(warehouse)"
        :class="{
          selected: selectedWarehouse && selectedWarehouse.id === warehouse.id,
        }"
      >
        <div class="warehouse-header">
          <h3 class="warehouse-name">{{ warehouse.name }}</h3>
          <span
            class="warehouse-status"
            :class="
              warehouse.status === '1' ? 'status-active' : 'status-inactive'
            "
          >
            {{ warehouse.status === "1" ? "启用" : "停用" }}
          </span>
        </div>

        <div class="warehouse-stats">
          <div class="stat-item">
            <div class="stat-label">可用金额</div>
            <div class="stat-value available-amount">
              ¥{{ warehouse.availableAmount || 0 }}
            </div>
          </div>

          <div class="stat-item">
            <div class="stat-label">票据金额</div>
            <div class="stat-value pending-amount">
              ¥{{ warehouse.ticketAmount || 0 }}
            </div>
          </div>

          <div class="stat-item">
            <div class="stat-label">票数量</div>
            <div class="stat-value ticket-count">
              {{ warehouse.ticketCount || 0 }} 张
            </div>
          </div>

          <div class="stat-item">
            <div class="stat-label">库存重量</div>
            <div class="stat-value stock-weight">
              {{ warehouse.totalStock || 0 }} 斤
            </div>
          </div>
        </div>

        <div class="warehouse-footer">
          <div class="manager-info">
            <i class="el-icon-user"></i> {{ warehouse.managerName || "未指定" }}
          </div>
          <div class="last-update">
            <i class="el-icon-time"></i> {{ formatDate(warehouse.updateTime) }}
          </div>
        </div>
      </div>

      <!-- 空状态提示 -->
      <div
        v-if="!warehouseList || warehouseList.length === 0"
        class="empty-state"
      >
        <i class="el-icon-folder-opened"></i>
        <p>暂无仓库数据</p>
      </div>
    </div>

    <!-- 分页 -->
    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改仓库对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="仓库名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入仓库名称" />
        </el-form-item>
        <el-form-item label="负责人" prop="managerId">
          <el-select
            v-model="form.managerId"
            placeholder="请选择负责人"
            filterable
            style="width: 100%"
          >
            <el-option
              v-for="user in userList"
              :key="user.userId"
              :label="user.nickName"
              :value="user.userId"
            >
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="微信" prop="wechatAmount">
          <el-input-number
            v-model="form.wechatAmount"
            :min="0"
            :precision="2"
            style="width: 100%"
            placeholder="请输入微信金额"
          />
        </el-form-item>
        <el-form-item label="现金" prop="cashAmount">
          <el-input-number
            v-model="form.cashAmount"
            :min="0"
            :precision="2"
            style="width: 100%"
            placeholder="请输入现金金额"
          />
        </el-form-item>
        <el-form-item label="票据金额" prop="ticketAmount">
          <el-input-number
            v-model="form.ticketAmount"
            :min="0"
            :precision="2"
            style="width: 100%"
            placeholder="请输入票据金额"
          />
        </el-form-item>
        <el-form-item label="票数量" prop="ticketCount">
          <el-input-number
            v-model="form.ticketCount"
            :min="0"
            style="width: 100%"
            placeholder="请输入票数量"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="1">启用</el-radio>
            <el-radio label="0">停用</el-radio>
          </el-radio-group>
        </el-form-item>

        <!-- 商品库存设置 -->
        <el-form-item label="初始库存">
          <el-button size="mini" @click="addStockItem" type="primary" plain
            >添加商品库存</el-button
          >
          <el-table
            :data="stockItems"
            style="margin-top: 10px"
            empty-text="暂无商品信息"
          >
            <el-table-column prop="goodsId" label="商品" width="250">
              <template slot-scope="scope">
                <el-select
                  v-model="scope.row.goodsId"
                  placeholder="请选择商品"
                  filterable
                  @change="handleGoodsChange(scope.row)"
                >
                  <el-option
                    v-for="goods in goodsList"
                    :key="goods.id"
                    :label="goods.name"
                    :value="goods.id"
                  >
                  </el-option>
                </el-select>
              </template>
            </el-table-column>
            <el-table-column prop="stock" label="数量" width="150">
              <template slot-scope="scope">
                <el-input-number
                  v-model="scope.row.stocks.stock"
                  :min="0"
                  :precision="0"
                  controls-position="right"
                ></el-input-number>
              </template>
            </el-table-column>
            <el-table-column label="单位" width="100">
              <template slot-scope="scope">
                {{ getGoodsUnit(scope.row.goodsId) }}
              </template>
            </el-table-column>
            <el-table-column label="操作" width="100">
              <template slot-scope="scope">
                <el-button
                  @click="removeStockItem(scope.$index)"
                  type="text"
                  size="small"
                  style="color: #f56c6c"
                  >删除</el-button
                >
              </template>
            </el-table-column>
          </el-table>
        </el-form-item>

        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="form.remark"
            type="textarea"
            placeholder="请输入内容"
            :rows="3"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listWarehouse,
  getWarehouse,
  delWarehouse,
  addWarehouse,
  updateWarehouse,
} from "@/api/system/warehouse";
import { listUser } from "@/api/system/user";
import { listGoods } from "@/api/system/goods";

export default {
  name: "Warehouse",
  data() {
    return {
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
      // 仓库表格数据
      warehouseList: [],
      // 当前选中的仓库
      selectedWarehouse: null,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 用户列表
      userList: [],
      // 商品列表
      goodsList: [],
      // 库存商品项
      stockItems: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 12, // 每页显示12个仓库卡片
        name: null,
        manager: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          { required: true, message: "仓库名称不能为空", trigger: "blur" },
        ],
        managerId: [
          { required: true, message: "负责人不能为空", trigger: "change" },
        ],
        wechatAmount: [
          { required: true, message: "微信不能为空", trigger: "blur" },
          {
            type: "number",
            min: 0,
            message: "微信不能为负数",
            trigger: "blur",
          },
        ],
        cashAmount: [
          { required: true, message: "现金不能为空", trigger: "blur" },
          {
            type: "number",
            min: 0,
            message: "金额不能为负数",
            trigger: "blur",
          },
        ],
        ticketAmount: [
          { required: true, message: "票据金额不能为空", trigger: "blur" },
          {
            type: "number",
            min: 0,
            message: "金额不能为负数",
            trigger: "blur",
          },
        ],
        ticketCount: [
          { required: true, message: "票数量不能为空", trigger: "blur" },
          {
            type: "number",
            min: 0,
            message: "票数量不能为负数",
            trigger: "blur",
          },
        ],
        status: [
          { required: true, message: "状态不能为空", trigger: "change" },
        ],
      },
    };
  },
  created() {
    this.getList();
    this.getUserList();
    this.getGoodsList();
  },
  methods: {
    /** 选择仓库 - 点击跳转到详情页 */
    selectWarehouse(warehouse) {
      this.$router.push(`/system/warehouse/detail/${warehouse.id}`);
    },
    /** 查询仓库列表 */
    getList() {
      this.loading = true;
      listWarehouse(this.queryParams).then((response) => {
        this.warehouseList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 获取用户信息 */
    getUserList() {
      listUser({ pageNum: 1, pageSize: 9999 }).then((response) => {
        this.userList = response.rows;
      });
    },
    /** 获取商品信息 */
    getGoodsList() {
      listGoods({ pageNum: 1, pageSize: 9999 }).then((response) => {
        this.goodsList = response.rows;
      });
    },
    /** 获取商品单位 */
    getGoodsUnit(goodsId) {
      const goods = this.goodsList.find((item) => item.id === goodsId);
      return goods ? goods.unit : "";
    },
    /** 添加库存商品项 */
    addStockItem() {
      this.stockItems.push({
        goodsId: null,
        stock: 0,
      });
    },
    /** 移除库存商品项 */
    removeStockItem(index) {
      this.stockItems.splice(index, 1);
    },
    /** 商品改变时的处理 */
    handleGoodsChange(row) {
      // 这里可以添加商品选择后的逻辑，比如自动填充单位等
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        name: null,
        managerId: null,
        cashAmount: 0,
        wechatAmount: 0,
        ticketAmount: 0,
        ticketCount: 0,
        status: "1",
        remark: null,
      };
      this.stockItems = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加仓库";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;
      getWarehouse(id).then((response) => {
        this.form = response.data;
        this.open = true;
        this.title = "修改仓库";
      });
    },
    /** 提交按钮 */
    async submitForm() {
      this.$refs["form"].validate(async (valid) => {
        if (valid) {
          try {
            // 构建库存对象列表
            const stocks = [];
            for (const item of this.stockItems) {
              if (item.goodsId && item.stock > 0) {
                stocks.push({
                  goodsId: item.goodsId,
                  stock: item.stock,
                });
              }
            }

            // 准备发送给后端的参数
            const requestData = {
              name: this.form.name,
              managerId: this.form.managerId,
              cashAmount: this.form.cashAmount,
              wechatAmount: this.form.wechatAmount,
              ticketAmount: this.form.ticketAmount,
              ticketCount: this.form.ticketCount,
              status: this.form.status,
              remark: this.form.remark,
              stocks: stocks,
            };

            if (this.form.id != null) {
              // 修改仓库
              await updateWarehouse(requestData);
              this.$modal.msgSuccess("修改成功");
            } else {
              // 新增仓库
              await addWarehouse(requestData);
              this.$modal.msgSuccess("新增成功");
            }

            this.open = false;
            this.getList();
          } catch (error) {
            console.error(error);
            this.$modal.msgError("操作失败：" + (error.message || "未知错误"));
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal
        .confirm('是否确认删除仓库编号为"' + ids + '"的数据项？')
        .then(function () {
          return delWarehouse(ids);
        })
        .then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        })
        .catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        "system/warehouse/export",
        {
          ...this.queryParams,
        },
        `warehouse_${new Date().getTime()}.xlsx`
      );
    },
    /** 选择仓库 */
    /** 选择仓库 - 点击跳转到详情页 */
    async selectWarehouse(warehouse) {
      try {
        // 确保ID是有效的数字
        const id = warehouse.id;
        if (!id) {
          this.$message.error("无效的仓库ID");
          return;
        }

        // 使用命名路由跳转
        await this.$router.push({
          name: "WarehouseDetail",
          params: { id: id.toString() },
        });
      } catch (error) {
        console.error("跳转到仓库详情页失败:", error);
        this.$message.error("页面跳转失败");
      }
    },
    /** 格式化日期 */
    formatDate(dateString) {
      if (!dateString) return "未知";
      const date = new Date(dateString);
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, "0");
      const day = String(date.getDate()).padStart(2, "0");
      return `${year}-${month}-${day}`;
    },
  },
};
</script>

<style scoped>
.app-container {
  padding: 20px;
}

.warehouse-container {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
  margin-top: 20px;
}

.warehouse-card {
  background: #ffffff;
  border: 1px solid #ebeef5;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.warehouse-card::before {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 4px;
  height: 100%;
  background: #409eff;
  transform: scaleY(0);
  transition: transform 0.3s ease;
}

.warehouse-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 20px 0 rgba(0, 0, 0, 0.15);
}

.warehouse-card:hover::before {
  transform: scaleY(1);
}

.warehouse-card.selected {
  border-color: #409eff;
  box-shadow: 0 4px 20px 0 rgba(64, 158, 255, 0.2);
}

.warehouse-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px dashed #ebeef5;
}

.warehouse-name {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

.warehouse-status {
  font-size: 12px;
  padding: 4px 8px;
  border-radius: 4px;
}

.status-active {
  background-color: #f0f9ff;
  color: #409eff;
  border: 1px solid #b3d8ff;
}

.status-inactive {
  background-color: #fdf6ec;
  color: #e6a23c;
  border: 1px solid #f5dab1;
}

.warehouse-stats {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 15px;
  margin-bottom: 15px;
}

.stat-item {
  text-align: center;
  padding: 10px;
  background-color: #f8f9fa;
  border-radius: 6px;
}

.stat-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 5px;
}

.stat-value {
  font-size: 16px;
  font-weight: 600;
}

.available-amount {
  color: #67c23a;
}

.pending-amount {
  color: #e6a23c;
}

.ticket-count {
  color: #409eff;
}

.stock-weight {
  color: #f56c6c;
}

.warehouse-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 10px;
  border-top: 1px dashed #ebeef5;
  font-size: 12px;
  color: #909399;
}

.manager-info,
.last-update {
  display: flex;
  align-items: center;
  gap: 4px;
}

.empty-state {
  grid-column: 1 / -1;
  text-align: center;
  padding: 60px 20px;
  color: #c0c4cc;
}

.empty-state i {
  font-size: 48px;
  margin-bottom: 10px;
}

.empty-state p {
  margin: 0;
  font-size: 16px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .warehouse-container {
    grid-template-columns: 1fr;
  }

  .warehouse-stats {
    grid-template-columns: 1fr;
    gap: 10px;
  }
}

@media (min-width: 769px) and (max-width: 1024px) {
  .warehouse-container {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>