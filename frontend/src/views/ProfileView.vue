<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import BottomNav from '../components/BottomNav.vue';
import { attendanceApi, profileApi } from '../api';
import type { Profile } from '../types';
import { useAuthStore } from '../stores/auth';

type HistoryItem = {
  type: string;
  date: string;
  time: string;
  title: string;
  status: string;
  remark: string;
  rangeEnd?: string;
};

type CalendarCell = {
  key: string;
  day: number | '';
  outside: boolean;
  dateKey: string;
};

const router = useRouter();
const authStore = useAuthStore();
const loading = ref(false);
const attendanceLoading = ref(false);
const historyLoading = ref(false);

const profile = reactive<Profile>({
  id: 0,
  name: '',
  phone: '',
  avatarUrl: '',
  role: '',
});

const attendanceCount = ref(0);
const signInDone = ref(false);
const signInTime = ref('');
const signInCountKey = 'profile_signin_count';
const makeupDialogVisible = ref(false);
const makeupDate = ref('');
const makeupReason = ref('');
const leaveDialogVisible = ref(false);
const leaveReason = ref('');
const leaveDateRange = ref<[string, string] | null>(null);
const leaveType = ref('personal');
const submittingLeave = ref(false);
const historyItems = ref<HistoryItem[]>([]);
const selectedDate = ref('');
const currentMonth = ref(new Date());
const showHistoryPanel = ref(false);
const leaveConflictDates = ref<string[]>([]);

const pad = (n: number) => String(n).padStart(2, '0');
const formatDateKey = (date: Date) => `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())}`;
const formatMonthKey = (date: Date) => `${date.getFullYear()}-${pad(date.getMonth() + 1)}`;

const displayName = computed(() => profile.name || authStore.user?.nickName || authStore.user?.userName || '员工');
const displayPhone = computed(() => profile.phone || '暂无手机号');
const roleLabel = computed(() => profile.role || '配送员工');
const signText = computed(() => (signInDone.value ? '今日已签到' : '今日未签到'));
const monthLabel = computed(() => `${currentMonth.value.getFullYear()}年${currentMonth.value.getMonth() + 1}月`);
const todayKey = computed(() => formatDateKey(new Date()));
const currentMonthSignCount = computed(() => {
  const monthKey = formatMonthKey(currentMonth.value);
  const days = new Set(
    historyItems.value
      .filter((item) => item.type === 'attendance' && item.date.startsWith(monthKey))
      .map((item) => item.date),
  );
  return days.size;
});

const historyMap = computed(() => {
  return historyItems.value.reduce<Record<string, HistoryItem[]>>((map, item) => {
    const dates = item.type === 'leave' ? expandLeaveRange(item) : [item.date];
    dates.forEach((dateKey) => {
      if (!map[dateKey]) map[dateKey] = [];
      map[dateKey].push(item);
    });
    return map;
  }, {});
});

const monthDays = computed<CalendarCell[]>(() => {
  const year = currentMonth.value.getFullYear();
  const month = currentMonth.value.getMonth();
  const firstDay = new Date(year, month, 1);
  const startWeekDay = (firstDay.getDay() + 6) % 7;
  const daysInMonth = new Date(year, month + 1, 0).getDate();
  const cells: CalendarCell[] = [];

  for (let i = 0; i < startWeekDay; i += 1) {
    cells.push({ key: `prev-${i}`, day: '', outside: true, dateKey: '' });
  }

  for (let day = 1; day <= daysInMonth; day += 1) {
    const dateKey = `${year}-${pad(month + 1)}-${pad(day)}`;
    cells.push({ key: dateKey, day, outside: false, dateKey });
  }

  while (cells.length % 7 !== 0) {
    cells.push({ key: `next-${cells.length}`, day: '', outside: true, dateKey: '' });
  }

  return cells;
});

const selectedDateItems = computed(() => historyMap.value[selectedDate.value] || []);
const visibleHistoryItems = computed(() => {
  if (!showHistoryPanel.value) return [];
  return historyItems.value;
});
const leaveTakenDates = computed(() => {
  const dates = new Set<string>();
  historyItems.value.forEach((item) => {
    if (item.type !== 'leave') return;
    expandLeaveRange(item).forEach((dateKey) => dates.add(dateKey));
  });
  return Array.from(dates).sort();
});

