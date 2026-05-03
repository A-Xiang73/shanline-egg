<script setup lang="ts">
import { computed } from 'vue';
import { useRouter } from 'vue-router';

type NavKey = 'dashboard' | 'profile';

const props = defineProps<{
  active: NavKey;
}>();

const router = useRouter();

const isActive = (key: NavKey) => props.active === key;
const goDashboard = () => router.push('/dashboard');
const goProfile = () => router.push('/profile');
const goNewDelivery = () => router.push('/delivery/new');

const dashboardClass = computed(() => ({ active: isActive('dashboard') }));
const profileClass = computed(() => ({ active: isActive('profile') }));
</script>

<template>
  <nav class="bottom-nav">
    <button class="nav-item" :class="dashboardClass" type="button" @click="goDashboard">
      <span class="material-symbols-outlined">首页</span>
    </button>
    <button class="nav-center" type="button" @click="goNewDelivery">
      <span class="material-symbols-outlined">+</span>
    </button>
    <button class="nav-item" :class="profileClass" type="button" @click="goProfile">
      <span class="material-symbols-outlined">我的</span>
    </button>
  </nav>
</template>

<style scoped>
.bottom-nav {
  position: fixed;
  left: 50%;
  transform: translateX(-50%);
  bottom: calc(12px + env(safe-area-inset-bottom));
  width: min(100% - 20px, 560px);
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
  padding: 12px 14px 16px;
  background: rgba(255, 255, 255, 0.9);
  backdrop-filter: blur(22px);
  -webkit-backdrop-filter: blur(22px);
  border: 1px solid rgba(148, 163, 184, 0.14);
  border-radius: 28px;
  box-shadow: 0 16px 36px rgba(15, 23, 42, 0.14);
  z-index: 30;
}
.nav-item {
  border: 0;
  background: transparent;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 4px;
  color: #7a8194;
  font-weight: 700;
  font-size: 11px;
  min-width: 72px;
  min-height: 44px;
  justify-content: center;
  flex: 1;
}
.nav-item.active {
  color: #0058bc;
}
.nav-item .material-symbols-outlined {
  font-size: 26px;
}
.nav-center {
  border: 0;
  width: 60px;
  height: 60px;
  margin-top: -24px;
  border-radius: 999px;
  background: linear-gradient(135deg, #006e28, #72fe88);
  color: #fff;
  display: grid;
  place-items: center;
  box-shadow: 0 16px 30px rgba(0, 110, 40, 0.28);
}
.nav-center .material-symbols-outlined {
  font-size: 34px;
}
</style>
