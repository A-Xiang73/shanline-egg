<script setup lang="ts">
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { deliveryRecordApi } from '../api';

const route = useRoute();
const router = useRouter();
const loading = ref(false);
const detail = ref<any | null>(null);

const load = async () => {
  try {
    loading.value = true;
    const resp = await deliveryRecordApi.summaryDetail(String(route.params.id));
    detail.value = resp.data;
  } catch (error) {
    ElMessage.error((error as Error).message);
  } finally {
    loading.value = false;
  }
};

const formatNumber = (value?: number | string) => {
  const num = Number(value ?? 0);
  return Number.isFinite(num) ? num.toFixed(2) : '0.00';
};

const summary = computed(() => detail.value?.summary ?? {});
const records = computed(() => detail.value?.records ?? []);

onMounted(load);
</script>

<template>
  <div class="page mobile-shell detail-page">
    <div class="top-bar sticky surface-panel header-shell">
      <div>
        <h2 class="section-title">配送汇总详情</h2>
        <p class="muted hint">查看该汇总记录下绑定的配送流水。</p>
      </div>
      <el-button @click="router.push('/history')">返回历史</el-button>
    </div>

    <el-card v-loading="loading" class="block-card surface-panel">
      <div v-if="detail" class="summary-wrap">
        <div class="detail-head">
          <div>
            <el-tag type="primary">汇总 #{{ summary.id }}</el-tag>
            <p class="muted detail-meta">时间：{{ summary.beginTime }} - {{ summary.endTime }}</p>
          </div>
        </div>

        <div class="summary-grid">
          <div class="summary-item"><span>配送流水条数</span><strong>{{ records.length }}</strong></div>
          <div class="summary-item"><span>应收总金额</span><strong>¥{{ formatNumber(summary.receivableAmount) }}</strong></div>
          <div class="summary-item"><span>实收总金额</span><strong>¥{{ formatNumber(summary.actualReceivedAmount) }}</strong></div>
          <div class="summary-item"><span>票据张数</span><strong>{{ summary.ticketCount ?? 0 }}</strong></div>
          <div class="summary-item"><span>票据总金额</span><strong>¥{{ formatNumber(summary.ticketAmount) }}</strong></div>
          <div class="summary-item"><span>卖出重量</span><strong>{{ formatNumber(summary.soldWeight) }}</strong></div>
          <div class="summary-item"><span>出库重量</span><strong>{{ formatNumber(summary.outWeight) }}</strong></div>
          <div class="summary-item"><span>入库重量</span><strong>{{ formatNumber(summary.inWeight) }}</strong></div>
        </div>

        <div class="summary-error">误差：<strong>{{ formatNumber(summary.weightError) }}</strong></div>

        <el-divider />

        <div class="records-title">绑定的配送流水</div>
        <div class="record-list">
          <div v-for="item in records" :key="item.id" class="record-card">
            <div class="record-head">
              <div>
                <strong>{{ item.merchantName }}</strong>
                <div class="muted small">{{ item.sequenceNo }} · {{ item.deliveryDate }}</div>
              </div>
              <div class="money">¥{{ formatNumber(item.actualReceivedAmount) }}</div>
            </div>
            <div class="record-grid">
              <div><span>支付方式</span><strong>{{ item.paymentMethod }}</strong></div>
              <div><span>应收金额</span><strong>¥{{ formatNumber(item.receivableAmount) }}</strong></div>
              <div><span>实际重量</span><strong>{{ formatNumber(item.actualWeight) }}</strong></div>
              <div><span>状态</span><strong>{{ item.settleStatus === 1 ? '已结算' : '未结算' }}</strong></div>
            </div>
            <div v-if="item.note" class="record-note">备注：{{ item.note }}</div>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<style scoped>
.header-shell {
  padding: 14px;
}
.detail-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
}
.detail-meta {
  margin: 6px 0 0;
  font-size: 12px;
}
.hint {
  margin: 4px 0 0;
  font-size: 12px;
}
.summary-wrap {
  display: grid;
  gap: 14px;
}
.summary-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 10px;
}
.summary-item {
  background: #f8fafc;
  border-radius: 12px;
  padding: 10px;
  display: grid;
  gap: 4px;
}
.summary-item span,
.record-grid span,
.small {
  font-size: 12px;
  color: var(--muted);
}
.summary-item strong,
.record-grid strong {
  font-size: 15px;
  color: var(--text);
}
.summary-error {
  color: #d93025;
  font-weight: 700;
}
.records-title {
  font-weight: 700;
  font-size: 15px;
}
.record-list {
  display: grid;
  gap: 10px;
}
.record-card {
  border: 1px solid var(--border);
  border-radius: 14px;
  padding: 12px;
  display: grid;
  gap: 10px;
  background: #fff;
}
.record-head {
  display: flex;
  justify-content: space-between;
  gap: 12px;
}
.money {
  font-size: 18px;
  font-weight: 800;
  color: var(--primary);
}
.record-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 10px;
}
.record-grid > div {
  background: #f8fafc;
  border-radius: 12px;
  padding: 10px;
  display: grid;
  gap: 4px;
}
.record-note {
  font-size: 13px;
  color: var(--text);
}
</style>