const leaveConflictDisplayDates = computed(() => {
  const today = todayKey.value;
  return leaveConflictDates.value
    .filter((date) => date >= today)
    .sort()
    .map((date) => {
      const [year, month, day] = date.split('-');
      return `${Number(month)}月${Number(day)}号`;
    });
});

const expandLeaveRange = (item: HistoryItem) => {
  if (item.type !== 'leave') return [item.date];
  const end = item.rangeEnd || item.date;
  const startDate = new Date(item.date);
  const endDate = new Date(end);
  const dates: string[] = [];
  for (let d = new Date(startDate); d <= endDate; d.setDate(d.getDate() + 1)) {
    dates.push(formatDateKey(d));
  }
  return dates;
};

const getLeaveOverlapDates = (startDateStr: string, endDateStr: string) => {
  const start = new Date(startDateStr);
  const end = new Date(endDateStr);
  const overlaps = new Set<string>();

  for (const item of historyItems.value) {
    if (item.type !== 'leave') continue;
    const itemStart = new Date(item.date);
    const itemEnd = new Date(item.rangeEnd || item.date);
    const overlapStart = start > itemStart ? start : itemStart;
    const overlapEnd = end < itemEnd ? end : itemEnd;

    if (overlapStart <= overlapEnd) {
      for (let d = new Date(overlapStart); d <= overlapEnd; d.setDate(d.getDate() + 1)) {
        overlaps.add(formatDateKey(d));
      }
    }
  }

  return Array.from(overlaps).sort();
};

const dayStatus = (dateKey: string) => {
  if (!dateKey) return 'none';
  const items = historyMap.value[dateKey];
  if (!items?.length) return 'none';
  if (items.some((item) => item.type === 'leave')) return 'leave';
  if (items.some((item) => item.type === 'attendance' && item.title === '补签')) return 'makeup';
  if (items.some((item) => item.type === 'attendance')) return 'sign';
  return 'none';
};

const selectDate = (dateKey: string) => {
  selectedDate.value = dateKey;
};

const isToday = (dateKey: string) => dateKey === todayKey.value;

const prevMonth = () => {
  currentMonth.value = new Date(currentMonth.value.getFullYear(), currentMonth.value.getMonth() - 1, 1);
};

const nextMonth = () => {
  currentMonth.value = new Date(currentMonth.value.getFullYear(), currentMonth.value.getMonth() + 1, 1);
};

const goHistory = () => router.push('/history');
const goSettings = () => router.push('/dashboard');
const toggleHistoryPanel = () => {
  showHistoryPanel.value = !showHistoryPanel.value;
};

const loadProfile = async () => {
  try {
    loading.value = true;
    const p = await profileApi.get();
    Object.assign(profile, p.data);
  } catch (error) {
    ElMessage.error((error as Error).message);
  } finally {
    loading.value = false;
  }
};

const loadAttendanceState = async () => {
  try {
    attendanceLoading.value = true;
    const resp = await attendanceApi.today();
    signInDone.value = Boolean(resp.data?.signed);
    signInTime.value = resp.data?.signInTime || '';
  } catch (error) {
    ElMessage.error((error as Error).message);
  } finally {
    attendanceLoading.value = false;
  }
};

const loadHistory = async () => {
  try {
    historyLoading.value = true;
    const resp = await attendanceApi.history({});
    historyItems.value = Array.isArray(resp.data)
      ? (resp.data as HistoryItem[])
      : [];
  } catch {
    historyItems.value = [];
  } finally {
    historyLoading.value = false;
  }
};

const refreshAll = async () => {
  await Promise.all([loadAttendanceState(), loadHistory()]);
  attendanceCount.value = currentMonthSignCount.value;
};

const saveAttendanceState = () => {
  localStorage.setItem(signInCountKey, String(attendanceCount.value));
};

const signIn = async () => {
  if (signInDone.value) {
    ElMessage.info('今天已经签到过了');
    return;
  }
  try {
    const resp = await attendanceApi.signIn();
    signInDone.value = true;
    signInTime.value = resp.data?.signInTime || '';
    await loadHistory();
    attendanceCount.value = currentMonthSignCount.value;
    saveAttendanceState();
    ElMessage.success('签到成功');
  } catch (error) {
    ElMessage.error((error as Error).message);
  }
};

