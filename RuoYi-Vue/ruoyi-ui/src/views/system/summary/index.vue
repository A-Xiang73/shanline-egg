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
      <el-form-item label="日期范围">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          align="right"
          unlink-panels
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd"
          :picker-options="pickerOptions"
          style="width: 240px"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="负责人" prop="userId">
        <el-select
          v-model="queryParams.userId"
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
          v-hasPermi="['system:summary:add']"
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
          v-hasPermi="['system:summary:edit']"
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
          v-hasPermi="['system:summary:remove']"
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
          v-hasPermi="['system:summary:export']"
          >导出</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="showCalculateDetail"
          >计算明细</el-button
        >
      </el-col>
      <right-toolbar
        :showSearch.sync="showSearch"
        @queryTable="getList"
      ></right-toolbar>
    </el-row>
    <!-- Summary Statistics Row -->
    <el-row :gutter="20" class="mb8">
      <el-col :span="8">
        <div class="summary-card total-income">
          <div class="summary-title">总收益</div>
          <div class="summary-value">{{ statistics.totalIncome || 0 }}元</div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="summary-card available-income">
          <div class="summary-title">微信+现金</div>
          <div class="summary-value">{{ statistics.usableIncome || 0 }}元</div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="summary-card ticket-amount">
          <div class="summary-title">票</div>
          <div class="summary-value">
            {{ statistics.ticketCount || 0 }} 票
            {{ statistics.ticketAmount || 0 }} 元
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 计算明细对话框 -->
    <el-dialog
      title="计算明细"
      :visible.sync="detailDialogVisible"
      width="1000px"
      append-to-body
    >
      <el-form :model="detailForm" label-width="80px">
        <el-form-item label="计算明细">
          <el-table
            :data="detailForm.items"
            style="width: 100%"
            :header-cell-style="{ background: '#f5f7fa', color: '#606266' }"
          >
            <el-table-column label="序号" width="50" align="center">
              <template slot-scope="scope">
                {{ scope.$index + 1 }}
              </template>
            </el-table-column>
            <el-table-column label="重量" width="150">
              <template slot-scope="scope">
                <el-input
                  v-model="scope.row.weight"
                  placeholder="请输入重量"
                  @input="calculateItemTotal(scope.row)"
                  @blur="formatDecimal(scope.row, 'weight')"
                />
              </template>
            </el-table-column>
            <el-table-column label="单价" width="150">
              <template slot-scope="scope">
                <el-input
                  v-model="scope.row.price"
                  placeholder="请输入单价"
                  @input="calculateItemTotal(scope.row)"
                  @blur="formatDecimal(scope.row, 'price')"
                />
              </template>
            </el-table-column>
            <el-table-column label="个数" width="150">
              <template slot-scope="scope">
                <el-input
                  v-model="scope.row.count"
                  placeholder="请输入个数"
                  @input="calculateItemTotal(scope.row)"
                  @blur="formatDecimal(scope.row, 'count')"
                />
              </template>
            </el-table-column>
            <el-table-column label="收入" width="150">
              <template slot-scope="scope">
                <el-input
                  v-model.number="scope.row.income"
                  placeholder="自动计算"
                  readonly
                />
              </template>
            </el-table-column>
            <el-table-column label="操作" width="80" align="center">
              <template slot-scope="scope">
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-delete"
                  @click="deleteItem(scope.$index)"
                  >删除</el-button
                >
              </template>
            </el-table-column>
          </el-table>

          <div style="margin-top: 15px">
            <el-button size="mini" @click="addItem">
              <i class="el-icon-plus"></i> 添加明细
            </el-button>
            <el-button
              size="mini"
              @click="clearAllItems"
              style="margin-left: 10px"
            >
              <i class="el-icon-delete"></i> 清除全部
            </el-button>
          </div>
        </el-form-item>

        <!-- 汇总信息 -->
        <el-divider></el-divider>
        <el-form-item label="汇总信息">
          <div class="summary-info">
            <div class="summary-item">
              <span class="summary-label">卖出重量：</span>
              <span class="summary-value">{{ totalWeight }}</span>
            </div>
            <div class="summary-item">
              <span class="summary-label">总收入：</span>
              <span class="summary-value">{{ totalIncome }}</span>
            </div>
          </div>
        </el-form-item>
        <!-- 实际交款和回款误差放在一行 -->
        <el-form-item label="实际交款">
          <div class="payment-row">
            <el-input
              v-model="actualPayment"
              placeholder="请输入实际交款金额"
              @input="handleActualPaymentInput"
              style="width: 200px; margin-right: 10px"
            />
            <span style="margin: 0 10px">-</span>
            <div class="payment-error-display">
              <span class="label">回款误差</span>
              <span class="value" :class="paymentErrorClass">{{
                paymentError || "0.00"
              }}</span>
              <span class="status" :class="paymentErrorClass">{{
                paymentErrorStatusText
              }}</span>
            </div>
          </div>
        </el-form-item>
        <!-- 出库重量、入库重量和重量误差 -->
        <el-form-item label="重量误差">
          <div class="weight-row">
            <el-input
              v-model="outWeight"
              placeholder="请输入出库重量"
              @input="handleOutWeightInput"
              style="width: 200px; margin-right: 10px"
            />
            <span style="margin: 0 10px">-</span>
            <el-input
              v-model="inWeight"
              placeholder="请输入入库重量"
              @input="handleInWeightInput"
              style="width: 200px; margin-right: 10px"
            />
            <span style="margin: 0 10px">-</span>
            <div class="weight-error-display">
              <span class="label">误差</span>
              <span class="value" :class="weightErrorClass">{{
                weightError || "0.00"
              }}</span>
              <span class="status" :class="weightErrorClass">{{
                weightErrorStatusText
              }}</span>
            </div>
          </div>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailDialogVisible = false">关 闭</el-button>
        <el-button type="primary" @click="addEmployeeSummary"
          >新增员工流水</el-button
        >
      </div>
    </el-dialog>

    <el-table
      v-loading="loading"
      :data="summaryList"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="记录id" align="center" prop="id" /> -->
      <el-table-column label="日期" align="center" prop="day" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.day, "{y}-{m}-{d}") }}</span>
        </template>
      </el-table-column>
      <el-table-column label="负责人名称" align="center" prop="userName" />
      <!-- <el-table-column label="负责人id" align="center" prop="userId" /> -->
      <el-table-column label="微信金额" align="center" prop="wechatAmount" />
      <el-table-column label="现金金额" align="center" prop="cashAmount" />
      <el-table-column label="票张数" align="center" prop="ticketCount" />
      <el-table-column label="票金额" align="center" prop="ticketAmount" />
      <el-table-column label="出库重量" align="center" prop="outWeight" />
      <el-table-column label="入库重量" align="center" prop="inWeight" />
      <el-table-column label="卖出重量" align="center" prop="soldWeight" />
      <el-table-column label="误差" align="center" prop="weightError" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column
        label="操作"
        align="center"
        class-name="small-padding fixed-width"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:summary:edit']"
            >修改</el-button
          >
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:summary:remove']"
            >删除</el-button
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

    <!-- 添加或修改【请填写功能名称】对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="日期" prop="day">
          <el-date-picker
            clearable
            v-model="form.day"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择日期"
          >
          </el-date-picker>
        </el-form-item>
        <el-form-item label="负责人">
          <el-select
            v-model="form.userId"
            placeholder="请选择负责人"
            filterable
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
        <el-form-item label="微信金额" prop="wechatAmount">
          <el-input v-model="form.wechatAmount" placeholder="请输入微信金额" />
        </el-form-item>
        <el-form-item label="现金金额" prop="cashAmount">
          <el-input v-model="form.cashAmount" placeholder="请输入现金金额" />
        </el-form-item>
        <el-form-item label="票张数" prop="ticketCount">
          <el-input v-model="form.ticketCount" placeholder="请输入票张数" />
        </el-form-item>
        <el-form-item label="票金额" prop="ticketAmount">
          <el-input v-model="form.ticketAmount" placeholder="请输入票金额" />
        </el-form-item>
        <el-form-item label="出库重量" prop="outWeight">
          <el-input v-model="form.outWeight" placeholder="请输入出库重量" />
        </el-form-item>
        <el-form-item label="入库重量" prop="inWeight">
          <el-input v-model="form.inWeight" placeholder="请输入入库重量" />
        </el-form-item>
        <el-form-item label="卖出重量" prop="soldWeight">
          <el-input v-model="form.soldWeight" placeholder="请输入卖出重量" />
        </el-form-item>
        <el-form-item label="误差" prop="weightError">
          <el-input
            v-model="form.weightError"
            placeholder="误差将自动计算"
            readonly
          >
            <template slot="append">
              <el-button @click="calculateError" icon="el-icon-refresh"
                >计算误差</el-button
              >
            </template>
          </el-input>
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input
            v-model="form.remarks"
            type="textarea"
            :rows="3"
            placeholder="请输入备注信息"
            maxlength="500"
            show-word-limit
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
  listSummary,
  getSummary,
  delSummary,
  addSummary,
  updateSummary,
  statisticsSummary,
} from "@/api/system/summary";
import { listUser } from "@/api/system/user";

