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
      <el-form-item label="日期范围" prop="dateRange">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          value-format="yyyy-MM-dd"
          clearable
        >
        </el-date-picker>
      </el-form-item>
      <el-form-item label="开票人" prop="invoiceUserId">
        <el-select
          v-model="queryParams.invoiceUserId"
          placeholder="请选择开票人"
          clearable
          filterable
          size="small"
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
      <el-form-item label="客户" prop="customerName">
        <el-select
          v-model="queryParams.customerName"
          placeholder="请输入客户名称"
          clearable
          filterable
          remote
          :remote-method="searchCustomers"
          :loading="customerLoading"
          size="small"
          allow-create
          default-first-option
        >
          <el-option
            v-for="customer in customerList"
            :key="customer.id"
            :label="customer.name"
            :value="customer.name"
          >
          </el-option>
        </el-select>
      </el-form-item>
      <!-- 新增地区选择 -->
      <el-form-item label="地区" prop="regionCode">
        <el-cascader
          v-model="queryParams.regionCode"
          :options="areaOptions"
          :props="areaProps"
          placeholder="请选择地区"
          clearable
          size="small"
          style="width: 240px"
        />
      </el-form-item>
      <el-form-item label="单据类型" prop="receiptType">
        <el-select
          v-model="queryParams.receiptType"
          placeholder="请选择单据类型"
          clearable
          size="small"
        >
          <el-option label="收单" value="0" />
          <el-option label="退单" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="statusSet">
        <el-select
          v-model="queryParams.statusSet"
          placeholder="请选择状态"
          clearable
          size="small"
          multiple
        >
          <el-option label="未交票" value="0" />
          <el-option label="已交票" value="1" />
          <el-option label="已结算" value="2" />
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
          v-hasPermi="['system:bill:add']"
        >
          新增
        </el-button>
      </el-col>
      <!-- <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:bill:edit']"
        >
          修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:bill:remove']"
        >
          删除
        </el-button>
      </el-col> -->
      <!-- 批量交票按钮 -->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-document-checked"
          size="mini"
          :disabled="multiple"
          @click="handleBatchDelivery"
          v-hasPermi="['system:bill:edit']"
        >
          批量交票
        </el-button>
      </el-col>
      <!-- 查看交票记录按钮 -->
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-tickets"
          size="mini"
          @click="viewDeliveryRecords"
          v-hasPermi="['system:bill:list']"
        >
          交票记录
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:bill:export']"
        >
          导出
        </el-button>
      </el-col>
      <right-toolbar
        :showSearch.sync="showSearch"
        @queryTable="getList"
      ></right-toolbar>
    </el-row>

    <!-- 汇总行 -->
    <el-row :gutter="10" class="summary-row">
      <el-col :span="24">
        <div class="summary-container">
          <div class="summary-item">
            <div class="summary-label">金额汇总</div>
            <div class="summary-value">¥{{ summaryAmount }}</div>
          </div>
          <div class="summary-divider"></div>
          <div class="summary-item">
            <div class="summary-label">票数汇总</div>
            <div class="summary-value">{{ summaryTicketCount }}</div>
          </div>
          <div class="summary-divider"></div>
          <div class="summary-item">
            <div class="summary-label">记录总数</div>
            <div class="summary-value">{{ total }}</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-table
      v-loading="loading"
      :data="billList"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column
        label="日期"
        align="center"
        prop="date"
        width="180"
        sortable="custom"
        @sort-change="handleSortChange"
      >
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.date, "{y}-{m}-{d}") }}</span>
        </template>
      </el-table-column>
      <el-table-column label="收据编号" align="center" prop="receiptNo" />
      <el-table-column
        label="开票人名称"
        align="center"
        prop="invoiceUserName"
      />
      <el-table-column label="客户名称" align="center" prop="customerName" />
      <!-- 新增地区列 -->
      <el-table-column label="地区" align="center" prop="regionName" />
      <el-table-column
        label="金额"
        align="center"
        prop="amount"
        sortable="custom"
        @sort-change="handleSortChange"
      />
      <el-table-column label="票数" align="center" prop="ticketCount" />

      <el-table-column label="单据类型" align="center" prop="receiptTypeName" />
      <el-table-column label="是否销账" align="center">
        <template slot-scope="scope">
          <el-tag
            :type="
              scope.row.status === 0
                ? 'danger'
                : scope.row.status === 1
                ? 'warning'
                : scope.row.status === 2
                ? 'success'
                : 'info'
            "
            size="small"
          >
            {{
              scope.row.status === 0
                ? "未交票"
                : scope.row.status === 1
                ? "已交票"
                : scope.row.status === 2
                ? "已结算"
                : ""
            }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="交票时间" align="center" prop="outTicketTime" />
      <el-table-column label="图片" align="center" prop="img">
        <template slot-scope="scope">
          <el-popover
            placement="right"
            title="图片预览"
            width="400"
            trigger="hover"
          >
            <div style="max-height: 300px; overflow-y: auto">
              <div
                v-for="(img, index) in getImageList(scope.row.img)"
                :key="index"
                style="margin-bottom: 10px"
              >
                <img
                  :src="img"
                  style="width: 100%; height: auto"
                  alt="预览图片"
                />
              </div>
            </div>
            <div slot="reference" class="image-preview">
              <img
                v-if="scope.row.img"
                :src="getImageUrl(scope.row.img)"
                style="
                  width: 40px;
                  height: 40px;
                  object-fit: cover;
                  border-radius: 4px;
                  cursor: pointer;
                "
                @click="previewMultipleImages(scope.row.img)"
                alt="缩略图"
              />
              <span v-else>暂无图片</span>
            </div>
          </el-popover>
        </template>
      </el-table-column>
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
            v-hasPermi="['system:bill:edit']"
          >
            修改
          </el-button>

          <!-- 状态为0（未交票）时显示交票按钮 -->
          <!-- <el-button
            v-if="scope.row.status === 0"
            size="mini"
            type="text"
            icon="el-icon-document-checked"
            @click="handleDelivery(scope.row)"
            v-hasPermi="['system:bill:edit']"
          >
            交票
          </el-button> -->

          <!-- 状态为1（已交票）时显示结算和取消交票按钮 -->
          <!-- <template v-else-if="scope.row.status === 1">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-check"
              @click="handleSettlement(scope.row)"
              v-hasPermi="['system:bill:edit']"
            >
              结算
            </el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-refresh-left"
              @click="handleCancelDelivery(scope.row)"
              v-hasPermi="['system:bill:edit']"
            >
              取消交票
            </el-button>
          </template> -->

          <!-- 状态为2（已结算）时显示取消结算按钮 -->
          <!-- <el-button
            v-if="scope.row.status === 2"
            size="mini"
            type="text"
            icon="el-icon-refresh-left"
            @click="handleCancelSettlement(scope.row)"
            v-hasPermi="['system:bill:edit']"
          >
            取消结算
          </el-button> -->

          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:bill:remove']"
          >
            删除
          </el-button>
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

    <!-- 添加或修改收据单对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="日期" prop="date">
          <el-date-picker
            clearable
            v-model="form.date"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择日期"
          >
          </el-date-picker>
        </el-form-item>
        <!-- 动态拉去用户选择开票人 -->
        <el-form-item label="开票人" prop="invoiceUserId">
          <el-select
            v-model="form.invoiceUserId"
            placeholder="请选择开票人"
            filterable
            remote
            reserve-keyword
            :remote-method="searchUsers"
            :loading="userLoading"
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
        <!-- 动态拉去用户选择客户 -->
        <el-form-item label="客户" prop="customerId">
          <el-select
            v-model="form.customerId"
            placeholder="请选择客户"
            filterable
            remote
            reserve-keyword
            :remote-method="searchCustomers"
            :loading="customerLoading"
          >
            <el-option
              v-for="customer in customerList"
              :key="customer.id"
              :label="customer.name"
              :value="customer.id"
            >
            </el-option>
          </el-select>
        </el-form-item>
        <!-- 新增地区选择 -->
        <el-form-item label="地区" prop="regionCode">
          <el-cascader
            v-model="form.regionCode"
            :options="areaOptions"
            :props="areaProps"
            placeholder="请选择地区"
            filterable
            clearable
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="单据类型" prop="receiptType">
          <el-select
            v-model="form.receiptType"
            placeholder="请选择单据类型"
            clearable
            size="small"
          >
            <el-option label="收单" value="0" />
            <el-option label="退单" value="1" />
          </el-select>
        </el-form-item>
        <el-form-item label="金额" prop="amount">
          <el-input v-model="form.amount" placeholder="请输入金额" />
        </el-form-item>
        <!-- 票数默认为1 张 -->
        <el-form-item label="票数" prop="ticketCount">
          <el-input
            v-model.number="form.ticketCount"
            placeholder="请输入票数"
          />
        </el-form-item>

        <el-form-item label="图片" prop="img">
          <el-upload
            class="upload-demo"
            :action="uploadUrl"
            :on-success="handleUploadSuccess"
            :on-remove="handleRemove"
            :on-preview="handlePictureCardPreview"
            :file-list="fileList"
            list-type="picture-card"
            :headers="uploadHeaders"
            :before-upload="beforeUpload"
            :on-exceed="handleExceed"
            :limit="5"
            multiple
          >
            <i class="el-icon-plus"></i>
          </el-upload>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="form.remark"
            type="textarea"
            placeholder="请输入内容"
          />
        </el-form-item>
        <!-- 商品信息折叠面板 -->
        <el-collapse v-model="activeCollapseNames" accordion>
          <el-collapse-item title="明细（选填）" name="productInfo">
            <el-form-item label="商品名称">
              <el-input
                v-model="form.productType"
                placeholder="请输入商品名称"
              />
            </el-form-item>
            <el-form-item label="单价">
              <el-input v-model="form.unitPrice" placeholder="请输入单价" />
            </el-form-item>
            <el-form-item label="数量">
              <el-input v-model="form.quantity" placeholder="请输入数量" />
            </el-form-item>
          </el-collapse-item>
        </el-collapse>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 交票记录列表 -->
    <el-dialog
      :title="deliveryRecordTitle"
      :visible.sync="deliveryRecordOpen"
      width="80%"
      append-to-body
    >
      <!-- 查询表单 -->
      <el-form
        :model="deliveryRecordQueryParams"
        ref="deliveryRecordQueryForm"
        size="small"
        :inline="true"
        label-width="68px"
      >
        <el-form-item label="交票人" prop="nickName">
          <el-select
            v-model="deliveryRecordQueryParams.nickName"
            placeholder="请选择交票人"
            clearable
            filterable
            remote
            :remote-method="searchDeliveryUsers"
            :loading="deliveryUserLoading"
            style="width: 200px"
          >
            <el-option
              v-for="user in deliveryUserList"
              :key="user.userId"
              :label="user.nickName"
              :value="user.nickName"
            >
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select
            v-model="deliveryRecordQueryParams.status"
            placeholder="请选择状态"
            clearable
            size="small"
            style="width: 120px"
          >
            <el-option label="交票" value="1" />
            <el-option label="结算" value="2" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            icon="el-icon-search"
            size="mini"
            @click="handleDeliveryRecordQuery"
          >
            搜索
          </el-button>
          <el-button
            icon="el-icon-refresh"
            size="mini"
            @click="resetDeliveryRecordQuery"
          >
            重置
          </el-button>
        </el-form-item>
      </el-form>

      <el-table
        v-loading="deliveryRecordLoading"
        :data="deliveryRecordList"
        @selection-change="handleDeliveryRecordSelectionChange"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="交票id" align="center" prop="id" />
        <el-table-column label="交票人" align="center" prop="operatorName" />
        <el-table-column label="交票时间" align="center" prop="createTime">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.createTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="票据数量" align="center" prop="receiptCount" />
        <el-table-column label="总金额" align="center" prop="totalAmount" />
        <el-table-column
          label="已结算票据"
          align="center"
          prop="settledCount"
        />
        <el-table-column
          label="已结算金额"
          align="center"
          prop="settledAmount"
        />
        <el-table-column label="状态" align="center">
          <template slot-scope="scope">
            <el-tag
              :type="scope.row.status === 1 ? 'warning' : 'success'"
              size="small"
            >
              {{
                scope.row.statusName ||
                (scope.row.status === 1 ? "有效" : "已取消")
              }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="描述" align="center" prop="desc" />
        <el-table-column label="操作" align="center" width="180">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-view"
              @click="viewDeliveryDetails(scope.row)"
              v-hasPermi="['system:bill:view']"
            >
              查看详情
            </el-button>
            <el-button
              v-if="scope.row.status !== 0 && scope.row.status !== 2"
              size="mini"
              type="text"
              icon="el-icon-refresh-left"
              @click="handleCancelDeliveryRecord(scope.row)"
              v-hasPermi="['system:bill:edit']"
            >
              取消交票
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination
        v-show="deliveryRecordTotal > 0"
        :total="deliveryRecordTotal"
        :page.sync="deliveryRecordQueryParams.pageNum"
        :limit.sync="deliveryRecordQueryParams.pageSize"
        @pagination="getDeliveryRecords"
      />

      <div slot="footer" class="dialog-footer">
        <el-button @click="deliveryRecordOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- 交票详情弹窗 - 按客户分组 -->
    <!-- 交票详情弹窗 - 按客户分组 -->
    <el-dialog
      :title="deliveryDetailTitle"
      :visible.sync="deliveryDetailOpen"
      width="90%"
      append-to-body
    >
      <div v-if="deliveryDetailList.length > 0">
        <el-collapse accordion>
          <el-collapse-item
            v-for="customerGroup in deliveryDetailList"
            :key="customerGroup.customerId"
            :title="`${customerGroup.customerName} (${customerGroup.ticketCount}张票，合计 ¥${customerGroup.totalAmount})，已结算 ¥${customerGroup.settledAmount}`"
          >
            <div class="customer-info">
              <p><strong>客户名称：</strong>{{ customerGroup.customerName }}</p>
              <p>
                <strong>票据数量：</strong>{{ customerGroup.ticketCount }} 张
              </p>
              <p><strong>票据金额：</strong>¥{{ customerGroup.totalAmount }}</p>
              <p>
                <strong>日期范围：</strong>{{ customerGroup.startTime }} 至
                {{ customerGroup.endTime }}
              </p>
            </div>

            <!-- 批量结算按钮 -->
            <el-row :gutter="10" class="mb8">
              <el-col :span="1.5">
                <el-button
                  type="success"
                  plain
                  icon="el-icon-check"
                  size="mini"
                  :disabled="selectedReceiptIds.length === 0"
                  @click="handleBatchSettlement(selectedReceiptIds)"
                  v-hasPermi="['system:bill:edit']"
                >
                  批量结算
                </el-button>
                <el-button
                  type="warning"
                  plain
                  icon="el-icon-check"
                  size="mini"
                  @click="handleAllSettlement(customerGroup)"
                  v-hasPermi="['system:bill:edit']"
                >
                  全部结算
                </el-button>
              </el-col>
            </el-row>

            <el-table
              :data="customerGroup.receiptBillVos"
              style="width: 100%; margin-top: 15px"
              :header-cell-style="{ background: '#f5f7fa', color: '#606266' }"
              @selection-change="handleReceiptSelectionChange"
            >
              <el-table-column type="selection" width="55" align="center" />
              <el-table-column
                label="日期"
                align="center"
                prop="date"
                width="120"
              >
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.date, "{y}-{m}-{d}") }}</span>
                </template>
              </el-table-column>
              <el-table-column
                label="收据编号"
                align="center"
                prop="id"
                width="150"
              />
              <el-table-column
                label="开票人"
                align="center"
                prop="invoiceUserName"
                width="120"
              />
              <el-table-column
                label="票据数量"
                align="center"
                prop="ticketCount"
                width="120"
              />

              <el-table-column
                label="金额"
                align="center"
                prop="amount"
                width="100"
              >
                <template slot-scope="scope">
                  <span style="color: #e6a23c"
                    >¥{{ scope.row.amount.toFixed(2) }}</span
                  >
                </template>
              </el-table-column>
              <el-table-column
                label="票据数量"
                align="center"
                prop="ticketCount"
                width="100"
              />
              <el-table-column
                label="单据类型"
                align="center"
                prop="receiptTypeName"
                width="100"
              />
              <el-table-column
                label="票据状态"
                align="center"
                prop="statusName"
                width="100"
              />
              <el-table-column label="备注" align="center" prop="remark" />
            </el-table>
          </el-collapse-item>
        </el-collapse>
      </div>
      <div v-else>
        <el-empty description="暂无交票详情数据" />
      </div>
      <div slot="footer" class="dialog-footer">
        <!-- 全部结算按钮 -->

        <el-button @click="deliveryDetailOpen = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listBill,
  getBill,
  delBill,
  addBill,
  updateBill,
  statisticsBill,
  deliverGroup,
  deliverList,
  batchDeliver,
  batchSettle,
} from "@/api/system/bill";
import { listUser } from "@/api/system/user";
import { listCustomer } from "@/api/system/customer";
import { listRegion } from "@/api/system/region"; // 假设有一个地区API
import { upload } from "@/api/system/file";