const openMakeupDialog = () => {
  makeupDate.value = '';
  makeupReason.value = '';
  makeupDialogVisible.value = true;
};

const makeUpSign = async () => {
  if (!makeupDate.value) {
    ElMessage.warning('请选择补签日期');
    return;
  }
  try {
    await attendanceApi.makeupSign({ attendanceDate: makeupDate.value, remark: makeupReason.value });
    makeupDialogVisible.value = false;
    await refreshAll();
    attendanceCount.value = currentMonthSignCount.value;
    saveAttendanceState();
    ElMessage.success('补签成功');
  } catch (error) {
    ElMessage.error((error as Error).message);
  }
};

const openLeaveDialog = () => {
  leaveReason.value = '';
  leaveDateRange.value = null;
  leaveType.value = 'personal';
  leaveConflictDates.value = leaveTakenDates.value;
  leaveDialogVisible.value = true;
};


const submitLeave = async () => {
  if (!leaveDateRange.value?.[0] || !leaveDateRange.value?.[1]) {
    ElMessage.warning('请选择请假时间');
    return;
  }
  if (!leaveReason.value.trim()) {
    ElMessage.warning('请填写请假原因');
    return;
  }

  try {
    const overlapDates = getLeaveOverlapDates(leaveDateRange.value[0], leaveDateRange.value[1]);
    if (overlapDates.length) {
      leaveConflictDates.value = overlapDates;
      const overlapText = overlapDates.map((date) => `${date.split('-')[1]}号`).join('、');
      ElMessage.warning(`${overlapText}已请假，请重新选择正确天数`);
      return;
    }
    leaveConflictDates.value = [];
    submittingLeave.value = true;
    await attendanceApi.submitLeave({
      leaveDateStart: leaveDateRange.value[0],
      leaveDateEnd: leaveDateRange.value[1],
      leaveType: leaveType.value,
      reason: leaveReason.value.trim(),
    });
    leaveDialogVisible.value = false;
    await refreshAll();
    ElMessage.success('请假已提交');
  } catch (error) {
    ElMessage.error((error as Error).message);
  } finally {
    submittingLeave.value = false;
  }
};

const logout = async () => {
  await authStore.logout();
  await router.replace('/login');
};

onMounted(() => {
  selectedDate.value = formatDateKey(new Date());
  currentMonth.value = new Date(new Date().getFullYear(), new Date().getMonth(), 1);
  void loadProfile();
  void loadAttendanceState();
  void loadHistory();
});
</script>

