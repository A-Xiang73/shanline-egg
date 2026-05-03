<script setup lang="ts">
import { computed, onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import BottomNav from '../components/BottomNav.vue';
import { deliveryRecordApi } from '../api';
import { useAuthStore } from '../stores/auth';

const router = useRouter();
const authStore = useAuthStore();
const records = ref<any[]>([]);
const loading = ref(false);

const load = async () => {
  try {
    loading.value = true;
    const resp = await deliveryRecordApi.list({ pageNum: 1, pageSize: 20 });
    records.value = resp.data || [];
    if (unsettledRecords.value.length > 0) {
      const out = unsettledRecords.value.reduce((sum, item) => sum + Number(item.actualWeight || 0), 0);
      const input = unsettledRecords.value.reduce((sum, item) => sum + Number(item.actualWeight || 0), 0);
      totalWeightOut.value = outWeightInput.value ?? out;
      totalWeightIn.value = inWeightInput.value ?? input;
    } else {
      totalWeightOut.value = null;
      totalWeightIn.value = null;
    }
  } catch (error) {
    ElMessage.error((error as Error).message);
  } finally {
    loading.value = false;
  }
};

const unsettledRecords = computed(() => records.value.filter((item) => Number(item.settleStatus || 0) === 0));
const totalReceived = computed(() => unsettledRecords.value.reduce((sum, item) => sum + Number(item.actualReceivedAmount || 0), 0));
const ticketCount = computed(() => unsettledRecords.value.filter((item) => item.paymentMethod === 'ticket').length);
const ticketAmount = computed(() => unsettledRecords.value.filter((item) => item.paymentMethod === 'ticket').reduce((sum, item) => sum + Number(item.actualReceivedAmount || 0), 0));
const totalWeightOut = ref<number | null>(null);
const totalWeightIn = ref<number | null>(null);
const outWeightInput = ref<number | null>(null);
const inWeightInput = ref<number | null>(null);
const soldWeight = computed(() => unsettledRecords.value.reduce((sum, item) => sum + Number(item.actualWeight || 0), 0));
const errorKg = computed(() => {
  if (outWeightInput.value == null || inWeightInput.value == null) return '0.000';
  return (Number(outWeightInput.value) - Number(inWeightInput.value) - soldWeight.value).toFixed(3);
});
const todayRecords = computed(() => unsettledRecords.value.length);
const firstRecord = computed(() => unsettledRecords.value[0]);
const canSettle = computed(() => unsettledRecords.value.length > 0 && outWeightInput.value != null && inWeightInput.value != null);

const settle = async () => {
  try {
    if (!window.confirm('确认结算当前用户未结算的全部配送流水吗？')) return;
    if (outWeightInput.value == null || inWeightInput.value == null) {
      ElMessage.error('请先填写出库和入库数据后再结算');
      return;
    }
    const userName = authStore.user?.nickName || authStore.user?.userName || '未命名';
    const userId = authStore.user?.userId ?? undefined;
    const resp = await deliveryRecordApi.settleCurrentUser({ userId, userName, outWeight: outWeightInput.value, inWeight: inWeightInput.value });
    ElMessage.success(`结算成功，已汇总 ${resp.data.settledCount} 条流水`);
    await load();
  } catch (error) {
    ElMessage.error((error as Error).message);
  }
};

const formatTime = (value: string) => {
  if (!value) return '--:--';
  const d = new Date(value);
  if (Number.isNaN(d.getTime())) return '--:--';
  return `${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')}`;
};

onMounted(load);
</script>

<template>
  <div class="page mobile-shell dashboard-page">
    <header class="dash-header surface-panel">
      <div class="brand">
        <div class="avatar">L</div>
        <div>
          <span>Logistics Pro</span>
          <p>移动端业务工作台</p>
        </div>
      </div>
      <div class="header-actions">
        <el-button link @click="router.push('/history')">历史</el-button>
        <el-button circle class="profile-shortcut" @click="router.push('/profile')">
          {{ authStore.user?.nickName || authStore.user?.userName || '我' }}
        </el-button>
      </div>
    </header>

    <section class="hero-card hero-grid">
      <div>
        <div class="muted hero-label">总实收金额</div>
        <div class="hero-money">¥ {{ totalReceived.toFixed(2) }}</div>
      </div>
      <div class="metrics-grid">
        <div class="metric">
          <div class="muted">票据总数量</div>
          <strong>{{ ticketCount }}</strong>
        </div>
        <div class="metric">
          <div class="muted">票据总金额</div>
          <strong>¥ {{ ticketAmount.toFixed(2) }}</strong>
        </div>
        <div class="metric input-card">
          <label>出库总斤</label>
          <el-input-number v-model="outWeightInput" :min="0" :precision="3" class="full-input" />
        </div>
        <div class="metric input-card">
          <label>入库总斤</label>
          <el-input-number v-model="inWeightInput" :min="0" :precision="3" class="full-input" />
        </div>
      </div>
    </section>

    <section class="error-card surface-panel">
      <div>
        <div class="error-title">本次配送误差分析</div>
        <div class="muted">误差 = 出库 - 入库 - 卖出</div>
      </div>
      <strong>{{ errorKg }} KG</strong>
    </section>

    <section class="summary-bento">
      <div class="summary-head">
        <span>本次销售概况</span>
        <em>{{ firstRecord?.deliveryDate || '未选择' }}</em>
      </div>
      <div class="summary-grid">
        <div class="summary-card">
          <p>总斤两 (SOLD)</p>
          <strong>{{ totalWeightOut == null ? '未填写' : totalWeightOut.toFixed(1) }}</strong>
          <span>KG</span>
        </div>
        <div class="summary-card">
          <p>总应收 (RECEIVABLE)</p>
          <strong>¥{{ totalReceived.toFixed(2) }}</strong>
        </div>
      </div>
    </section>

    <section class="py-2">
      <button class="settle-btn" type="button" :disabled="!canSettle" @click="settle">
        <span>结算本次配送</span>
      </button>
    </section>

    <section class="space-y-4">
      <div class="section-head">
        <h2>配送流水记录</h2>
        <button class="text-btn" @click="router.push('/history')">查看全部</button>
      </div>

      <div v-if="loading" class="empty-state muted">加载中...</div>
      <div v-else-if="!records.length" class="empty-state muted">暂无配送记录</div>

      <div v-for="item in records" :key="item.id" class="record-card">
        <div class="record-top">
          <div class="record-left">
            <div class="icon-wrap">
              <span class="material-symbols-outlined">store</span>
            </div>
            <div>
              <h3>{{ item.merchantName }}</h3>
              <div class="tag-row">
                <span class="tag">{{ item.paymentMethod === 'wechat' ? '微信支付' : item.paymentMethod === 'cash' ? '现金' : '票据' }}</span>
                <span class="time-tag">{{ formatTime(item.createdAt) }}</span>
              </div>
            </div>
          </div>
          <div class="record-right">
            <p>合计实收</p>
            <strong>¥{{ Number(item.actualReceivedAmount || 0).toFixed(2) }}</strong>
          </div>
        </div>

        <div v-if="item.detailList?.length" class="detail-list">
          <div v-for="(d, idx) in item.detailList.slice(0, 2)" :key="idx" class="detail-row">
            <span class="detail-name">{{ d.productName }}</span>
            <span class="detail-amount">{{ Number(d.weight || 0).toFixed(1) }} KG × ¥{{ Number(d.unitPrice || 0).toFixed(1) }}</span>
          </div>
        </div>

        <div class="record-actions">
          <el-button size="small" @click="router.push(`/delivery/${item.id}`)">查看</el-button>
        </div>
      </div>
    </section>

    <div class="bottom-spacer"></div>

    <BottomNav active="dashboard" />
  </div>
</template>

<style scoped>
.dashboard-page {
  padding-bottom: 122px;
}
.dash-header {
  position: sticky;
  top: 0;
  z-index: 10;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  padding: 14px;
  margin-bottom: 12px;
  backdrop-filter: blur(22px);
  -webkit-backdrop-filter: blur(22px);
  background: rgba(255, 255, 255, 0.9);
}
.header-actions {
  display: flex;
  align-items: center;
  gap: 8px;
}
.profile-shortcut {
  min-width: 64px;
  height: 34px;
  padding: 0 12px;
  border-radius: 999px;
  white-space: nowrap;
  font-size: 12px;
  font-weight: 700;
}
.brand {
  display: flex;
  align-items: center;
  gap: 10px;
  font-weight: 800;
  color: var(--primary);
}
.brand p {
  margin: 3px 0 0;
  font-size: 12px;
  color: var(--text-soft);
  font-weight: 500;
}
.avatar {
  width: 38px;
  height: 38px;
  border-radius: 14px;
  display: grid;
  place-items: center;
  color: #fff;
  background: linear-gradient(135deg, #0058bc, #0070eb);
  box-shadow: 0 10px 22px rgba(0, 88, 188, 0.2);
}
.hero-grid {
  display: grid;
  gap: 16px;
}
.hero-label {
  font-size: 13px;
  color: rgba(255, 255, 255, 0.8);
}
.hero-money {
  margin-top: 4px;
  font-size: clamp(32px, 8vw, 40px);
  font-weight: 800;
  color: #fff;
  letter-spacing: 0.2px;
}
.hero-chip {
  margin-top: 8px;
  width: fit-content;
  padding: 4px 10px;
  border-radius: 999px;
  font-size: 12px;
  background: rgba(255, 255, 255, 0.15);
  color: #fff;
}
.metrics-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 10px;
}
.metric {
  background: rgba(255, 255, 255, 0.16);
  border-radius: 14px;
  padding: 12px;
  min-height: 86px;
}
.metric .muted {
  color: rgba(255, 255, 255, 0.75);
  font-size: 12px;
}
.metric strong {
  color: #fff;
}
.input-card {
  display: grid;
  gap: 8px;
}
.input-card label {
  font-size: 12px;
  color: rgba(255, 255, 255, 0.9);
  font-weight: 700;
}
.full-input {
  width: 100%;
}
.error-card {
  margin-top: 12px;
  color: #0f5f27;
  padding: 14px 16px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  border-radius: 22px;
}
.error-title {
  font-weight: 700;
}
.summary-bento {
  margin-top: 12px;
}
.summary-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: rgba(233, 238, 250, 0.95);
  padding: 12px 14px;
  border-radius: 18px 18px 0 0;
  font-weight: 800;
}
.summary-head em {
  font-style: normal;
  font-size: 12px;
  color: var(--text-soft);
  font-weight: 600;
}
.summary-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 10px;
  background: #fff;
  padding: 14px;
  border-radius: 0 0 18px 18px;
}
.summary-card {
  background: #fff;
  border: 1px solid rgba(148, 163, 184, 0.12);
  border-radius: 16px;
  padding: 14px;
}
.summary-card p {
  margin: 0 0 8px;
  font-size: 12px;
  color: var(--text-soft);
}
.summary-card strong {
  font-size: 22px;
}
.summary-card span {
  font-size: 10px;
  color: #888;
  font-weight: 700;
  margin-left: 4px;
}
.settle-btn {
  width: 100%;
  height: 56px;
  border: 0;
  border-radius: 18px;
  color: #fff;
  font-weight: 800;
  background: linear-gradient(135deg, #0058bc, #0070eb);
  box-shadow: 0 12px 24px rgba(0, 88, 188, 0.22);
}
.settle-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}
.section-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
}
.section-head h2 {
  margin: 0;
  font-size: 18px;
  font-weight: 800;
}
.text-btn {
  border: 0;
  background: transparent;
  color: var(--primary);
  font-weight: 800;
}
.record-card {
  background: #fff;
  border-radius: 22px;
  padding: 16px;
  box-shadow: 0 10px 24px rgba(15, 23, 42, 0.06);
  margin-top: 12px;
  border: 1px solid rgba(148, 163, 184, 0.12);
}
.record-top {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  align-items: flex-start;
}
.record-left {
  display: flex;
  gap: 12px;
  min-width: 0;
}
.icon-wrap {
  width: 48px;
  height: 48px;
  border-radius: 16px;
  background: #eef4ff;
  display: grid;
  place-items: center;
  color: var(--primary);
  flex: none;
}
.record-left h3 {
  margin: 0;
  font-size: 16px;
  font-weight: 800;
}
.tag-row {
  display: flex;
  gap: 8px;
  margin-top: 8px;
  flex-wrap: wrap;
}
.tag,
.time-tag {
  padding: 4px 10px;
  border-radius: 999px;
  font-size: 11px;
  font-weight: 700;
}
.tag {
  background: #dcfce7;
  color: #006e28;
}
.time-tag {
  background: #eef2ff;
  color: #596076;
}
.record-right {
  text-align: right;
}
.record-right p {
  margin: 0;
  font-size: 11px;
  font-weight: 800;
  color: var(--text-soft);
}
.record-right strong {
  font-size: 22px;
  color: var(--primary);
}
.detail-list {
  margin-top: 12px;
  padding-top: 12px;
  border-top: 1px dashed rgba(0, 0, 0, 0.08);
  display: grid;
  gap: 8px;
}
.detail-row {
  display: flex;
  justify-content: space-between;
  gap: 10px;
  font-size: 13px;
}
.detail-name {
  color: var(--text-soft);
}
.detail-amount {
  font-weight: 600;
  color: #222;
  text-align: right;
}
.record-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 12px;
}
.empty-state {
  text-align: center;
  padding: 16px 0;
}
.py-2 {
  margin-top: 16px;
  margin-bottom: 16px;
}
.bottom-spacer {
  height: 30px;
}
@media (max-width: 768px) {
  .metrics-grid,
  .summary-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
  .record-card {
    padding: 16px;
  }
  .record-top {
    flex-direction: column;
  }
  .record-right {
    text-align: left;
  }
}
</style>