export default {
  name: "Bill",
  data() {
    return {
      // 交票记录相关
      deliveryUserList: [], // 交票人列表
      deliveryUserLoading: false, // 交票人加载状态
      // 收据单选中相关
      selectedReceiptIds: [],
      receiptMultiple: true,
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
      // 收据单表格数据
      billList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,

      // 图片上传相关属性
      uploadUrl: process.env.VUE_APP_BASE_API + "/system/file/upload", // 上传地址
      fileList: [], // 文件列表
      uploadHeaders: {
        Authorization: "Bearer " + this.$store.getters.token, // 认证头
      },
      dialogVisible: false, // 图片预览对话框可见性
      dialogImageUrl: "", // 预览图片URL
      dateRange: [],
      // 汇总数据
      summaryAmount: 0,
      summaryTicketCount: 0,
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
        startTime: null, // 开始时间
        endTime: null, // 结束时间
        invoiceUserId: null,
        customerId: null,
        regionCode: null, // 新增地区查询参数
        receiptType: null,
        statusSet: [],
      },
      // 查询参数
      customerQueryParams: {
        pageNum: 1,
        pageSize: 9999,
        name: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        date: [{ required: true, message: "日期不能为空", trigger: "change" }],
        invoiceUserId: [
          { required: true, message: "开票人不能为空", trigger: "change" },
        ],
        customerId: [
          { required: true, message: "客户不能为空", trigger: "change" },
        ],
        regionCode: [
          { required: true, message: "地区不能为空", trigger: "change" },
        ],
        amount: [
          { required: true, message: "金额不能为空", trigger: "blur" },
          {
            pattern: /^\d+(\.\d{1,2})?$/,
            message: "请输入正确的金额格式",
            trigger: "blur",
          },
        ],
      },
      // 用户列表
      userList: [],
      // 客户列表
      customerList: [],
      userLoading: false,
      customerLoading: false,

      // 交票记录相关
      deliveryRecordOpen: false,
      deliveryRecordTitle: "交票记录",
      deliveryRecordLoading: false,
      deliveryRecordList: [],
      deliveryRecordTotal: 0,
      deliveryRecordIds: [],
      deliveryRecordSelection: [],

      // 交票记录查询参数
      deliveryRecordQueryParams: {
        pageNum: 1,
        pageSize: 10,
        userId: null,
        status: null,
        startTime: null,
        endTime: null,
      },

      // 交票详情相关
      deliveryDetailOpen: false,
      deliveryDetailTitle: "交票详情",
      deliveryDetailLoading: false,
      deliveryDetailList: [],
      groupedDeliveryDetails: [], // 分组后的交票详情

      // 交票详情查询参数
      deliveryDetailQueryParams: {
        deliveryRecordId: null,
      },

      // 收据单选中相关
      selectedReceiptIds: [],
      receiptMultiple: true,

      // 折叠面板控制
      activeCollapseNames: [], // 控制折叠面板的展开状态
    };
  },
  created() {
    this.getList();
    this.loadUserList(); // 确保加载用户列表
    this.loadCustomerList(); // 确保加载客户列表
    this.loadAreaOptions(); // 加载地区选项
  },
  methods: {
    /** 加载用户列表 */
    loadUserList() {
      listUser({ pageNum: 1, pageSize: 9999 }).then((response) => {
        this.userList = response.rows;
      });
    },

    /** 加载客户列表 */
    loadCustomerList() {
      listCustomer({ pageNum: 1, pageSize: 9999 }).then((response) => {
        this.customerList = response.rows;
      });
    },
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

    /** 搜索开票人 */
    searchUsers(query) {
      if (query !== "") {
        this.userLoading = true;
        setTimeout(() => {
          listUser({ pageNum: 1, pageSize: 9999, nickName: query }).then(
            (response) => {
              this.userList = response.rows;
              this.userLoading = false;
            }
          );
        }, 200);
      } else {
        // 如果输入为空，则获取全部用户
        this.userLoading = true;
        listUser({ pageNum: 1, pageSize: 9999 }).then((response) => {
          this.userList = response.rows;
          this.userLoading = false;
        });
      }
    },

    /** 搜索客户 */
    searchCustomers(query) {
      if (query !== "") {
        this.customerLoading = true;
        setTimeout(() => {
          listCustomer({ pageNum: 1, pageSize: 9999, name: query }).then(
            (response) => {
              this.customerList = response.rows;
              this.customerLoading = false;
            }
          );
        }, 200);
      } else {
        // 如果输入为空，则获取全部客户
        this.customerLoading = true;
        listCustomer({ pageNum: 1, pageSize: 9999 }).then((response) => {
          this.customerList = response.rows;
          this.customerLoading = false;
        });
      }
    },
    /** 查询收据单列表 */
    getList() {
      this.loading = true;

      // 并行请求列表数据和统计数据
      Promise.all([
        listBill(this.queryParams),
        statisticsBill(this.queryParams),
      ])
        .then(([listResponse, statsResponse]) => {
          // 设置列表数据
          this.billList = listResponse.rows;
          this.total = listResponse.total;

          // 设置汇总统计数据
          this.summaryAmount = statsResponse.data?.amount || 0;
          this.summaryTicketCount = statsResponse.data?.count || 0;

          this.loading = false;
        })
        .catch((error) => {
          console.error("获取数据失败:", error);
          this.loading = false;
        });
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
        date: null,
        receiptNo: null,
        invoiceUserId: null,
        customerId: null,
        customerName: null, // 添加客户名称字段
        regionCode: null,
        regionName: null,
        amount: null,
        receiptType: 0,
        status: null,
        img: null,
        ticketCount: 1,
        productType: null, // 商品种类
        unitPrice: null, // 单价
        quantity: null, // 数量
        createTime: null,
        updateTime: null,
        createBy: null,
        updateBy: null,
        remark: null,
      };
      this.fileList = [];
      this.activeCollapseNames = []; // 重置折叠面板状态
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      // 处理日期范围
      if (this.dateRange && this.dateRange.length === 2) {
        this.queryParams.startTime = this.dateRange[0];
        this.queryParams.endTime = this.dateRange[1];
      } else {
        this.queryParams.startTime = null;
        this.queryParams.endTime = null;
      }

      // 处理地区选择
      if (
        this.queryParams.regionCode &&
        this.queryParams.regionCode.length > 0
      ) {
        this.queryParams.regionCode =
          this.queryParams.regionCode[this.queryParams.regionCode.length - 1];
      } else {
        this.queryParams.regionCode = null;
      }

      // 处理客户名称
      if (this.queryParams.customerName) {
        const selectedCustomer = this.customerList.find(
          (customer) => customer.name === this.queryParams.customerName
        );
        if (selectedCustomer) {
          this.queryParams.customerId = selectedCustomer.id;
        } else {
          this.queryParams.customerId = null;
        }
      } else {
        this.queryParams.customerId = null;
      }

      // 确保 statusSet 是数组格式
      if (
        this.queryParams.statusSet &&
        !Array.isArray(this.queryParams.statusSet)
      ) {
        this.queryParams.statusSet = [this.queryParams.statusSet];
      }

      // 如果数组为空，传递 null 或不传递
      if (
        this.queryParams.statusSet &&
        this.queryParams.statusSet.length === 0
      ) {
        this.queryParams.statusSet = null;
      }

      this.queryParams.pageNum = 1;
      this.getList();
    },

    /** 更新汇总统计 */
    updateStatistics() {
      statisticsBill(this.queryParams)
        .then((response) => {
          this.summaryAmount = response.data?.amount || 0;
          this.summaryTicketCount = response.data?.count || 0;
        })
        .catch((error) => {
          console.error("获取统计数据失败:", error);
        });
    },

    /** 重置按钮操作 */
    resetQuery() {
      this.dateRange = [];
      this.resetForm("queryForm");
      this.queryParams.regionCode = null;
      this.queryParams.statusSet = []; // 重置 statusSet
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
      this.title = "添加收据单";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;
      getBill(id).then((response) => {
        this.form = response.data;

        // 获取客户名称（通过ID获取）
        if (this.form.customerId) {
          // 查找客户列表中对应ID的客户名称
          const customer = this.customerList.find(
            (c) => c.id === this.form.customerId
          );
          if (customer) {
            // 设置客户名称用于显示
            this.form.customerName = customer.name;
          } else {
            // 如果客户不在当前列表中，可能需要单独获取客户信息
            this.searchCustomersById(this.form.customerId);
          }
        }

        // 处理地区code，设置级联选择器的值
        if (this.form.regionCode) {
          this.setAreaPath(this.form.regionCode);
        }

        // 如果有商品信息，展开折叠面板
        if (
          this.form.productType ||
          this.form.unitPrice ||
          this.form.quantity
        ) {
          this.activeCollapseNames = ["productInfo"];
        }

        this.initFileList(); // 初始化文件列表
        this.open = true;
        this.title = "修改收据单";
      });
    },
    /** 根据客户ID获取客户信息 */
    searchCustomersById(customerId) {
      listCustomer({ id: customerId }).then((response) => {
        if (response.rows && response.rows.length > 0) {
          const customer = response.rows[0];
          // 确保客户在列表中
          if (!this.customerList.some((c) => c.id === customer.id)) {
            this.customerList.push(customer);
          }
          // 设置客户名称
          this.form.customerName = customer.name;
        }
      });
    },
    /** 根据地区code设置级联选择器的路径 */
    setAreaPath(regionCode) {
      const findPath = (nodes, targetCode, path = []) => {
        for (const node of nodes) {
          const currentPath = [...path, node.code];

          if (node.code === targetCode) {
            return currentPath;
          }

          if (node.children && node.children.length > 0) {
            const result = findPath(node.children, targetCode, currentPath);
            if (result) {
              return result;
            }
          }
        }
        return null;
      };

      // 如果regionCode已经是数组形式，直接赋值
      if (Array.isArray(regionCode)) {
        this.form.regionCode = regionCode;
      } else {
        // 如果regionCode是字符串，查找路径
        const path = findPath(this.areaOptions, regionCode);
        if (path) {
          this.form.regionCode = path;
        }
      }
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          // 处理地区code - 如果是数组形式，取最后一个值
          if (
            this.form.regionCode &&
            Array.isArray(this.form.regionCode) &&
            this.form.regionCode.length > 0
          ) {
            this.form.regionCode =
              this.form.regionCode[this.form.regionCode.length - 1];
          }

          if (this.form.id != null) {
            updateBill(this.form).then((response) => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addBill(this.form).then((response) => {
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
        .confirm('是否确认删除收据单编号为"' + ids + '"的数据项？')
        .then(function () {
          return delBill(ids);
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
        "system/bill/export",
        {
          ...this.queryParams,
        },
        `bill_${new Date().getTime()}.xlsx`
      );
    },
    /** 销账按钮操作 */
    /**
     * 交票操作
     */
    handleDelivery(row) {
      const id = row.id || this.ids[0];
      const actionText = "交票";

      this.$modal
        .confirm(`是否确认对收据单编号为"${id}"的数据项进行${actionText}？`)
        .then(() => {
          const updateData = {
            id: id,
            status: 1, // 未交票 -> 已交票
          };
          return updateBill(updateData);
        })
        .then(() => {
          this.getList();
          this.$modal.msgSuccess(`${actionText}成功`);
        })
        .catch(() => {});
    },

    /**
     * 批量交票操作
     */
    handleBatchDelivery() {
      if (this.ids.length === 0) {
        this.$modal.msgError("请选择要交票的票据");
        return;
      }

      this.$modal
        .confirm(`是否确认将选中的${this.ids.length}张票据进行交票？`)
        .then(() => {
          const updateData = {
            ids: this.ids,
            status: 1, // 设置状态为已交票
          };

          // 调用批量更新状态的API
          return batchDeliver(updateData);
        })
        .then(() => {
          this.getList();
          this.$modal.msgSuccess("批量交票成功");
        })
        .catch(() => {});
    },

    /**
     * 查看交票记录
     */
    viewDeliveryRecords() {
      this.deliveryRecordOpen = true;
      this.title = "交票记录";
      this.getDeliveryRecords();
    },

    /**
     * 获取交票记录列表
     */
    getDeliveryRecords() {
      this.deliveryRecordLoading = true;

      // 调用API获取交票记录列表
      deliverList(this.deliveryRecordQueryParams)
        .then((response) => {
          this.deliveryRecordList = response.rows;
          this.deliveryRecordTotal = response.total;
          this.deliveryRecordLoading = false;
        })
        .catch((error) => {
          console.error("获取交票记录失败:", error);
          this.deliveryRecordLoading = false;
          this.$modal.msgError("获取交票记录失败");
        });
    },

    /**
     * 交票记录多选框选中数据
     */
    handleDeliveryRecordSelectionChange(selection) {
      this.deliveryRecordSelection = selection;
      this.deliveryRecordIds = selection.map((item) => item.id);
      this.deliveryRecordSingle = selection.length !== 1;
      this.deliveryRecordMultiple = !selection.length;
    },

    /**
     * 查看交票详情
     */
    viewDeliveryDetails(row) {
      this.deliveryDetailQueryParams.deliveryRecordId = row.id;
      this.getDeliveryDetails(row.id);
    },

    /**
     * 获取交票详情
     */
    getDeliveryDetails(deliveryRecordId) {
      this.deliveryDetailLoading = true;

      // 调用API获取交票详情
      deliverGroup(deliveryRecordId)
        .then((response) => {
          this.deliveryDetailList = response.data;
          this.deliveryDetailLoading = false;
          this.deliveryDetailOpen = true;
        })
        .catch((error) => {
          console.error("获取交票详情失败:", error);
          this.deliveryDetailLoading = false;
          this.$modal.msgError("获取交票详情失败");
        });
    },

    /**
     * 收据单多选框选中数据
     */
    handleReceiptSelectionChange(selection) {
      this.selectedReceiptIds = selection.map((item) => item.id);
      this.receiptMultiple = selection.length === 0;
    },

    /**
     * 批量结算操作
     */
    handleBatchSettlement(ids) {
      if (ids.length === 0) {
        this.$modal.msgError("请选择要结算的收据");
        return;
      }

      this.$modal
        .confirm(`是否确认将选中的${ids.length}张收据进行批量结算？`)
        .then(() => {
          const updateData = {
            ids: ids,
            recordId: this.deliveryDetailQueryParams.deliveryRecordId, // 传递交票记录的recordId
          };

          // 调用批量结算API
          return batchSettle(updateData);
        })
        .then(() => {
          this.getList();
          this.getDeliveryDetails(
            this.deliveryDetailQueryParams.deliveryRecordId
          );
          this.$modal.msgSuccess("批量结算成功");
        })
        .catch(() => {});
    },

    /**
     * 结算分组
     */
    handleAllSettlement(group) {
      if (!group) {
        this.$modal.msgError("找不到指定的分组");
        return;
      }

      const receiptIds = group.receiptBillVos.map((receipt) => receipt.id);

      if (receiptIds.length === 0) {
        this.$modal.msgError("该分组内没有可结算的收据");
        return;
      }

      this.$modal
        .confirm(`是否确认将选中的${receiptIds.length}张收据进行批量结算？`)
        .then(() => {
          const updateData = {
            ids: receiptIds,
            recordId: this.deliveryDetailQueryParams.deliveryRecordId, // 传递交票记录的recordId
          };

          // 调用批量结算API
          return batchSettle(updateData);
        })
        .then(() => {
          this.getList();
          this.getDeliveryDetails(
            this.deliveryDetailQueryParams.deliveryRecordId
          );
          this.$modal.msgSuccess("批量结算成功");
        })
        .catch(() => {});
    },
    /**
     * 取消交票记录
     */
    handleCancelDeliveryRecord(row) {
      this.$modal
        .confirm(
          `是否确认取消交票记录 "${row.deliveryNo}"？这将使相关票据状态变为未交票。`
        )
        .then(() => {
          // 调用API取消交票记录
          const updateData = {
            id: row.id,
            status: 0, // 设置为已取消状态
          };
          return updateBill(updateData);
        })
        .then(() => {
          this.getDeliveryRecords();
          this.$modal.msgSuccess("取消交票成功");
        })
        .catch(() => {});
    },

    /**
     * 结算操作
     */
    handleSettlement(row) {
      const id = row.id || this.ids[0];
      const actionText = "结算";

      this.$modal
        .confirm(`是否确认对收据单编号为"${id}"的数据项进行${actionText}？`)
        .then(() => {
          const updateData = {
            id: id,
            status: 2, // 已交票 -> 已结算
          };
          return updateBill(updateData);
        })
        .then(() => {
          this.getList();
          this.$modal.msgSuccess(`${actionText}成功`);
        })
        .catch(() => {});
    },

    /**
     * 取消交票操作
     */
    handleCancelDelivery(row) {
      const id = row.id || this.ids[0];
      const actionText = "取消交票";

      this.$modal
        .confirm(`是否确认对收据单编号为"${id}"的数据项进行${actionText}？`)
        .then(() => {
          const updateData = {
            id: id,
            status: 0, // 已交票 -> 未交票
          };
          return updateBill(updateData);
        })
        .then(() => {
          this.getList();
          this.$modal.msgSuccess(`${actionText}成功`);
        })
        .catch(() => {});
    },

    /**
     * 取消结算操作
     */
    handleCancelSettlement(row) {
      const id = row.id || this.ids[0];
      const actionText = "取消结算";

      this.$modal
        .confirm(`是否确认对收据单编号为"${id}"的数据项进行${actionText}？`)
        .then(() => {
          const updateData = {
            id: id,
            status: 1, // 已结算 -> 已交票
          };
          return updateBill(updateData);
        })
        .then(() => {
          this.getList();
          this.$modal.msgSuccess(`${actionText}成功`);
        })
        .catch(() => {});
    },
    /**
     * 上传成功回调
     */
    handleUploadSuccess(response, file, fileList) {
      // 处理上传成功的逻辑
      console.log("上传成功回调", response);
      console.log("回调信息url", response.url);
      console.log("回调信息data", response.data);

      if (response.code === 200) {
        // 将上传的文件路径保存到表单的img字段
        // 根据响应格式，使用 response.data 获取文件路径
        if (!this.form.img) {
          this.form.img = response.data; // 使用 response.data
        } else {
          // 如果已有图片，拼接成逗号分隔的字符串
          this.form.img += "," + response.data;
        }
        this.$modal.msgSuccess("图片上传成功");
      } else {
        this.$modal.msgError("图片上传失败：" + response.msg);
      }
    },

    /**
     * 预览图片
     */
    handlePictureCardPreview(file) {
      // 预览图片在对话框中
      let previewUrl;
      if (file.response) {
        // 根据响应格式获取URL，使用 response.data
        if (file.response.data) {
          previewUrl = file.response.data;
        } else {
          previewUrl = file.response;
        }
      } else {
        previewUrl = file.url;
      }
      this.dialogImageUrl = previewUrl;
      this.dialogVisible = true;
    },

    /**
     * 移除文件回调
     */
    handleRemove(file, fileList) {
      // 处理移除文件的逻辑
      if (this.form.img) {
        let fileNameToRemove;
        if (file.response) {
          // 根据响应格式获取要移除的文件名，使用 response.data
          if (file.response.data) {
            fileNameToRemove = file.response.data;
          } else {
            fileNameToRemove = file.response;
          }
        } else {
          fileNameToRemove = file.url;
        }

        // 从img字段中移除对应的文件路径
        const imgArray = this.form.img.split(",");
        this.form.img = imgArray
          .filter((path) => path !== fileNameToRemove)
          .join(",");
      }
      this.$modal.msgSuccess("图片已删除");
    },

    /**
     * 上传前验证
     */
    beforeUpload(file) {
      // 在上传之前进行验证
      const isJPG =
        file.type === "image/jpeg" ||
        file.type === "image/png" ||
        file.type === "image/gif";
      const isLt2M = file.size / 1024 / 1024 < 2;

      if (!isJPG) {
        this.$modal.msgError("上传图片只能是 JPG/PNG/GIF 格式!");
        return false;
      }
      if (!isLt2M) {
        this.$modal.msgError("上传图片大小不能超过 2MB!");
        return false;
      }
      return isJPG && isLt2M;
    },

    /**
     * 超出数量限制回调
     */
    handleExceed(files, fileList) {
      // 处理超出文件数量限制的逻辑
      this.$modal.msgError(`最多只能上传 5 张图片`);
    },

    /**
     * 初始化文件列表（编辑时）
     */
    initFileList() {
      if (this.form.img) {
        // 如果有图片路径，将其转换为文件列表格式
        let imgPaths = [];
        if (typeof this.form.img === "string") {
          imgPaths = this.form.img.split(",").filter((path) => path.trim()); // 过滤空字符串并去除空格
        }

        this.fileList = imgPaths.map((path, index) => ({
          name: `Image ${index + 1}`,
          url: path,
          uid: Date.now() + index,
        }));
      } else {
        this.fileList = [];
      }
    },

    /**
     * 获取图片列表
     */
    getImageList(imgPath) {
      if (!imgPath) return [];

      return imgPath
        .split(",")
        .filter((path) => path.trim())
        .map((path) => {
          // 如果是完整URL，直接返回
          if (
            path.startsWith("http://") ||
            path.startsWith("https://") ||
            path.startsWith("data:")
          ) {
            return path;
          } else {
            return `${process.env.VUE_APP_BASE_API}` + path;
          }
        });
    },

    /**
     * 获取单个图片URL（用于缩略图显示）
     */
    getImageUrl(imgPath) {
      if (!imgPath) return "";

      // 获取第一个图片路径
      const firstImg = imgPath.split(",")[0];

      // 如果是完整URL，直接返回
      if (
        firstImg.startsWith("http://") ||
        firstImg.startsWith("https://") ||
        firstImg.startsWith("data:")
      ) {
        return firstImg;
      } else {
        return `${process.env.VUE_APP_BASE_API}` + firstImg;
      }
    },

    /**
     * 搜索交票人
     */
    searchDeliveryUsers(query) {
      if (query !== "") {
        this.deliveryUserLoading = true;
        setTimeout(() => {
          // 根据后端API实际接收的参数名进行调整
          listUser({ pageNum: 1, pageSize: 9999, nickName: query }).then(
            (response) => {
              this.deliveryUserList = response.rows;
              this.deliveryUserLoading = false;
            }
          );
        }, 200);
      } else {
        // 如果输入为空，则获取全部用户
        this.deliveryUserLoading = true;
        listUser({ pageNum: 1, pageSize: 9999 }).then((response) => {
          this.deliveryUserList = response.rows;
          this.deliveryUserLoading = false;
        });
      }
    },

    /**
     * 交票记录搜索按钮操作
     */
    handleDeliveryRecordQuery() {
      // 映射用户昵称为用户ID，如果用户选择了具体用户
      if (this.deliveryRecordQueryParams.operatorName) {
        const selectedUser = this.deliveryUserList.find(
          (user) =>
            user.nickName === this.deliveryRecordQueryParams.operatorName
        );
        if (selectedUser) {
          this.deliveryRecordQueryParams.operatorId = selectedUser.userId;
          this.deliveryRecordQueryParams.operatorName = null; // 清除名称参数，使用ID查询
        }
      } else {
        this.deliveryRecordQueryParams.operatorId = null;
      }

      this.deliveryRecordQueryParams.pageNum = 1;
      this.getDeliveryRecords();
    },

    /**
     * 交票记录重置按钮操作
     */
    resetDeliveryRecordQuery() {
      this.resetForm("deliveryRecordQueryForm");
      this.handleDeliveryRecordQuery();
    },

    /**
     * 预览多张图片
     */
    previewMultipleImages(imgPath) {
      if (imgPath) {
        const imgList = this.getImageList(imgPath);
        if (imgList.length > 0) {
          this.dialogImageUrl = imgList[0]; // 显示第一张
          this.dialogVisible = true;
        }
      }
    },

    /** 处理排序变化 */
    handleSortChange(column) {
      const { prop, order } = column;

      if (prop === "date") {
        if (order === "ascending") {
          this.queryParams.orderByColumn = "date";
          this.queryParams.isAsc = "asc";
        } else if (order === "descending") {
          this.queryParams.orderByColumn = "date";
          this.queryParams.isAsc = "desc";
        } else {
          // 取消排序
          this.queryParams.orderByColumn = "";
          this.queryParams.isAsc = "";
        }
      } else if (prop === "amount") {
        if (order === "ascending") {
          this.queryParams.orderByColumn = "amount";
          this.queryParams.isAsc = "asc";
        } else if (order === "descending") {
          this.queryParams.orderByColumn = "amount";
          this.queryParams.isAsc = "desc";
        } else {
          // 取消排序
          this.queryParams.orderByColumn = "";
          this.queryParams.isAsc = "";
        }
      }

      this.handleQuery();
    },
  },
};
</script>
<style scoped>
/* 汇总行容器的外边距 */
.summary-row {
  margin-top: 15px;
  margin-bottom: 15px;
}

.summary-container {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: linear-gradient(135deg, #f5f7fa 0%, #f5f7fa 100%);
  border: 1px solid #dcdfe6;
  border-radius: 8px;
  padding: 15px 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  transition: all 0.3s ease;
}

.summary-container:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transform: translateY(-1px);
}

.summary-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
  min-width: 80px;
}

.summary-label {
  font-size: 12px;
  color: #606266;
  margin-bottom: 4px;
  font-weight: normal;
}

/* 金额汇总值使用红色 */
.amount-value {
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c; /* 红色 */
  font-family: "Arial", "Helvetica", sans-serif;
}

/* 票数汇总值使用红色 */
.ticket-count-value {
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c; /* 红色 */
  font-family: "Arial", "Helvetica", sans-serif;
}

/* 记录总数保持蓝色 */
.record-count-value {
  font-size: 18px;
  font-weight: bold;
  color: #409eff; /* 蓝色 */
  font-family: "Arial", "Helvetica", sans-serif;
}

.summary-divider {
  width: 1px;
  height: 40px;
  background-color: #dcdfe6;
  opacity: 0.5;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .summary-container {
    flex-direction: column;
    gap: 10px;
    padding: 10px;
  }

  .summary-divider {
    width: 80%;
    height: 1px;
    margin: 5px 0;
  }

  .summary-item {
    width: 100%;
  }
}

.customer-info {
  margin-bottom: 15px;
  padding: 10px;
  background-color: #f8f9fa;
  border-radius: 4px;
  border-left: 4px solid #409eff;
}

.customer-info p {
  margin: 5px 0;
  font-size: 14px;
}

.customer-info strong {
  color: #333;
}
</style>