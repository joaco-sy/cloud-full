export const API_BASE_URL = 'http://localhost:9990/api';
export const HTTP_NO_CONTENT = 204;

export async function apiRequest(url, method = 'GET', body, errorMessage) {
  const options = {
    method,
    headers: { 'Content-Type': 'application/json' },
  };
  if (body) options.body = JSON.stringify(body);
  const res = await fetch(url, options);
  if (!res.ok) {
    const text = await res.text();
    throw new Error(errorMessage || text || 'Error en la solicitud');
  }
  if (res.status === HTTP_NO_CONTENT) return {};
  const text = await res.text();
  if (!text) return {};
  try {
    return JSON.parse(text);
  } catch {
    return {};
  }
}
