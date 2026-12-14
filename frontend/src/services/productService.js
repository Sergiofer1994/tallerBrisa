import { apiRequest } from './apiClient';
import productsSnapshot from '../data/productsSnapshot.json';

const cacheKey = 'taller-brisa-products';

function readCachedProducts() {
  try {
    const cachedProducts = JSON.parse(localStorage.getItem(cacheKey));
    return Array.isArray(cachedProducts) && cachedProducts.length > 0 ? cachedProducts : null;
  } catch {
    return null;
  }
}

function saveCachedProducts(products) {
  try {
    localStorage.setItem(cacheKey, JSON.stringify(products));
  } catch {
    return;
  }
}

export function getInitialProducts() {
  return readCachedProducts() ?? productsSnapshot;
}

export async function fetchProducts() {
  const products = await apiRequest('/products');
  if (products.length > 0) saveCachedProducts(products);
  return products;
}