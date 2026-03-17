import { apiRequest, API_BASE_URL } from './apiRequest';

export function fetchGroupUserBalances(groupId) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}/balances`, 'GET', undefined, 'No se pudo obtener el balance de los usuarios del grupo');
}

export function fetchGroups() {
  return apiRequest(`${API_BASE_URL}/groups`, 'GET', undefined, 'No se pudo obtener los grupos');
}

export function createGroup(name, userIds) {
  return apiRequest(`${API_BASE_URL}/groups`, 'POST', { name, userIds }, 'No se pudo crear el grupo');
}

export function deleteGroup(groupId) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}`, 'DELETE', undefined, 'No se pudo borrar el grupo');
}

export function fetchGroupUsers(groupId) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}/users`, 'GET', undefined, 'No se pudo obtener los usuarios del grupo');
}

export function addUserToGroup(groupId, userId) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}/users/${userId}`, 'PUT', undefined, 'No se pudo agregar el usuario al grupo');
}

export function removeUserFromGroup(groupId, userId) {
  return apiRequest(`${API_BASE_URL}/groups/${groupId}/users/${userId}`, 'DELETE', undefined, 'No se pudo eliminar el usuario del grupo');
}
