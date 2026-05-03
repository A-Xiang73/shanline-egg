export type PaymentMethod = 'wechat' | 'cash' | 'ticket';

export interface DeliveryRecordItem {
  productName: string;
  weight: number;
  unitPrice: number;
  totalPrice: number;
  remark?: string;
  unit?: string;
}

export interface DeliveryRecord {
  id: number;
  sequenceNo: string;
  deliveryPersonId: number;
  merchantId?: number;
  merchantName: string;
  regionCode?: string;
  paymentMethod: PaymentMethod;
  receivableAmount: number;
  actualReceivedAmount: number;
  actualWeight: number;
  note?: string;
  detailList: DeliveryRecordItem[];
  deliveryDate: string;
  createdAt: string;
  updatedAt: string;
}

export interface DeliveryRecordPage {
  records: DeliveryRecord[];
  total: number;
  current: number;
  size: number;
}

export interface DashboardSummary {
  totalReceived: number;
  billCount: number;
  billAmount: number;
  totalWeightOut: number;
  totalWeightIn: number;
  errorKg: number;
}

export interface Profile {
  id: number;
  name: string;
  phone: string;
  avatarUrl: string;
  role: string;
}
