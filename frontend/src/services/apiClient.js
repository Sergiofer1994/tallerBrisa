const configuredApiUrl = import.meta.env.VITE_API_URL?.trim().replace(/\/+$/, '');
const API_URL = configuredApiUrl || (import.meta.env.DEV ? 'http://localhost:8080/api' : '');

export async function apiRequest(path, options = {}) {
  if (!API_URL) {
    throw new Error('Configura VITE_API_URL con la URL pública del backend.');
  }

  const response = await fetch(`${API_URL}${path}`, {
    headers: { 'Content-Type': 'application/json', ...options.headers },
    ...options
  });

  if (!response.ok) {
    let message = 'No se pudo completar la solicitud';
    try {
      const body = await response.json();
      message = body.message || message;
    } catch {
      // Conserva el mensaje genérico si la respuesta no contiene JSON.
    }
    throw new Error(message);
  }

  return response.status === 204 ? null : response.json();
}
