<script setup lang="ts">
import { computed, onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { deliveryRecordApi } from '../api';

type SummaryRecord = {
  id: number | string;
  startTime?: string;
  endTime?: string;
  soldWeight?: number | string;
  soldCount?: number | string;
  receivableAmount?: number | string;
  actualReceivedAmount?: number | string;
  ticketCount?: number | string;
  ticketAmount?: number | string;
  outWeight?: number | string;
  inWeight?: number | string;
  errorAmount?: number | string;
};

const router = useRouter();
const loading = ref(false);
const records = ref<SummaryRecord[]>([]);
const timeRange = ref<[Date, Date] | null>(null);

const formatDateTime = (value?: string) => {
  if (!value) return '--';
  return value.replace('T', ' ').slice(0, 16);
};

const formatNumber = (value?: number | string) => {
  const num = Number(value ?? 0);
  return Number.isFinite(num) ? num.toFixed(2) : '0.00';
};

const formatCount = (value?: number | string) => {
  const num = Number(value ?? 0);
  return Number.isFinite(num) ? String(num) : '0';
};

const load = async () => {
  try {
    loading.value = true;
    const params: Record<string, unknown> = { pageNum: 1, pageSize: 20 };

    if (timeRange.value?.length === 2) {
      const [start, end] = timeRange.value;
      params.startTime = start.toISOString();
      params.endTime = end.toISOString();
    }

    const resp = await deliveryRecordApi.summaries(params);
    const payload = resp.data as unknown;
    records.value = Array.isArray(payload) ? (payload as SummaryRecord[]) : (payload as { records?: SummaryRecord[] })?.records || [];
  } catch (error) {
    ElMessage.error((error as Error).message);
  } finally {
    loading.value = false;
  }
};

const onRangeChange = () => {
  void load();
};

const resetFilters = () => {
  timeRange.value = null;
  void load();
};

const titleRange = computed(() => {
  if (!timeRange.value?.length) return '查看配送汇总历史记录。';
  const [start, end] = timeRange.value;
  return `查看 ${start.toLocaleDateString()} 至 ${end.toLocaleDateString()} 的配送汇总记录。`;
});

onMounted(load);
</script>

<template>
  <div class="page mobile-shell history-page">
    <div class="top-bar sticky surface-panel header-shell">
      <div>
        <h2 class="section-title">配送汇总历史</h2>
        <p class="muted hint">{{ titleRange }}</p>
      </div>
      <el-button @click="router.push('/dashboard')">返回首页</el-button>
    </div>

    <el-card class="mt block-card surface-panel">
      <div class="filter-row">
        <el-date-picker
          v-model="timeRange"
          type="datetimerange"
          range-separator="至"
          start-placeholder="配送开始时间"
          end-placeholder="配送结束时间"
          value-format="YYYY-MM-DDTHH:mm:ss"
          format="YYYY-MM-DD HH:mm"
          clearable
          @change="onRangeChange"
        />
        <el-button @click="resetFilters">重置</el-button>
      </div>
    </el-card>

    <el-card class="mt block-card surface-panel">
      <div v-loading="loading" class="history-list">
        <div v-if="!records.length" class="empty-state muted">暂无汇总记录</div>
        <div v-for="item in records" :key="item.id" class="summary-card" role="button" tabindex="0" @click="router.push(`/delivery/${item.id}`)">
          <div class="summary-head">
            <strong>{{ formatDateTime(item.startTime) }} - {{ formatDateTime(item.endTime) }}</strong>
          </div>
          <div class="summary-grid">
            <div class="summary-item"><span>卖出的总斤两</span><strong>{{ formatNumber(item.soldWeight) }}</strong></div>
            <div class="summary-item"><span>卖出的总单数</span><strong>{{ formatCount(item.soldCount) }}</strong></div>
            <div class="summary-item"><span>应收总钱</span><strong>¥{{ formatNumber(item.receivableAmount) }}</strong></div>
            <div class="summary-item"><span>实收总钱</span><strong>¥{{ formatNumber(item.actualReceivedAmount) }}</strong></div>
            <div class="summary-item"><span>票据张数</span><strong>{{ formatCount(item.ticketCount) }}</strong></div>
            <div class="summary-item"><span>票据总金额</span><strong>¥{{ formatNumber(item.ticketAmount) }}</strong></div>
            <div class="summary-item"><span>出库重量</span><strong>{{ formatNumber(item.outWeight) }}</strong></div>
            <div class="summary-item"><span>入库重量</span><strong>{{ formatNumber(item.inWeight) }}</strong></div>
          </div>
          <div class="summary-error">误差：<strong>{{ formatNumber(item.weightError) }}</strong></div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<style scoped>
.history-page {
  padding-bottom: 122px;
}
.header-shell {
  padding: 14px;
}
.hint {
  margin: 4px 0 0;
  font-size: 12px;
}
.filter-row {
  display: flex;
  gap: 8px;
  align-items: center;
  flex-wrap: wrap;
}
.mt {
  margin-top: 12px;
}
.history-list {
  display: grid;
  gap: 12px;
}
.summary-card {
  border: 1px solid rgba(148, 163, 184, 0.14);
  border-radius: 18px;
  padding: 14px;
  background: #fff;
  display: grid;
  gap: 12px;
  cursor: pointer;
  box-shadow: 0 10px 24px rgba(15, 23, 42, 0.05);
}
.summary-card:hover {
  box-shadow: 0 14px 28px rgba(15, 23, 42, 0.08);
}
.summary-head {
  font-size: 14px;
  font-weight: 800;
  color: var(--text);
}
.summary-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 10px;
}
.summary-item {
  background: #f8fafc;
  border-radius: 14px;
  padding: 10px;
  display: grid;
  gap: 4px;
}
.summary-item span {
  font-size: 12px;
  color: var(--muted);
}
.summary-item strong {
  font-size: 15px;
  color: var(--text);
}
.summary-error {
  color: #d93025;
  font-weight: 700;
}
.empty-state {
  text-align: center;
  padding: 18px 0 6px;
}
@media (max-width: 768px) {
  .filter-row {
    align-items: stretch;
  }
  .filter-row .el-date-editor,
  .filter-row .el-button {
    width: 100%;
  }
  .summary-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}
</style>
