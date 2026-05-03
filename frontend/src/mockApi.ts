import type { DashboardSummary, DeliveryRecord, DeliveryRecordPage, Profile } from './types';

const now = () => new Date().toISOString();

const records: DeliveryRecord[] = [
  {
    id: 101,
    sequenceNo: 'DL202604280001',
    deliveryPersonId: 1,
    merchantId: 2001,
    merchantName: '晨光生鲜',
    paymentMethod: 'wechat',
    receivableAmount: 286.5,
    actualReceivedAmount: 286.5,
    actualWeight: 50.7,
    note: '早班批次，已核对重量',
    detailList: [
      { productName: '本地鸡蛋', weight: 32.5, unitPrice: 8.8, totalPrice: 286, remark: '整箱', unit: 'KG' },
      { productName: '土鸡蛋', weight: 18.2, unitPrice: 12.6, totalPrice: 229.32, remark: '散装', unit: 'KG' },
    ],
    deliveryDate: '2026-04-28',
    createdAt: now(),
    updatedAt: now(),
  },
  {
    id: 102,
    sequenceNo: 'DL202604280002',
    deliveryPersonId: 1,
    merchantId: 2002,
    merchantName: '惠民超市',
    paymentMethod: 'cash',
    receivableAmount: 198,
    actualReceivedAmount: 198,
    actualWeight: 20,
    note: '午间补货',
    detailList: [{ productName: '鲜鸡蛋', weight: 20, unitPrice: 9.9, totalPrice: 198, remark: '门店自提', unit: 'KG' }],
    deliveryDate: '2026-04-28',
    createdAt: now(),
    updatedAt: now(),
  },
];

const profile: Profile = {
  id: 1,
  name: '李明',
  phone: '13800001234',
  avatarUrl: 'https://api.dicebear.com/9.x/initials/svg?seed=LM',
  role: '配送员',
};

const summary: DashboardSummary = {
  totalReceived: 8976.2,
  billCount: 18,
  billAmount: 9055.8,
  totalWeightOut: 352.4,
  totalWeightIn: 346.8,
  errorKg: 5.6,
};

export const mockApi = {
  auth: {
    login: () => ({ data: { token: 'mock-token', user: profile } }),
    logout: () => ({ data: { ok: true } }),
  },
  dashboard: {
    summary: () => ({ data: summary }),
  },
  delivery: {
    list: (merchantName = ''): { data: DeliveryRecordPage } => ({
      data: {
        records: merchantName ? records.filter((item) => item.merchantName.includes(merchantName)) : records,
        total: records.length,
        current: 1,
        size: 20,
      },
    }),
    create: (payload: Record<string, unknown>) => ({ data: { id: Date.now(), sequenceNo: 'DL202604289999', ...payload } }),
    detail: (id: string) => ({ data: records.find((item) => String(item.id) === id) ?? records[0] }),
    update: (id: string, payload: Record<string, unknown>) => ({
      data: {
        ...(records.find((item) => String(item.id) === id) ?? records[0]),
        ...payload,
        updatedAt: now(),
      },
    }),
    remove: () => ({ data: { ok: true } }),
  },
  profile: {
    get: () => ({ data: profile }),
    update: (payload: Partial<Profile>) => ({ data: { ...profile, ...payload } }),
  },
};

export const isMockMode = () => import.meta.env.VITE_USE_MOCK === 'true' || !import.meta.env.VITE_API_BASE_URL;
