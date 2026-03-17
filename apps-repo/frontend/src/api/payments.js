import { apiRequest, API_BASE_URL } from './apiRequest';

export function fetchExpensePayments(expenseId) {
  return apiRequest(`${API_BASE_URL}/expenses/${expenseId}/payments`, 'GET', undefined, 'No se pudo obtener los pagos');
}

export function createPayment(expenseId, amount, creditorId = 1) {
  return apiRequest(`${API_BASE_URL}/expenses/${expenseId}/payments`, 'POST', { amount, creditorId }, 'No se pudo crear el pago');
}

export function deletePayment(expenseId, paymentId) {
  return apiRequest(`${API_BASE_URL}/expenses/${expenseId}/payments/${paymentId}`, 'DELETE', undefined, 'No se pudo borrar el pago');
}

export function updatePayment(expenseId, paymentId, amount, creditorId) {
  return apiRequest(`${API_BASE_URL}/expenses/${expenseId}/payments/${paymentId}`, 'PUT', { amount, creditorId }, 'No se pudo actualizar el pago');
}
