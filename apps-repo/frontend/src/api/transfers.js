import { apiRequest, API_BASE_URL } from './apiRequest';

export function fetchGroupTransfers(groupId) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}/transfers`, 'GET', undefined, 'Error al obtener transferencias');
 }


export function completeTransfer(groupId, senderId, receiverId, amount) {
  return apiRequest(
    `${API_BASE_URL}/groups/${groupId}/transfers`,
    'POST',
    { senderId, receiverId, amount },
    'Error al completar transferencia'
  );
}


export function uncompleteTransfer(groupId, transferId) {
  return apiRequest(
    `${API_BASE_URL}/groups/${groupId}/transfers/${transferId}`,
    'DELETE',
    undefined,
    'Error al desmarcar transferencia'
  );
}