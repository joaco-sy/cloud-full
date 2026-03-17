import { apiRequest, API_BASE_URL } from './apiRequest';

export function getDebtorsForExpense(expenseId) {
  return apiRequest(`${API_BASE_URL}/expenses/${expenseId}/debtors`, 'GET', undefined, 'No se pudo obtener los participantes del gasto');
}

export function addDebtorToExpense(expenseId, userId) {
  return apiRequest(`${API_BASE_URL}/expenses/${expenseId}/debtors/${userId}`, 'PUT', undefined, 'No se pudo agregar el participante al gasto');
}

export function removeDebtorFromExpense(expenseId, userId) {
  return apiRequest(`${API_BASE_URL}/expenses/${expenseId}/debtors/${userId}`, 'DELETE', undefined, 'No se pudo quitar el participante del gasto');
}
