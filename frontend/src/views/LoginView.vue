<script setup lang="ts">
import { reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { useAuthStore } from '../stores/auth';

const router = useRouter();
const authStore = useAuthStore();
const loading = ref(false);
const form = reactive({ username: '', password: '' });

const onLogin = async () => {
  try {
    loading.value = true;
    await authStore.login(form.username, form.password);
    ElMessage.success('登录成功');
    await router.replace('/dashboard');
  } catch (error) {
    ElMessage.error((error as Error).message);
  } finally {
    loading.value = false;
  }
};
</script>

<template>
  <div class="page login-page mobile-shell">
    <div class="login-hero hero-card">
      <p class="eyebrow">鸡蛋同城配送 · 员工端</p>
      <h2>登录后开始处理配送业务</h2>
      <p class="desc">使用 RuoYi 账号密码登录后进入移动工作台。</p>
      <div class="login-tags">
        <span>快速登录</span>
        <span>移动端优化</span>
      </div>
    </div>

    <el-card class="card block-card surface-panel">
      <el-form @submit.prevent="onLogin" label-position="top" class="login-form">
        <el-form-item label="用户名">
          <el-input v-model="form.username" placeholder="请输入用户名" clearable />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" show-password clearable />
        </el-form-item>
        <el-button :loading="loading" type="primary" class="full" size="large" @click="onLogin">登录</el-button>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.login-page {
  display: grid;
  gap: 14px;
  min-height: 100vh;
  align-content: center;
}
.login-hero h2 {
  margin: 6px 0 0;
  font-size: 28px;
  line-height: 1.25;
}
.eyebrow {
  margin: 0;
  opacity: 0.86;
  font-size: 13px;
}
.desc {
  margin: 10px 0 0;
  max-width: 28ch;
  line-height: 1.7;
  opacity: 0.92;
}
.login-tags {
  margin-top: 14px;
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}
.login-tags span {
  display: inline-flex;
  align-items: center;
  padding: 4px 10px;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.14);
  font-size: 12px;
}
.login-form {
  display: grid;
  gap: 8px;
}
.card {
  width: 100%;
}
.full {
  width: 100%;
}
</style>