<template>
  <div class="page mobile-shell profile-page">
    <header class="profile-header surface-panel">
      <div class="profile-header-title">
        <h2 class="section-title">用户中心</h2>
      </div>
    </header>

    <section class="profile-hero surface-panel" v-loading="loading">
      <div class="hero-main">
        <el-avatar :size="72" :src="profile.avatarUrl" class="hero-avatar" />
        <div class="hero-info">
          <div class="hero-name-row">
            <h3>{{ displayName }}</h3>
            <span class="role-badge">{{ roleLabel }}</span>
          </div>
          <p>{{ displayPhone }}</p>
          <div class="hero-meta">
            <span>员工编号 {{ profile.id || '--' }}</span>
            <span>头像与资料仅展示，不在当前页修改</span>
          </div>
        </div>
      </div>
    </section>

    <section class="attendance-panel surface-panel">
      <div class="attendance-head">
        <div>
          <h3>签到管理</h3>
          <p class="attendance-subtitle">本月签到天数：{{ currentMonthSignCount }}</p>
        </div>
        <span class="sign-status" :class="{ done: signInDone }">{{ signText }}</span>
      </div>

      <div class="attendance-grid stats-grid">
        <div class="attendance-metric">
          <span>今日状态</span>
          <strong>{{ signInDone ? '已完成' : '待签到' }}</strong>
        </div>
        <div class="attendance-metric">
          <span>签到时间</span>
          <strong>{{ signInTime || '--' }}</strong>
        </div>
      </div>

      <div class="action-row attendance-actions bottom-actions">
        <el-button type="primary" class="action-btn sign-btn" @click="signIn">签到</el-button>
        <el-button class="action-btn makeup-btn" @click="openMakeupDialog">补签</el-button>
        <el-button class="action-btn leave-btn" @click="openLeaveDialog">请假</el-button>
      </div>

      <div class="history-toggle-row">
        <el-button text class="history-toggle-btn" @click="toggleHistoryPanel">
          {{ showHistoryPanel ? '收起考勤历史记录' : '查看考勤历史记录' }}
        </el-button>
      </div>

      <el-collapse-transition>
        <div v-show="showHistoryPanel">
          <el-card class="mt block-card surface-panel history-card">
            <template #header>
              <div class="profile-card-head calendar-head">
                <span>考勤记录日历</span>
                <div class="month-switch">
                  <el-button link @click="prevMonth">‹</el-button>
                  <strong>{{ monthLabel }}</strong>
                  <el-button link @click="nextMonth">›</el-button>
                </div>
              </div>
            </template>

            <div class="calendar-wrap" v-loading="historyLoading">
              <div class="week-row">
                <span v-for="week in ['一', '二', '三', '四', '五', '六', '日']" :key="week">{{ week }}</span>
              </div>
              <div class="calendar-grid">
                <button
                  v-for="cell in monthDays"
                  :key="cell.key"
                  class="day-cell"
                  :class="{
                    outside: cell.outside,
                    active: selectedDate === cell.dateKey,
                    today: isToday(cell.dateKey),
                    sign: dayStatus(cell.dateKey) === 'sign',
                    makeup: dayStatus(cell.dateKey) === 'makeup',
                    leave: dayStatus(cell.dateKey) === 'leave'
                  }"
                  type="button"
                  @click="cell.dateKey && selectDate(cell.dateKey)"
                >
                  <span class="day-num">{{ cell.day }}</span>
                  <i v-if="dayStatus(cell.dateKey) !== 'none'" class="day-dot"></i>
                </button>
              </div>
            </div>

            <div class="selected-detail">
              <div class="selected-title">{{ selectedDate || '--' }}</div>
              <div v-if="!selectedDateItems.length" class="empty-state">请选择日期查看考勤详情</div>
              <div v-else class="leave-list">
                <div v-for="(item, idx) in selectedDateItems" :key="idx" class="leave-item">
                  <strong>{{ item.title }}</strong>
                  <p>{{ item.time }} ｜ {{ item.status }}</p>
                  <p v-if="item.remark">{{ item.remark }}</p>
                </div>
              </div>
            </div>
          </el-card>
        </div>
      </el-collapse-transition>
    </section>

    <section class="menu-card surface-panel">
      <div class="menu-item" role="button" tabindex="0" @click="goHistory">
        <div>
          <strong>我的历史</strong>
          <p>查看配送汇总记录与明细</p>
        </div>
        <span>›</span>
      </div>

      <div class="menu-item" role="button" tabindex="0" @click="goSettings">
        <div>
          <strong>待开发</strong>
          <p>敬请期待</p>
        </div>
        <span>›</span>
      </div>
    </section>

    <div class="mt logout-row">
      <el-button class="logout-btn" type="danger" @click="logout">退出登录</el-button>
    </div>

    <el-dialog v-model="makeupDialogVisible" title="补签申请" width="92%" class="leave-dialog">
      <el-form label-position="top">
        <el-form-item label="补签日期">
          <el-date-picker
            v-model="makeupDate"
            type="date"
            placeholder="请选择补签日期"
            value-format="YYYY-MM-DD"
            class="full-width"
          />
        </el-form-item>
        <el-form-item label="补签原因">
          <el-input v-model="makeupReason" type="textarea" :rows="4" placeholder="请输入补签原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-actions">
          <el-button @click="makeupDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="makeUpSign">确认提交</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog v-model="leaveDialogVisible" title="请假申请" width="92%" class="leave-dialog">
      <el-form label-position="top">
        <el-form-item label="请假时间">
          <el-date-picker
            v-model="leaveDateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
            class="full-width"
          />
        </el-form-item>
        <div v-if="leaveConflictDisplayDates.length" class="leave-conflict-box">
          <p class="leave-conflict-title">已请假日期：</p>
          <div class="leave-conflict-tags">
            <span v-for="date in leaveConflictDisplayDates" :key="date" class="leave-conflict-tag">{{ date }}</span>
          </div>
        </div>
        <el-form-item label="请假类型">
          <el-select v-model="leaveType" class="full-width" placeholder="请选择请假类型">
            <el-option label="事假" value="personal" />
            <el-option label="病假" value="sick" />
            <el-option label="其他" value="other" />
          </el-select>
        </el-form-item>
        <el-form-item label="请假原因">
          <el-input v-model="leaveReason" type="textarea" :rows="4" placeholder="请输入请假原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-actions">
          <el-button @click="leaveDialogVisible = false">取消</el-button>
          <el-button type="primary" :loading="submittingLeave" @click="submitLeave">确认提交</el-button>
        </div>
      </template>
    </el-dialog>

    <div class="bottom-spacer"></div>

    <BottomNav active="profile" />
  </div>
