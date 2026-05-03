<template>
  <div class="app-container">
    <div class="header-section">
      <el-page-header @back="goBack" content="仓库详情" />
      <h2 class="warehouse-name">{{ warehouseInfo.name }}</h2>
    </div>

    <div class="content-wrapper">
      <!-- 总盒子 -->
      <div class="main-content-container">
        <div class="warehouse-info">
          <div class="warehouse-stats">
            <div class="stat-card">
              <div class="stat-label">可用总金额</div>
              <div class="stat-value amount-total">
                <span>¥{{ warehouseInfo.availableAmount || 0 }}</span>
              </div>
            </div>

            <div class="stat-card">
              <div class="stat-label">现金金额</div>
              <div class="stat-value amount-cash">
                <span v-if="!editMode.cashAmount"
                  >¥{{ warehouseInfo.cashAmount || 0 }}</span
                >
                <div v-else class="edit-container">
                  <el-input-number
                    v-model="tempValues.cashAmountChange"
                    :precision="2"
                    :step="1"
                    :min="-warehouseInfo.cashAmount"
                    class="edit-input"
                    placeholder="输入变更金额"
                  />
                  <el-input
                    v-model="tempValues.cashAmountRemark"
                    type="textarea"
                    :rows="2"
                    placeholder="请输入变更备注"
                    maxlength="200"
                    show-word-limit
                    class="remark-input mt-10"
                  />
                </div>
                <el-button
                  v-if="!editMode.cashAmount"
                  icon="el-icon-edit"
                  size="mini"
                  type="text"
                  @click="enableEdit('cashAmount')"
                  class="edit-btn"
                />
                <div v-if="editMode.cashAmount" class="edit-actions">
                  <el-button
                    size="mini"
                    type="success"
                    @click="confirmEdit('cashAmount')"
                    :disabled="!isAmountValid('cashAmountChange')"
                    >确认</el-button
                  >
                  <el-button size="mini" @click="cancelEdit('cashAmount')"
                    >取消</el-button
                  >
                </div>
              </div>
            </div>

            <div class="stat-card">
              <div class="stat-label">微信金额</div>
              <div class="stat-value amount-wechat">
                <span v-if="!editMode.wechatAmount"
                  >¥{{ warehouseInfo.wechatAmount || 0 }}</span
                >
                <div v-else class="edit-container">
                  <el-input-number
                    v-model="tempValues.wechatAmountChange"
                    :precision="2"
                    :step="1"
                    :min="-warehouseInfo.wechatAmount"
                    class="edit-input"
                    placeholder="输入变更金额"
                  />
                  <el-input
                    v-model="tempValues.wechatAmountRemark"
                    type="textarea"
                    :rows="2"
                    placeholder="请输入变更备注"
                    maxlength="200"
                    show-word-limit
                    class="remark-input mt-10"
                  />
                </div>
                <el-button
                  v-if="!editMode.wechatAmount"
                  icon="el-icon-edit"
                  size="mini"
                  type="text"
                  @click="enableEdit('wechatAmount')"
                  class="edit-btn"
                />
                <div v-if="editMode.wechatAmount" class="edit-actions">
                  <el-button
                    size="mini"
                    type="success"
                    @click="confirmEdit('wechatAmount')"
                    :disabled="!isAmountValid('wechatAmountChange')"
                    >确认</el-button
                  >
                  <el-button size="mini" @click="cancelEdit('wechatAmount')"
                    >取消</el-button
                  >
                </div>
              </div>
            </div>

            <div class="stat-card">
              <div class="stat-label">票据数量</div>
              <div class="stat-value ticket-count">
                <span v-if="!editMode.ticketCount"
                  >{{ warehouseInfo.ticketCount || 0 }} 张</span
                >
                <div v-else class="edit-container">
                  <el-input-number
                    v-model="tempValues.ticketCountChange"
                    :step="1"
                    :min="-warehouseInfo.ticketCount"
                    class="edit-input"
                    placeholder="输入变更数量"
                  />
                  <el-input
                    v-model="tempValues.ticketCountRemark"
                    type="textarea"
                    :rows="2"
                    placeholder="请输入变更备注"
                    maxlength="200"
                    show-word-limit
                    class="remark-input mt-10"
                  />
                </div>
                <el-button
                  v-if="!editMode.ticketCount"
                  icon="el-icon-edit"
                  size="mini"
                  type="text"
                  @click="enableEdit('ticketCount')"
                  class="edit-btn"
                />
                <div v-if="editMode.ticketCount" class="edit-actions">
                  <el-button
                    size="mini"
                    type="success"
                    @click="confirmEdit('ticketCount')"
                    :disabled="!isNumberValid('ticketCountChange')"
                    >确认</el-button
                  >
                  <el-button size="mini" @click="cancelEdit('ticketCount')"
                    >取消</el-button
                  >
                </div>
              </div>
            </div>

            <div class="stat-card">
              <div class="stat-label">票据金额</div>
              <div class="stat-value ticket-amount">
                <span v-if="!editMode.ticketAmount"
                  >¥{{ warehouseInfo.ticketAmount || 0 }}</span
                >
                <div v-else class="edit-container">
                  <el-input-number
                    v-model="tempValues.ticketAmountChange"
                    :precision="2"
                    :step="1"
                    :min="-warehouseInfo.ticketAmount"
                    class="edit-input"
                    placeholder="输入变更金额"
                  />
                  <el-input
                    v-model="tempValues.ticketAmountRemark"
                    type="textarea"
                    :rows="2"
                    placeholder="请输入变更备注"
                    maxlength="200"
                    show-word-limit
                    class="remark-input mt-10"
                  />
                </div>
                <el-button
                  v-if="!editMode.ticketAmount"
                  icon="el-icon-edit"
                  size="mini"
                  type="text"
                  @click="enableEdit('ticketAmount')"
                  class="edit-btn"
                />
                <div v-if="editMode.ticketAmount" class="edit-actions">
                  <el-button
                    size="mini"
                    type="success"
                    @click="confirmEdit('ticketAmount')"
                    :disabled="!isAmountValid('ticketAmountChange')"
                    >确认</el-button
                  >
                  <el-button size="mini" @click="cancelEdit('ticketAmount')"
                    >取消</el-button
                  >
                </div>
              </div>
            </div>
          </div>
        </div>

        <div class="content-inner-wrapper">
          <div class="inventory-section">
            <div class="section-header">
              <h3 class="section-title">库存信息</h3>
              <div class="section-controls">
                <el-button size="small" @click="refreshGoodsList"
                  >刷新</el-button
                >
              </div>
            </div>
            <div class="inventory-summary">
              <div class="summary-item">
                <span class="summary-label">库存总数量：</span>
                <span class="summary-value"
                  >{{ warehouseInfo.totalStock || 0 }}斤</span
                >
              </div>
            </div>

            <div class="goods-list">
              <div
                class="goods-card"
                v-for="goods in goodsList"
                :key="goods.id"
              >
                <div class="goods-header">
                  <div class="goods-name">
                    {{ goods.goodsName || goods.name }}
                  </div>
                  <div class="goods-actions">
                    <el-button
                      v-if="!goods.editQuantity"
                      icon="el-icon-edit"
                      size="mini"
                      type="text"
                      @click="enableEditQuantity(goods)"
                    />
                    <div v-else class="quantity-edit-actions">
                      <el-button
                        size="mini"
                        type="success"
                        @click="confirmEditQuantity(goods)"
                        :disabled="!isNumberValid('tempQuantityChange', goods)"
                        >确认</el-button
                      >
                      <el-button size="mini" @click="cancelEditQuantity(goods)"
                        >取消</el-button
                      >
                    </div>
                  </div>
                </div>

                <div class="goods-details">
                  <div class="goods-detail-row">
                    <span class="goods-quantity">
                      <span v-if="!goods.editQuantity"
                        >数量：{{ goods.stock || 0 }}</span
                      >
                      <div v-else class="quantity-edit-container">
                        <el-input-number
                          v-model="goods.tempQuantityChange"
                          :step="1"
                          :min="-goods.stock || -goods.quantity || 0"
                          size="small"
                          class="quantity-input"
                          placeholder="输入变更数量"
                        />
                        <el-input
                          v-model="goods.tempQuantityRemark"
                          type="textarea"
                          :rows="2"
                          size="small"
                          placeholder="请输入变更备注"
                          maxlength="200"
                          show-word-limit
                          class="remark-input mt-10"
                        />
                      </div>
                    </span>
                    <span class="goods-unit"
                      >单位：{{ goods.unit || "斤" }}</span
                    >
                  </div>

                  <!-- <div class="goods-actions-row" v-if="goods.editQuantity">
                    <el-popconfirm
                      title="确定要删除这个商品吗？"
                      @confirm="deleteGoods(goods.id)"
                    >
                      <el-button slot="reference" size="mini" type="danger"
                        >删除</el-button
                      >
                    </el-popconfirm>
                  </div> -->
                </div>
              </div>

              <!-- 新增库存 -->
              <div class="add-stock-section">
                <el-divider content-position="left">新增库存</el-divider>
                <el-form
                  :model="newStock"
                  :rules="stockRules"
                  ref="newStockForm"
                  label-width="80px"
                  size="small"
                >
                  <el-form-item label="商品" prop="goodsId">
                    <el-select
                      v-model="newStock.goodsId"
                      placeholder="请选择商品"
                      filterable
                    >
                      <el-option
                        v-for="goods in allGoodsList"
                        :key="goods.id"
                        :label="goods.name"
                        :value="goods.id"
                      >
                      </el-option>
                    </el-select>
                  </el-form-item>

                  <el-form-item label="数量" prop="stock">
                    <el-input-number
                      v-model="newStock.stock"
                      :min="1"
                      :step="1"
                      placeholder="请输入数量"
                    ></el-input-number>
                  </el-form-item>

                  <el-form-item label="备注" prop="remark">
                    <el-input
                      v-model="newStock.remark"
                      type="textarea"
                      :rows="2"
                      placeholder="请输入备注"
                    ></el-input>
                  </el-form-item>

                  <el-form-item>
                    <el-button type="primary" @click="addNewStock"
                      >添加库存</el-button
                    >
                    <el-button @click="cancelAddStock">取消</el-button>
                  </el-form-item>
                </el-form>
              </div>

              <!-- 空状态 -->
              <div v-if="goodsList.length === 0" class="empty-goods">
                <i class="el-icon-box"></i>
                <p>暂无库存商品</p>
              </div>
            </div>
          </div>

          <!-- 操作日志侧边栏 -->
          <div class="log-sidebar">
            <div class="log-header">
              <h4>操作日志</h4>
              <el-button size="mini" @click="showAllLogs" type="text"
                >查看更多</el-button
              >
            </div>
            <div class="log-content">
              <div
                v-for="log in recentLogs"
                :key="log.id"
                class="log-item"
                :class="{ 'log-item-first': log === recentLogs[0] }"
              >
                <div class="log-icon">
                  <i :class="getLogIcon(log.action)"></i>
                </div>
                <div class="log-info">
                  <div class="log-action">{{ log.action }}</div>
                  <div class="log-user">{{ log.operator }}</div>
                  <div class="log-time">{{ formatTime(log.createTime) }}</div>
                </div>
              </div>

              <div v-if="recentLogs.length === 0" class="empty-log">
                <i class="el-icon-document"></i>
                <p>暂无操作日志</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 二次确认弹窗 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="confirmDialogVisible"
      width="40%"
      :before-close="handleCloseConfirmDialog"
    >
      <div>
        <p><strong>当前值：</strong>{{ dialogCurrentValue }}</p>
        <p><strong>变更值：</strong>{{ dialogChangeValue }}</p>
        <p><strong>变更后值：</strong>{{ dialogNewValue }}</p>
        <p><strong>变更备注：</strong>{{ dialogRemark }}</p>
        <p class="warning-text">
          <strong>注意：</strong>此操作不可逆，请确认后再提交！
        </p>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="handleCloseConfirmDialog">取 消</el-button>
        <el-button type="primary" @click="submitEdit">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { getWarehouse, accountEdit, stockEdit } from "@/api/system/warehouse";
