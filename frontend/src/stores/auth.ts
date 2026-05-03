import { defineStore } from 'pinia';
import { authApi } from '../api';

interface User {
  userId?: number;
  userName?: string;
  nickName?: string;
}

const TOKEN_KEY = 'token';
const TOKEN_EXPIRES_KEY = 'token_expires_at';
const THIRTY_DAYS_MS = 30 * 24 * 60 * 60 * 1000;

const normalizeToken = (token: string) => (token.startsWith('Bearer ') ? token : `Bearer ${token}`);

export const useAuthStore = defineStore('auth', {
  state: () => ({
    token: localStorage.getItem(TOKEN_KEY) || '',
    user: JSON.parse(localStorage.getItem('user') || 'null') as User | null,
  }),
  getters: {
    isLoggedIn: (state) => Boolean(state.token),
  },
  actions: {
    isTokenExpired() {
      const expiresAt = Number(localStorage.getItem(TOKEN_EXPIRES_KEY) || 0);
      return Boolean(expiresAt) && Date.now() >= expiresAt;
    },
    clearSession() {
      this.token = '';
      this.user = null;
      localStorage.removeItem(TOKEN_KEY);
      localStorage.removeItem('user');
      localStorage.removeItem(TOKEN_EXPIRES_KEY);
    },
    async login(username: string, password: string) {
      const resp: any = await authApi.login(username, password);
      const token = resp.token ?? resp.data?.token ?? resp.data?.data?.token;
      if (!token) {
        throw new Error('登录成功但未获取到token');
      }
      this.token = normalizeToken(token);
      this.user = { userName: username };
      localStorage.setItem(TOKEN_KEY, this.token);
      localStorage.setItem('user', JSON.stringify(this.user));
      localStorage.setItem(TOKEN_EXPIRES_KEY, String(Date.now() + THIRTY_DAYS_MS));
    },
    async logout() {
      await authApi.logout();
      this.clearSession();
    },
  },
});
