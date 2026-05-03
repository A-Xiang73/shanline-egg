import client from './client';
import type { DeliveryRecord, Profile } from '../types';

export interface AttendanceTodayResult {
  signed: boolean;
  attendanceDate?: string;
  signInTime?: string;
}

export interface AttendanceSignInResult {
  attendanceDate: string;
  signInTime: string;
}

export interface LeaveSubmitResult {
  id: number;
  status: string;
}

export interface AttendanceMakeupRequest {
  attendanceDate: string;
  remark?: string;
}

export interface LeaveSubmitRequest {
  leaveDateStart: string;
  leaveDateEnd: string;
  leaveType?: string;
  reason: string;
}

export const authApi = {
  login: (username: string, password: string) => client.post('/login', { username, password }) as Promise<any>,
  logout: () => client.post('/logout') as Promise<any>,
};

export const deliveryRecordApi = {
  create: (data: Record<string, unknown>) => client.post('/delivery/records', data) as Promise<{ data: DeliveryRecord }>,
  update: (id: string | number, data: Record<string, unknown>) => client.put(`/delivery/records/${id}`, data) as Promise<{ data: unknown }>,
  detail: (id: string | number) => client.get(`/delivery/records/${id}`) as Promise<{ data: DeliveryRecord }>,
  list: (params: Record<string, unknown>) => client.get('/delivery/records/list', { params }) as Promise<{ data: DeliveryRecord[] }>,
  summaries: (params: Record<string, unknown>) => client.get('/delivery/records/summaries', { params }) as Promise<{ data: unknown }>,
  summaryDetail: (id: string | number) => client.get(`/delivery/records/summaries/${id}`) as Promise<{ data: unknown }>,
  settleCurrentUser: (params: { userId?: string | number; userName?: string; outWeight?: number; inWeight?: number }) => client.post('/delivery/records/settle', null, { params }) as Promise<{ data: { summaryId: number; summaryNo: string; settledCount: number } }>,
  remove: (id: string | number) => client.delete(`/delivery/records/${id}`) as Promise<{ data: unknown }>,
};

export const attendanceApi = {
  today: () => client.get('/attendance/today') as Promise<{ data: AttendanceTodayResult }>,
  signIn: () => client.post('/attendance/sign-in') as Promise<{ data: AttendanceSignInResult }>,
  makeupSign: (data: AttendanceMakeupRequest) => client.post('/attendance/makeup-sign', data) as Promise<{ data: AttendanceSignInResult }>,
  submitLeave: (data: LeaveSubmitRequest) => client.post('/attendance/leave', data) as Promise<{ data: LeaveSubmitResult }>,
  listLeaves: (params: { startDate?: string; endDate?: string }) => client.get('/attendance/leaves', { params }) as Promise<{ data: unknown }>,
  history: (params: { startDate?: string; endDate?: string }) => client.get('/attendance/history', { params }) as Promise<{ data: unknown }>,
};

export const profileApi = {
  get: () => client.get('/system/user/profile') as Promise<{ data: Profile }>,
  update: (data: Partial<Profile>) => client.put('/system/user/profile', data) as Promise<{ data: Profile }>,
};