import {
  listGoods,
  updateGoods,
  deleteGoods as apiDeleteGoods,
} from "@/api/system/goods";
import { listOperationLog } from "@/api/system/warehouse/loglist";
import { addStock } from "@/api/system/stock";

export default {
  name: "WarehouseDetail",
  data() {
    return {
      warehouseId: null,
      warehouseInfo: {},
      goodsList: [],
      allGoodsList: [], // 所有商品列表，用于新增库存
      recentLogs: [],
      editMode: {
        cashAmount: false,
        wechatAmount: false,
        ticketCount: false,
        ticketAmount: false,
      },
      tempValues: {
        cashAmountChange: 0,
        cashAmountRemark: "",
        wechatAmountChange: 0,
        wechatAmountRemark: "",
        ticketCountChange: 0,
        ticketCountRemark: "",
        ticketAmountChange: 0,
        ticketAmountRemark: "",
      },
      confirmDialogVisible: false,
      dialogType: "",
      dialogGoods: null,
      dialogTitle: "",
      dialogCurrentValue: "",
      dialogChangeValue: "",
      dialogNewValue: "",
      dialogRemark: "",
      newStock: {
        goodsId: null,
        stock: 0,
        remark: "",
      },
      stockRules: {
        goodsId: [{ required: true, message: "请选择商品", trigger: "change" }],
        stock: [
          { required: true, message: "请输入数量", trigger: "blur" },
          { type: "number", min: 1, message: "数量必须大于0", trigger: "blur" },
        ],
      },
    };
  },
  computed: {},
  created() {
    this.warehouseId = this.$route.params.id;
    this.fetchAllGoodsList(); // 获取所有商品列表
    this.fetchWarehouseDetail();
    // this.fetchGoodsList();
    this.fetchRecentLogs();
  },
  methods: {
    // 获取仓库详情
    async fetchWarehouseDetail() {
      try {
        const response = await getWarehouse(this.warehouseId);
        this.warehouseInfo = response.data || {};

        // 如果有stocks数据，则使用stocks中的库存数据
        if (response.data.stocks && Array.isArray(response.data.stocks)) {
          // 使用stocks来填充库存
          this.goodsList = response.data.stocks.map((stock) => ({
            id: stock.id,
            houseId: stock.houseId,
            goodsId: stock.goodsId,
            goodsName: stock.goodsName,
            stock: parseFloat(stock.stock) || 0,
            unit: stock.unit || "斤",
            // 为编辑功能添加临时属性
            editQuantity: false,
            tempQuantityChange: 0,
            tempQuantityRemark: "",
          }));
        }

        // 初始化临时值
        this.resetTempValues();
      } catch (error) {
        console.error("获取仓库详情失败：", error);
        this.$message.error("获取仓库详情失败");
      }
    },

    // 获取所有商品列表（用于新增库存）
    async fetchAllGoodsList() {
      try {
        const response = await listGoods({});
        this.allGoodsList = response.rows || [];
      } catch (error) {
        console.error("获取商品列表失败：", error);
        this.$message.error("获取商品列表失败");
      }
    },

    // 重置临时值
    resetTempValues() {
      this.tempValues.cashAmountChange = 0;
      this.tempValues.cashAmountRemark = "";
      this.tempValues.wechatAmountChange = 0;
      this.tempValues.wechatAmountRemark = "";
      this.tempValues.ticketCountChange = 0;
      this.tempValues.ticketCountRemark = "";
      this.tempValues.ticketAmountChange = 0;
      this.tempValues.ticketAmountRemark = "";
    },

    // 获取商品列表
    async fetchGoodsList() {
      try {
        // 如果已经在fetchWarehouseDetail中获取了商品信息，则不需要再次请求
        if (this.goodsList.length > 0) {
          return;
        }

        // 否则从API获取商品列表
        const response = await listGoods({ warehouseId: this.warehouseId });
        this.goodsList = response.rows || [];
      } catch (error) {
        console.error("获取商品列表失败：", error);
        this.$message.error("获取商品列表失败");
      }
    },

    // 刷新商品列表
    refreshGoodsList() {
      this.fetchGoodsList();
    },

    // 获取最近操作日志
    async fetchRecentLogs() {
      try {
        const response = await listOperationLog({
          pageNum: 1,
          pageSize: 10,
          warehouseId: this.warehouseId,
          orderByColumn: "createTime",
          isAsc: "desc",
        });
        this.recentLogs = response.rows || [];
      } catch (error) {
        console.error("获取操作日志失败：", error);
        this.$message.error("获取操作日志失败");
      }
    },

    // 启用编辑模式
    enableEdit(field) {
      this.resetTempValues();
      this.editMode[field] = true;
    },

    // 取消编辑
    cancelEdit(field) {
      this.resetTempValues();
      this.editMode[field] = false;
    },

    // 验证金额输入
    isAmountValid(fieldName) {
      const value = this.tempValues[fieldName];
      return typeof value === "number" && !isNaN(value);
    },

    // 验证数字输入
    isNumberValid(fieldName, goods = null) {
      if (goods) {
        const value = goods[fieldName];
        return typeof value === "number" && !isNaN(value);
      }

      const value = this.tempValues[fieldName];
      return typeof value === "number" && !isNaN(value);
    },

    // 确认编辑（打开二次确认对话框）
    confirmEdit(field) {
      const currentValue = this.warehouseInfo[field];
      const changeValue = this.tempValues[`${field}Change`];
      const remark = this.tempValues[`${field}Remark`];
      const newValue = currentValue + changeValue;

      this.dialogType = field;
      this.dialogTitle = `确认修改 ${this.getFieldLabel(field)}`;
      this.dialogCurrentValue = `¥${currentValue || 0}`;
      this.dialogChangeValue =
        (changeValue >= 0 ? "+" : "") +
        (field.includes("Amount")
          ? `¥${changeValue}`
          : `${changeValue}${field.includes("Count") ? "张" : ""}`);
      this.dialogNewValue = `¥${newValue}`;
      this.dialogRemark = remark;

      this.confirmDialogVisible = true;
    },

    // 商品数量确认编辑
    confirmEditQuantity(goods) {
      const currentValue = goods.stock || goods.quantity || 0;
      const changeValue = goods.tempQuantityChange;
      const remark = goods.tempQuantityRemark;
      const newValue = currentValue + changeValue;

      this.dialogType = "goodsQuantity";
      this.dialogGoods = goods;
      this.dialogTitle = `确认修改 ${goods.goodsName || goods.name} 数量`;
      this.dialogCurrentValue = `${currentValue}`;
      this.dialogChangeValue = (changeValue >= 0 ? "+" : "") + `${changeValue}`;
      this.dialogNewValue = `${newValue}`;
      this.dialogRemark = remark;

      this.confirmDialogVisible = true;
    },

    // 提交编辑
    async submitEdit() {
      if (this.dialogType === "goodsQuantity") {
        await this.saveQuantity(this.dialogGoods);
      } else {
        await this.saveField(this.dialogType);
      }

      this.handleCloseConfirmDialog();
    },

    // 关闭确认对话框
    handleCloseConfirmDialog() {
      this.confirmDialogVisible = false;
      this.dialogType = "";
      this.dialogGoods = null;
      this.resetTempValues();
    },

    // 保存字段更改 - 使用accountEdit接口
    async saveField(field) {
      const changeValue = this.tempValues[`${field}Change`];
      if (changeValue === 0) {
        this.editMode[field] = false;
        return;
      }

      try {
        // 使用accountEdit接口更新账户信息
        const updateData = {
          id: this.warehouseId,
          [field]: (this.warehouseInfo[field] || 0) + changeValue,
          remark: this.tempValues[`${field}Remark`],
        };

        await accountEdit(updateData);

        // 更新本地数据
        this.warehouseInfo[field] = updateData[field];
        this.editMode[field] = false;
        this.resetTempValues();

        this.$message.success(`${this.getFieldLabel(field)}更新成功`);
      } catch (error) {
        console.error(`更新${this.getFieldLabel(field)}失败：`, error);
        this.$message.error(`${this.getFieldLabel(field)}更新失败`);
      }
    },

    // 获取字段标签
    getFieldLabel(field) {
      const labels = {
        availableAmount: "可用总金额",
        cashAmount: "现金金额",
        wechatAmount: "微信金额",
        ticketCount: "票据数量",
        ticketAmount: "票据金额",
      };
      return labels[field] || field;
    },

    // 启用商品数量编辑
    enableEditQuantity(goods) {
      this.$set(goods, "editQuantity", true);
      this.$set(goods, "tempQuantityChange", 0);
      this.$set(goods, "tempQuantityRemark", "");
    },

    // 取消商品数量编辑
    cancelEditQuantity(goods) {
      this.$set(goods, "editQuantity", false);
      this.$set(goods, "tempQuantityChange", 0);
      this.$set(goods, "tempQuantityRemark", "");
    },

    // 保存商品数量 - 使用stockEdit接口
    async saveQuantity(goods) {
      const changeValue = goods.tempQuantityChange;
      if (changeValue === 0) {
        this.cancelEditQuantity(goods);
        return;
      }

      try {
        // 使用stockEdit接口更新库存信息
        const updateData = {
          id: goods.id,
          goodsId: goods.goodsId,
          stock: (goods.stock || goods.quantity || 0) + changeValue,
          remark: goods.tempQuantityRemark,
        };

        await stockEdit(updateData);

        // 更新本地数据
        goods.stock = updateData.stock;
        goods.quantity = updateData.stock;
        this.cancelEditQuantity(goods);

        this.$message.success("商品数量更新成功");
      } catch (error) {
        console.error("更新商品数量失败：", error);
        this.$message.error("商品数量更新失败");
      }
    },

    // 删除商品
    async deleteGoods(goodsId) {
      try {
        await apiDeleteGoods(goodsId);
        this.goodsList = this.goodsList.filter((item) => item.id !== goodsId);
        this.$message.success("商品删除成功");
      } catch (error) {
        console.error("删除商品失败：", error);
        this.$message.error("商品删除失败");
      }
    },

    // 新增库存
    async addNewStock() {
      this.$refs.newStockForm.validate(async (valid) => {
        if (valid) {
          try {
            // 构建新增库存数据
            const stockData = {
              goodsId: this.newStock.goodsId,
              stock: this.newStock.stock,
              houseId: this.warehouseId, // 仓库ID
              remark: this.newStock.remark,
            };

            // 调用addStock接口
            await addStock(stockData);

            // 重置表单
            this.resetNewStockForm();

            // 刷新库存列表
            this.fetchWarehouseDetail();

            this.$message.success("库存添加成功");
          } catch (error) {
            console.error("添加库存失败：", error);
            this.$message.error("添加库存失败");
          }
        }
      });
    },

    // 重置新增库存表单
    resetNewStockForm() {
      this.newStock = {
        goodsId: null,
        stock: 0,
        remark: "",
      };
      this.$refs.newStockForm.clearValidate();
    },

    // 取消新增库存
    cancelAddStock() {
      this.resetNewStockForm();
    },

    // 获取日志图标
    getLogIcon(action) {
      if (action.includes("新增")) return "el-icon-circle-plus-outline";
      if (action.includes("修改")) return "el-icon-edit-outline";
      if (action.includes("删除")) return "el-icon-delete";
      if (action.includes("入库")) return "el-icon-top";
      if (action.includes("出库")) return "el-icon-bottom";
      return "el-icon-tickets";
    },

    // 格式化时间
    formatTime(timeStr) {
      if (!timeStr) return "";
      const date = new Date(timeStr);
      const now = new Date();
      const diffMs = now - date;
      const diffDays = Math.floor(diffMs / (1000 * 60 * 60 * 24));

      if (diffDays === 0) {
        const hours = date.getHours().toString().padStart(2, "0");
        const minutes = date.getMinutes().toString().padStart(2, "0");
        return `${hours}:${minutes}`;
      } else if (diffDays === 1) {
        return "昨天";
      } else if (diffDays < 7) {
        return `${diffDays}天前`;
      } else {
        const year = date.getFullYear();
        const month = (date.getMonth() + 1).toString().padStart(2, "0");
        const day = date.getDate().toString().padStart(2, "0");
        return `${year}-${month}-${day}`;
      }
    },

    // 查看全部日志
    showAllLogs() {
      this.$router.push(`/system/warehouse/loglist/${this.warehouseId}`);
    },

    // 返回上一页
    goBack() {
      this.$router.go(-1);
    },
  },
};
</script>

