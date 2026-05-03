<script setup lang="ts">
import { computed, reactive } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { deliveryRecordApi } from '../api';

const router = useRouter();
const form = reactive({
  merchantName: '',
  paymentMethod: 'wechat',
  receivableAmount: 0,
  actualReceivedAmount: 0,
  actualWeight: 0,
  note: '',
  deliveryDate: new Date().toISOString().slice(0, 10),
  detailList: [{ productName: '', weight: '', unitPrice: '', totalPrice: 0, note: '', unit: 'KG' }],
});

const totalWeight = computed(() => Number(form.detailList.reduce((sum, item) => sum + Number(item.weight || 0), 0).toFixed(2)));
const totalReceivable = computed(() =>
  Number(form.detailList.reduce((sum, item) => sum + Number(item.weight || 0) * Number(item.unitPrice || 0), 0).toFixed(2)),
);

const addItem = () => form.detailList.push({ productName: '', weight: '', unitPrice: '', totalPrice: 0, note: '', unit: 'KG' });
const removeItem = (index: number) => form.detailList.splice(index, 1);

const submit = async () => {
  try {
    form.receivableAmount = totalReceivable.value;
    form.actualWeight = totalWeight.value;
    form.detailList = form.detailList.map((item) => ({
      ...item,
      weight: Number(item.weight || 0),
      unitPrice: Number(item.unitPrice || 0),
      totalPrice: Number((Number(item.weight || 0) * Number(item.unitPrice || 0)).toFixed(2)),
    }));
    const { regionCode, ...payload } = form as typeof form & { regionCode?: string };
    await deliveryRecordApi.create(payload);
    ElMessage.success('发布成功');
    await router.push('/dashboard');
  } catch (error) {
    ElMessage.error((error as Error).message);
  }
};
</script>

<template>
  <div class="page mobile-shell form-page">
    <div class="top-bar sticky surface-panel header-shell">
      <div>
        <h2 class="section-title">新增配送单</h2>
        <p class="muted hint">按单录入商家、支付方式和明细，适合移动端快速操作。</p>
      </div>
      <el-button @click="router.push('/dashboard')">返回首页</el-button>
    </div>

    <el-card class="block-card surface-panel">
      <el-form label-position="top" class="compact-grid">
        <el-form-item label="商家名称">
          <el-input v-model="form.merchantName" placeholder="输入商家名称" clearable />
        </el-form-item>
        <div class="two-col">
          <el-form-item label="支付方式">
            <el-radio-group v-model="form.paymentMethod" class="radio-wrap">
              <el-radio value="wechat">微信</el-radio>
              <el-radio value="cash">现金</el-radio>
              <el-radio value="ticket">票据</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="配送日期">
            <el-date-picker v-model="form.deliveryDate" type="date" value-format="YYYY-MM-DD" class="full-input" />
          </el-form-item>
        </div>
        <el-form-item label="实收金额">
          <el-input-number v-model="form.actualReceivedAmount" :min="0" :precision="2" class="full-input" />
        </el-form-item>
        <el-form-item label="整体备注">
          <el-input type="textarea" v-model="form.note" :rows="3" placeholder="补充本次配送备注" />
        </el-form-item>
      </el-form>
    </el-card>

    <section class="mt summary-card">
      <div>
        <p>总斤两</p>
        <strong>{{ totalWeight.toFixed(2) }} KG</strong>
      </div>
      <div class="divider"></div>
      <div class="right">
        <p>总应收</p>
        <strong>¥{{ totalReceivable.toFixed(2) }}</strong>
      </div>
    </section>

    <el-card class="mt block-card surface-panel">
      <template #header>
        <div class="header-row">
          <span>配送明细</span>
          <el-button type="primary" plain @click="addItem">添加子项</el-button>
        </div>
      </template>
      <div v-for="(item, idx) in form.detailList" :key="idx" class="item-card">
        <div class="item-card-head">
          <strong>明细 {{ idx + 1 }}</strong>
          <el-button :disabled="form.detailList.length === 1" type="danger" link @click="removeItem(idx)">删除</el-button>
        </div>
        <div class="item-row">
          <el-input v-model="item.productName" placeholder="品名" clearable />
          <el-input v-model="item.weight" type="number" placeholder="斤两" clearable />
          <el-input v-model="item.unitPrice" type="number" placeholder="单价" clearable />
          <el-input v-model="item.note" placeholder="备注" clearable />
        </div>
      </div>
    </el-card>

    <div class="action-bar">
      <el-button class="ghost" @click="router.push('/dashboard')">取消</el-button>
      <el-button type="primary" class="publish" @click="submit">确认发布</el-button>
    </div>
  </div>
</template>

<style scoped>
.sticky {
  position: sticky;
  top: 0;
  z-index: 10;
}
.header-shell {
  padding: 14px;
}
.header-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
}
.hint {
  margin: 4px 0 0;
  font-size: 12px;
}
.two-col {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
}
.radio-wrap {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
}
.summary-card {
  border-radius: 22px;
  padding: 18px;
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: linear-gradient(135deg, #0058bc, #0070eb);
  box-shadow: 0 10px 22px rgba(0, 88, 188, 0.2);
}
.summary-card p {
  margin: 0;
  font-size: 12px;
  opacity: 0.8;
}
.summary-card strong {
  font-size: 26px;
}
.divider {
  width: 1px;
  height: 38px;
  background: rgba(255, 255, 255, 0.35);
}
.right {
  text-align: right;
}
.mt {
  margin-top: 16px;
}
.item-card {
  border: 1px solid var(--border);
  border-radius: 16px;
  padding: 12px;
  margin-bottom: 12px;
  background: #fff;
}
.item-card-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 10px;
}
.item-row {
  display: grid;
  grid-template-columns: 2fr 1fr 1fr 2fr;
  gap: 8px;
}
.action-bar {
  position: sticky;
  bottom: 0;
  margin-top: 16px;
  display: grid;
  grid-template-columns: 1fr 1.4fr;
  gap: 8px;
  padding: 10px;
  border-radius: 18px 18px 0 0;
  background: rgba(255, 255, 255, 0.94);
  backdrop-filter: blur(8px);
  box-shadow: 0 -8px 22px rgba(0, 88, 188, 0.1);
}
.full-input {
  width: 100%;
}
.ghost {
  border-radius: 12px;
}
.publish {
  border-radius: 12px;
}
@media (max-width: 768px) {
  .two-col,
  .item-row {
    grid-template-columns: 1fr;
  }
}
</style>