</template>

<style scoped>
.profile-page {
  padding-bottom: 122px;
}
.profile-header {
  position: sticky;
  top: 0;
  z-index: 10;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  padding: 14px;
  margin-bottom: 12px;
  backdrop-filter: blur(22px);
  -webkit-backdrop-filter: blur(22px);
  background: rgba(255, 255, 255, 0.9);
}
.profile-header-title {
  flex: 1;
  text-align: center;
}
.header-actions {
  display: flex;
  align-items: center;
  gap: 8px;
}
.profile-hero {
  padding: 18px;
  display: flex;
  justify-content: center;
  align-items: center;
  border-radius: 24px;
}
.hero-main {
  width: 100%;
  max-width: 420px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 14px;
  margin: 0 auto;
}
.hero-avatar {
  flex: none;
}
.hero-info {
  min-width: 0;
  flex: 1;
}
.hero-name-row {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}
.hero-name-row h3 {
  margin: 0;
  font-size: 22px;
  font-weight: 800;
}
.hero-info p {
  margin: 6px 0 0;
  color: var(--text-soft);
}
.hero-meta {
  margin-top: 10px;
  display: grid;
  gap: 4px;
  font-size: 12px;
  color: #7a8194;
}
.role-badge,
.sign-status {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  border-radius: 999px;
  padding: 4px 10px;
  font-size: 12px;
  font-weight: 700;
}
.role-badge {
  background: #eef4ff;
  color: var(--primary);
}
.attendance-panel,
.menu-card {
  margin-top: 12px;
  background: #fff;
  border-radius: 24px;
  padding: 16px;
  border: 1px solid rgba(148, 163, 184, 0.12);
}
.attendance-head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 10px;
}
.card-label {
  margin: 0 0 4px;
  font-size: 12px;
  color: var(--text-soft);
}
.attendance-head h3 {
  margin: 0;
  font-size: 18px;
}
.sign-status {
  background: #f1f5f9;
  color: #64748b;
}
.sign-status.done {
  background: #dcfce7;
  color: #047857;
}
.attendance-subtitle {
  margin: 6px 0 0;
  font-size: 12px;
  color: var(--text-soft);
}
.attendance-grid {
  margin-top: 14px;
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
}
.stats-grid {
  margin-top: 10px;
}
.attendance-metric {
  border-radius: 16px;
  background: #f8fafc;
  padding: 12px;
  display: grid;
  gap: 6px;
}
.attendance-metric span {
  font-size: 12px;
  color: var(--text-soft);
}
.attendance-metric strong {
  font-size: 20px;
  color: var(--text);
}
.attendance-meta {
  margin-top: 10px;
  font-size: 12px;
  color: var(--text-soft);
}
.action-row {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 10px;
  margin-top: 14px;
}
.action-btn {
  width: 100%;
  height: 44px;
  border-radius: 14px;
  font-weight: 700;
}
.sign-btn {
  background: linear-gradient(135deg, #2563eb, #3b82f6);
  color: #fff;
  border: 0;
}
.makeup-btn {
  background: linear-gradient(135deg, #f59e0b, #fbbf24);
  color: #fff;
  border: 0;
}
.leave-btn {
  background: linear-gradient(135deg, #ef4444, #f87171);
  color: #fff;
  border: 0;
}
.history-toggle-row {
  margin-top: 14px;
  display: flex;
  justify-content: center;
}
.history-toggle-btn {
  color: var(--primary);
  font-weight: 700;
}
.bottom-actions {
  margin-top: 16px;
}
.menu-card {
  display: grid;
  gap: 10px;
}
.menu-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  padding: 14px;
  border-radius: 18px;
  background: #f8fafc;
  cursor: pointer;
}
.menu-item strong {
  display: block;
  font-size: 15px;
}
.menu-item p {
  margin: 4px 0 0;
  font-size: 12px;
  color: var(--text-soft);
}
.menu-item span {
  font-size: 22px;
  color: #94a3b8;
}
.profile-card-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
}
.calendar-head {
  align-items: center;
}
.month-switch {
  display: flex;
  align-items: center;
  gap: 8px;
}
.calendar-wrap {
  display: grid;
  gap: 10px;
}
.week-row {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  font-size: 12px;
  color: var(--text-soft);
  text-align: center;
}
.calendar-grid {
  display: grid;
  grid-template-columns: repeat(7, 1fr);
  gap: 8px;
}
.day-cell {
  aspect-ratio: 1;
  border-radius: 14px;
  border: 1px solid #edf2f7;
  background: #f8fafc;
  display: grid;
  place-items: center;
  position: relative;
  color: var(--text);
}
.day-cell.outside {
  background: transparent;
  border-style: dashed;
  opacity: 0.35;
}
.day-cell.active {
  outline: 2px solid var(--primary);
  background: #eef4ff;
}
.day-cell.today {
  border-color: #2563eb;
  box-shadow: inset 0 0 0 1px rgba(37, 99, 235, 0.12);
}
.day-cell.sign {
  background: linear-gradient(180deg, #e0f2fe, #dbeafe);
}
.day-cell.makeup {
  background: linear-gradient(180deg, #fff7ed, #ffedd5);
}
.day-cell.leave {
  background: linear-gradient(180deg, #fee2e2, #fecaca);
  color: #b91c1c;
}
.day-num {
  font-size: 14px;
  font-weight: 700;
}
.today-tag {
  font-size: 10px;
  font-weight: 800;
  color: #2563eb;
  background: rgba(37, 99, 235, 0.1);
  border-radius: 999px;
  padding: 2px 6px;
  position: absolute;
  bottom: 8px;
}
.day-dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: var(--primary);
  position: absolute;
  bottom: 8px;
}
.day-cell.leave .day-dot {
  background: #dc2626;
}
.selected-detail {
  margin-top: 14px;
  padding-top: 14px;
  border-top: 1px dashed #e5e7eb;
}
.selected-title {
  font-weight: 800;
  margin-bottom: 10px;
}
.history-card {
  margin-top: 12px;
  background: #fff;
  border-radius: 24px;
  padding: 16px;
  border: 1px solid rgba(148, 163, 184, 0.12);
}
.leave-list {
  display: grid;
  gap: 10px;
}
.leave-conflict-box {
  margin: 6px 0 14px;
  padding: 12px;
  border-radius: 14px;
  background: #fff1f2;
  border: 1px solid #fecdd3;
}
.leave-conflict-title {
  margin: 0 0 8px;
  color: #be123c;
  font-size: 12px;
  font-weight: 700;
}
.leave-conflict-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}
.leave-conflict-tag {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  padding: 4px 10px;
  border-radius: 999px;
  background: #fecdd3;
  color: #9f1239;
  font-size: 12px;
  font-weight: 700;
}
.leave-item {
  border-radius: 14px;
  padding: 12px;
  background: #f8fafc;
}
.leave-item strong {
  display: block;
  margin-bottom: 6px;
}
.leave-item p {
  margin: 0;
  color: var(--text-soft);
  font-size: 13px;
}
.logout-row {
  display: block;
  margin-top: 18px;
  margin-bottom: 18px;
}
.logout-btn {
  width: 100%;
}
.full-width {
  width: 100%;
}
.dialog-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}
.bottom-spacer {
  height: 30px;
}
@media (max-width: 768px) {
  .attendance-grid,
  .attendance-actions {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
  .selected-title {
    font-size: 14px;
  }
  .day-cell {
    border-radius: 12px;
  }
  .profile-hero {
    justify-content: center;
    text-align: center;
  }
  .hero-main {
    flex-direction: column;
    justify-content: center;
    align-items: center;
    text-align: center;
  }
  .hero-name-row {
    justify-content: center;
  }
  .hero-meta {
    justify-items: center;
  }
  .profile-header {
    padding: 12px 14px;
  }
}
</style>