<style scoped>
.app-container {
  padding: 20px;
  background-color: #f5f7fa;
}

.header-section {
  margin-bottom: 20px;
}

.warehouse-name {
  margin: 10px 0 0 0;
  font-size: 24px;
  color: #303133;
  border-bottom: 1px solid #ebeef5;
  padding-bottom: 10px;
}

.content-wrapper {
  margin-top: 20px;
}

.main-content-container {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.warehouse-info {
  padding: 20px;
  border-bottom: 1px solid #ebeef5;
}

.warehouse-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 15px;
}

.stat-card {
  text-align: center;
  padding: 15px;
  background-color: #f8f9fa;
  border-radius: 6px;
  border: 1px solid #ebeef5;
  position: relative;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 18px;
  font-weight: bold;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.amount-total {
  color: #409eff;
}

.amount-cash {
  color: #67c23a;
}

.amount-wechat {
  color: #e6a23c;
}

.ticket-count {
  color: #f56c6c;
}

.ticket-amount {
  color: #9013fe;
}

.edit-container {
  width: 100%;
}

.edit-input {
  width: 100%;
  margin-bottom: 10px;
}

.remark-input {
  width: 100%;
}

.mt-10 {
  margin-top: 10px;
}

.edit-btn {
  margin-top: 5px;
  opacity: 0;
  transition: opacity 0.3s;
}

.stat-card:hover .edit-btn {
  opacity: 1;
}

.edit-actions {
  margin-top: 8px;
}

.content-inner-wrapper {
  display: grid;
  grid-template-columns: 1fr 300px;
  gap: 20px;
  padding: 20px;
}

.inventory-section {
  width: 100%;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.section-title {
  margin: 0;
  font-size: 18px;
  color: #303133;
  border-bottom: 1px solid #ebeef5;
  padding-bottom: 10px;
}

.section-controls {
  display: flex;
  align-items: center;
}

.inventory-summary {
  margin-bottom: 20px;
  padding: 15px;
  background-color: #f8f9fa;
  border-radius: 6px;
}

.summary-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.summary-label {
  font-size: 16px;
  font-weight: bold;
  color: #606266;
}

.summary-value {
  font-size: 20px;
  font-weight: bold;
  color: #409eff;
}

.goods-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 15px;
}

.goods-card {
  padding: 15px;
  border: 1px solid #ebeef5;
  border-radius: 6px;
  background-color: #fafafa;
  transition: all 0.3s ease;
  display: flex;
  flex-direction: column;
}

.goods-card:hover {
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  transform: translateY(-2px);
}

.goods-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 10px;
}

