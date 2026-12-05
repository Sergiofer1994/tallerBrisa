const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';

export async function apiRequest(path, options = {}) {
  const response = await fetch(`${API_URL}${path}`, {
    headers: { 'Content-Type': 'application/json', ...options.headers },
    ...options
  });

  if (!response.ok) {
    let message = `No se pudo completar la solicitud (HTTP ${response.status})`;
    try {
      const body = await response.json();
      message = body.message || body.detail || body.error || message;
    } catch {
      // Conserva el estado HTTP si la respuesta no contiene JSON.
    }
    throw new Error(message);
  }

  return response.status === 204 ? null : response.json();
}
