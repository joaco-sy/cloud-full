import { apiRequest, API_BASE_URL } from './apiRequest';

export function fetchGroupExpenses(groupId) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}/expenses`, 'GET', undefined, 'No se pudo obtener los gastos');
}

export function createExpense(groupId, name, debtorIds) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}/expenses`, 'POST', { name, debtorIds }, 'No se pudo crear el gasto');
}

export function deleteExpense(groupId, expenseId) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}/expenses/${expenseId}`, 'DELETE', undefined, 'No se pudo borrar el gasto');
}