.goods-name {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
  flex: 1;
}

.goods-actions {
  flex-shrink: 0;
}

.goods-details {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.goods-detail-row {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  color: #606266;
}

.goods-quantity {
  color: #409eff;
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.goods-unit {
  color: #909399;
}

.quantity-input {
  width: 100%;
}

.quantity-edit-container {
  width: 100%;
}

.quantity-edit-actions {
  display: flex;
  gap: 5px;
  margin-top: 5px;
}

.goods-actions-row {
  display: flex;
  justify-content: flex-end;
}

.add-stock-section {
  padding: 15px;
  border: 1px solid #ebeef5;
  border-radius: 6px;
  background-color: #f8f9fa;
  margin-top: 15px;
}

.empty-goods {
  grid-column: 1 / -1;
  text-align: center;
  padding: 40px 20px;
  color: #c0c4cc;
}

.empty-goods i {
  font-size: 48px;
  margin-bottom: 10px;
}

.empty-goods p {
  margin: 0;
  font-size: 16px;
}

.warning-text {
  color: #e6a23c;
  margin-top: 10px;
  padding: 8px;
  background-color: #fdf6ec;
  border-left: 4px solid #e6a23c;
  border-radius: 4px;
}

/* 日志侧边栏样式 */
.log-sidebar {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  display: flex;
  flex-direction: column;
  height: fit-content;
  border: 1px solid #ebeef5;
}

.log-header {
  padding: 15px;
  border-bottom: 1px solid #ebeef5;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.log-header h4 {
  margin: 0;
  font-size: 16px;
  color: #303133;
}

.log-content {
  padding: 10px;
  max-height: 500px;
  overflow-y: auto;
}

.log-item {
  display: flex;
  padding: 10px;
  border-bottom: 1px solid #f4f4f5;
  align-items: center;
}

.log-item-first {
  border-top: 1px solid #f4f4f5;
}

.log-icon {
  width: 30px;
  height: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f0f9ff;
  border-radius: 50%;
  margin-right: 10px;
  color: #409eff;
}

.log-info {
  flex: 1;
}

.log-action {
  font-size: 14px;
  font-weight: 500;
  color: #303133;
  margin-bottom: 2px;
}

.log-user {
  font-size: 12px;
  color: #909399;
  margin-bottom: 2px;
}

.log-time {
  font-size: 12px;
  color: #c0c4cc;
}

.empty-log {
  text-align: center;
  padding: 40px 20px;
  color: #c0c4cc;
}

.empty-log i {
  font-size: 36px;
  margin-bottom: 10px;
}

.empty-log p {
  margin: 0;
  font-size: 14px;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .content-inner-wrapper {
    grid-template-columns: 1fr;
  }

  .log-sidebar {
    order: -1;
    margin-top: 20px;
  }

  .warehouse-stats {
    grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
  }
}
</style>