export default {
  name: "Summary",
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
      // 【请填写功能名称】表格数据
      summaryList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      userList: [],
      dateRange: [],
      statistics: {
        totalIncome: 0,
        usableIncome: 0,
        ticketAmount: 0,
        ticketCount: 0,
      },
      // 查询参数
      // 在 data() 的 queryParams 中更新结构
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        startTime: null, // Changed from day to startTime
        endTime: null, // Added endTime
        userId: null, // Added userId
      },
      // 表单参数
      form: {},
      // 表单校验
      // 表单校验
      rules: {
        day: [{ required: true, message: "请选择日期", trigger: "change" }],
        userId: [
          { required: true, message: "请选择负责人", trigger: "change" },
        ],
        wechatAmount: [
          { required: true, message: "请输入微信金额", trigger: "blur" },
        ],
        cashAmount: [
          { required: true, message: "请输入现金金额", trigger: "blur" },
        ],
        ticketCount: [
          { required: true, message: "请输入票张数", trigger: "blur" },
        ],
        ticketAmount: [
          { required: true, message: "请输入票金额", trigger: "blur" },
        ],
        outWeight: [
          { required: true, message: "请输入出库重量", trigger: "blur" },
        ],
        inWeight: [
          { required: true, message: "请输入入库重量", trigger: "blur" },
        ],
        soldWeight: [
          { required: true, message: "请输入卖出重量", trigger: "blur" },
        ],
        weightError: [
          { required: true, message: "请计算误差", trigger: "blur" },
        ],
        remarks: [
          { max: 500, message: "备注长度不能超过500个字符", trigger: "blur" },
        ],
      },
      detailDialogVisible: false,
      detailForm: {
        items: [{ weight: null, price: null, income: null }],
      },
      outWeight: null, // 出库重量
      inWeight: null, // 入库重量
      actualPayment: null, // 实际交款
      paymentError: null, // 回款误差
    };
  },
  created() {
    this.getList();
  },
  methods: {
    addEmployeeSummary() {
      // 重置表单
      this.reset();
      // 获取用户列表
      this.getUserList();

      // 自动填充数据
      this.form.outWeight = this.outWeight;
      this.form.soldWeight = this.totalWeight; // 使用计算明细中的总重量作为卖出重量
      this.form.inWeight = this.inWeight;
      this.form.weightError = this.weightError;

      // 设置默认日期为今天
      this.form.day = new Date().toISOString().split("T")[0];

      this.open = true;
      this.title = "新增员工流水";
    },
    // Add this method to your methods object
    /** 计算误差 */
    calculateError() {
      // Convert values to numbers, defaulting to 0 if empty
      const outWeight = parseFloat(this.form.outWeight) || 0;
      const inWeight = parseFloat(this.form.inWeight) || 0;
      const soldWeight = parseFloat(this.form.soldWeight) || 0;

      // Calculate error: 出库 - 入库 - 卖出
      const error = outWeight - inWeight - soldWeight;

      // Update the form's weightError field
      this.form.weightError = error.toFixed(2); // Round to 2 decimal places
    },
    /** 获取用户信息 */
    getUserList() {
      listUser({ pageNum: 1, pageSize: 9999 }).then((response) => {
        this.userList = response.rows;
      });
    },
    /** 查询【请填写功能名称】列表 */
    /** 查询统计摘要信息和列表数据 */
    getList() {
      this.loading = true;

      // 并发调用两个接口
      Promise.all([
        statisticsSummary(this.queryParams),
        listSummary(this.queryParams),
      ])
        .then(([statsResponse, listResponse]) => {
          // 更新统计数据
          this.statistics = statsResponse.data || {
            totalIncome: 0,
            usableIncome: 0,
            ticketAmount: 0,
            ticketCount: 0,
          };

          // 更新列表数据
          this.summaryList = listResponse.rows.map((row) => ({
            ...row,
            id: String(row.id), // 确保 id 始终为字符串
          }));

          // 确保 total 是数字类型
          this.total = Number(listResponse.total);
          this.loading = false;
        })
        .catch((error) => {
          console.error("获取数据失败:", error);
          this.loading = false;
          // 设置默认值
          this.statistics = {
            totalIncome: 0,
            usableIncome: 0,
            ticketAmount: 0,
          };
        });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    // Update the reset function
    reset() {
      this.form = {
        id: null,
        day: null,
        userId: null,
        userName: null,
        wechatAmount: null,
        cashAmount: null,
        ticketAmount: null,
        ticketCount: null,
        outWeight: null,
        inWeight: null,
        soldWeight: null,
        weightError: null,
        remarks: null, // Add this line
        createTime: null,
        updateTime: null,
        deleted: null,
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      // Add date range to query params
      if (this.dateRange && this.dateRange.length === 2) {
        this.queryParams.startTime = this.dateRange[0];
        this.queryParams.endTime = this.dateRange[1];
      } else {
        this.queryParams.startTime = null;
        this.queryParams.endTime = null;
      }
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      // 清空日期范围选择器
      this.dateRange = [];
      // 重置表单
      this.resetForm("queryForm");
      // 触发查询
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
      this.getUserList();
      this.open = true;
      this.title = "新增卖出流水";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;
      getSummary(id).then((response) => {
        this.form = response.data;
        this.open = true;
        this.title = "修改【请填写功能名称】";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          if (this.form.userId) {
            const selectedUser = this.userList.find(
              (user) => user.userId === this.form.userId
            );
            if (selectedUser) {
              this.form.userName = selectedUser.nickName;
            }
          }

          if (this.form.id != null) {
            updateSummary(this.form).then((response) => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSummary(this.form).then((response) => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal
        .confirm('是否确认删除【请填写功能名称】编号为"' + ids + '"的数据项？')
        .then(function () {
          return delSummary(ids);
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
        "system/summary/export",
        {
          ...this.queryParams,
        },
        `summary_${new Date().getTime()}.xlsx`
      );
    },
    /** 显示计算明细对话框 */
    showCalculateDetail() {
      // 重置表单
      this.detailForm = {
        items: [{ weight: null, price: null, income: null }],
      };
      this.outWeight = null;
      this.inWeight = null;
      this.actualPayment = null;
      this.paymentError = null;
      this.detailDialogVisible = true;
    },

    /** 计算单行收入 */
    calculateItemTotal(item) {
      const count = parseFloat(item.count) || 0;
      const weight = parseFloat(item.weight) || 0;
      const price = parseFloat(item.price) || 0;

      if (count > 0) {
        item.income = (count * price).toFixed(2);
      } else {
        item.income = (weight * price).toFixed(2);
      }
    },

    /** 添加明细项目 */
    addItem() {
      this.detailForm.items.push({
        weight: null,
        price: null,
        count: null,
        income: null,
      });
    },

    /** 删除明细项目 */
    deleteItem(index) {
      if (this.detailForm.items.length > 1) {
        this.detailForm.items.splice(index, 1);
      } else {
        this.$message.warning("至少保留一行明细");
      }
    },

    /** 清除全部明细项目 */
    // clearAllItems() {
    //   this.$confirm("是否确认清除全部明细？", "提示", {
    //     confirmButtonText: "确定",
    //     cancelButtonText: "取消",
    //     type: "warning",
    //   })
    //     .then(() => {
    //       // 保留一行空白数据
    //       this.detailForm.items = [{ weight: null, price: null, income: null }];
    //       this.$message.success("已清除全部明细");
    //     })
    //     .catch(() => {
    //       // 取消操作
    //     });
    // },
    /** 清除全部明细项目 */
    clearAllItems() {
      this.$confirm("是否确认清除全部明细？", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          // 清空所有子项的数据，但保留子项本身
          this.detailForm.items.forEach((item) => {
            item.weight = null;
            item.price = null;
            item.count = null;
            item.income = null;
          });

          // 清除实际交款和重量信息
          this.actualPayment = null;
          this.outWeight = null;
          this.inWeight = null;
          this.paymentError = null;

          this.$message.success("已清除全部明细");
        })
        .catch(() => {
          // 取消操作
        });
    },
    /** 复制总收入到剪贴板 */
    copyTotalIncome() {
      if (!this.totalIncome || parseFloat(this.totalIncome) <= 0) {
        this.$message.warning("请先计算明细");
        return;
      }

      const input = document.createElement("textarea");
      input.value = this.totalIncome;
      document.body.appendChild(input);
      input.select();
      document.execCommand("copy");
      document.body.removeChild(input);

      this.$message.success(`已复制总收入：${this.totalIncome}`);
    },
    /**
     * 处理重量输入，限制为最多两位小数
     */
    handleWeightInput(item) {
      // 确保输入的是有效数字格式
      let value = item.weight;
      if (value !== null && value !== undefined && value !== "") {
        // 只允许数字和一个小数点
        value = String(value).replace(/[^\d.]/g, "");
        // 确保只有一个点
        const parts = value.split(".");
        if (parts.length > 2) {
          value = parts[0] + "." + parts.slice(1).join("");
        }
        // 限制小数点后最多两位
        if (parts[1] && parts[1].length > 2) {
          value = parts[0] + "." + parts[1].substring(0, 2);
        }
        item.weight = value;
      }
      this.calculateItemTotal(item);
    },

    /**
     * 处理价格输入，限制为最多两位小数
     */
    handlePriceInput(item) {
      // 确保输入的是有效数字格式
      let value = item.price;
      if (value !== null && value !== undefined && value !== "") {
        // 只允许数字和一个小数点
        value = String(value).replace(/[^\d.]/g, "");
        // 确保只有一个点
        const parts = value.split(".");
        if (parts.length > 2) {
          value = parts[0] + "." + parts.slice(1).join("");
        }
        // 限制小数点后最多两位
        if (parts[1] && parts[1].length > 2) {
          value = parts[0] + "." + parts[1].substring(0, 2);
        }
        item.price = value;
      }
      this.calculateItemTotal(item);
    },

    /**
     * 格式化十进制数字为两位小数
     */
    formatDecimal(item, field) {
      if (
        item[field] !== null &&
        item[field] !== undefined &&
        item[field] !== ""
      ) {
        const num = parseFloat(item[field]);
        if (!isNaN(num)) {
          item[field] = num.toFixed(2);
          // 如果是重量或价格字段，重新计算收入
          if (field === "weight" || field === "price") {
            this.calculateItemTotal(item);
          }
        }
      }
    },
    /** 处理实际交款输入 */
    handleActualPaymentInput() {
      if (this.actualPayment !== null && this.actualPayment !== "") {
        // 计算回款误差：总收入 - 实际交款
        const totalIncome = parseFloat(this.totalIncome) || 0;
        const actualPayment = parseFloat(this.actualPayment) || 0;
        this.paymentError = (totalIncome - actualPayment).toFixed(2);
      } else {
        this.paymentError = null;
      }
    },

    /** 处理实际交款输入 */
    handleActualPaymentInput() {
      if (this.actualPayment !== null && this.actualPayment !== "") {
        // 计算回款误差：总收入 - 实际交款
        const totalIncome = parseFloat(this.totalIncome) || 0;
        const actualPayment = parseFloat(this.actualPayment) || 0;
        this.paymentError = (totalIncome - actualPayment).toFixed(2);
      } else {
        this.paymentError = null;
      }
    },
  },
  computed: {
    // 计算总重量
    totalWeight() {
      return this.detailForm.items
        .reduce((sum, item) => {
          const weight = parseFloat(item.weight) || 0;
          return sum + weight;
        }, 0)
        .toFixed(2);
    },

    // 计算总收入
    totalIncome() {
      return this.detailForm.items
        .reduce((sum, item) => {
          const income = parseFloat(item.income) || 0;
          return sum + income;
        }, 0)
        .toFixed(2);
    },
    // 计算回款误差状态文本
    paymentErrorStatusText() {
      if (this.paymentError === null || this.paymentError === "") {
        return "";
      }

      const error = parseFloat(this.paymentError);
      if (error > 0) {
        return "少交";
      } else if (error < 0) {
        return "多交";
      } else {
        return "正常";
      }
    },

    // 计算回款误差状态样式
    paymentErrorClass() {
      if (this.paymentError === null || this.paymentError === "") {
        return "";
      }

      const error = parseFloat(this.paymentError);
      if (error > 0) {
        return "error-high"; // 少交（正数）
      } else if (error < 0) {
        return "error-low"; // 多交（负数）
      } else {
        return "error-normal"; // 正常
      }
    },
    // 计算重量误差
    weightError() {
      const out = parseFloat(this.outWeight) || 0;
      const inW = parseFloat(this.inWeight) || 0;
      const total = parseFloat(this.totalWeight) || 0;
      return (out - inW - total).toFixed(2);
    },

    // 计算重量误差状态文本
    weightErrorStatusText() {
      if (
        this.outWeight === null ||
        this.outWeight === "" ||
        this.inWeight === null ||
        this.inWeight === ""
      ) {
        return "";
      }

      const error = parseFloat(this.weightError);
      if (error > 0) {
        return "少回";
      } else if (error < 0) {
        return "多回";
      } else {
        return "正常";
      }
    },

    // 计算重量误差状态样式
    weightErrorClass() {
      if (
        this.outWeight === null ||
        this.outWeight === "" ||
        this.inWeight === null ||
        this.inWeight === ""
      ) {
        return "";
      }

      const error = parseFloat(this.weightError);
      if (error > 0) {
        return "error-high"; // 盈余（正数）
      } else if (error < 0) {
        return "error-low"; // 短缺（负数）
      } else {
        return "error-normal"; // 正常
      }
    },
  },
};
</script>
<style scoped>
.summary-info {
  display: flex;
  justify-content: space-between;
  width: 100%;
}

.summary-item {
  display: flex;
  align-items: center;
  margin-right: 20px;
}

.summary-label {
  font-weight: bold;
  margin-right: 5px;
}

.summary-value {
  font-size: 16px;
  color: #e6a23c;
  font-weight: bold;
}
.payment-row {
  display: flex;
  align-items: center;
}

.error-high {
  color: #f56c6c; /* 红色 - 少交 */
}

.error-low {
  color: #e6a23c; /* 橙色 - 多交 */
}

.error-normal {
  color: #67c23a; /* 绿色 - 正常 */
}
.weight-row {
  display: flex;
  align-items: center;
}

.weight-error-display,
.payment-error-display {
  display: flex;
  align-items: center;
  align-self: center;
}

.weight-error-display .label,
.payment-error-display .label {
  margin-right: 5px;
  font-weight: bold;
}

.weight-error-display .value,
.payment-error-display .value {
  font-size: 16px;
  font-weight: bold;
  margin: 0 5px;
}

.weight-error-display .status,
.payment-error-display .status {
  font-size: 14px;
}

.error-high {
  color: #f56c6c; /* 红色 - 盈余/少交 */
}

.error-low {
  color: #e6a23c; /* 橙色 - 短缺/多交 */
}

.error-normal {
  color: #67c23a; /* 绿色 - 正常 */
}
.weight-row {
  display: flex;
  align-items: center;
}

.payment-row {
  display: flex;
  align-items: center;
}

.weight-error-display,
.payment-error-display {
  display: flex;
  align-items: center;
  align-self: center;
}

.weight-error-display .label,
.payment-error-display .label {
  margin-right: 5px;
  font-weight: bold;
}

.weight-error-display .value,
.payment-error-display .value {
  font-size: 16px;
  font-weight: bold;
  margin: 0 5px;
}

.weight-error-display .status,
.payment-error-display .status {
  font-size: 14px;
}

.error-high {
  color: #f56c6c; /* 红色 - 盈余/少交 */
}

.error-low {
  color: #e6a23c; /* 橙色 - 短缺/多交 */
}

.error-normal {
  color: #67c23a; /* 绿色 - 正常 */
}
.summary-card {
  border: 1px solid #ebeef5;
  border-radius: 4px;
  padding: 15px;
  text-align: center;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.summary-title {
  font-size: 14px;
  color: #909399;
  margin-bottom: 10px;
}

.summary-value {
  font-size: 20px;
  font-weight: bold;
  color: #303133;
}

.total-income {
  background-color: #f0f9ff;
  border-color: #b3d8ff;
}

.available-income {
  background-color: #f5fff9;
  border-color: #67c23a;
}

.ticket-amount {
  background-color: #fef0f0;
  border-color: #fab6b6;
}
/* 汇总信息样式 */
.summary-info {
  display: flex;
  gap: 30px;
  padding: 10px;
  background-color: #f8f9fa;
  border-radius: 4px;
  border: 1px solid #e9ecef;
}

.summary-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  min-width: 100px;
}

.summary-label {
  font-size: 13px;
  color: #6c757d;
  margin-bottom: 5px;
}

.summary-value {
  font-size: 18px;
  font-weight: bold;
  color: #e6a23c;
}
</style>
