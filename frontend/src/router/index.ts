import { createRouter, createWebHistory } from 'vue-router';
import { useAuthStore } from '../stores/auth';

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/login', name: 'login', component: () => import('../views/LoginView.vue') },
    { path: '/', redirect: '/dashboard' },
    { path: '/dashboard', name: 'dashboard', component: () => import('../views/DashboardView.vue') },
    { path: '/delivery/new', name: 'delivery-new', component: () => import('../views/DeliveryFormView.vue') },
    { path: '/delivery/:id', name: 'delivery-detail', component: () => import('../views/DeliveryDetailView.vue'), props: true },
    { path: '/history', name: 'history', component: () => import('../views/HistoryView.vue') },
    { path: '/profile', name: 'profile', component: () => import('../views/ProfileView.vue') },
  ],
});

router.beforeEach((to) => {
  const auth = useAuthStore();
  const expired = auth.isTokenExpired();

  if (expired) {
    auth.clearSession();
    if (to.name !== 'login') {
      return { name: 'login' };
    }
  }

  if (to.name !== 'login' && !auth.isLoggedIn) {
    return { name: 'login' };
  }
  if (to.name === 'login' && auth.isLoggedIn) {
    return { name: 'dashboard' };
  }
});

export default router;
