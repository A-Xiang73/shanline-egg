import axios from 'axios';

const api = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080',
  timeout: 15000,
});

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = token.startsWith('Bearer ') ? token : `Bearer ${token}`;
  }
  return config;
});

api.interceptors.response.use(
  (resp) => resp.data,
  (err) => {
    const status = err?.response?.status;
    const msg = err?.response?.data?.msg ?? err?.response?.data?.message ?? '请求失败';
    if (status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      localStorage.removeItem('token_expires_at');
      window.location.replace('/login');
      return Promise.reject(new Error('登录已过期，请重新登录'));
    }
    return Promise.reject(new Error(msg));
  },
);

export default api;
