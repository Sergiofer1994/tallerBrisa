import { createContext, useContext, useEffect, useReducer } from 'react';

const CartContext = createContext(null);
const STORAGE_KEY = 'taller-brisa-cart';

function cartReducer(state, action) {
  switch (action.type) {
    case 'ADD': {
      const existing = state.items.find((item) => item.product.slug === action.product.slug);
      if (existing) {
        return {
          items: state.items.map((item) => item.product.slug === action.product.slug
            ? { ...item, quantity: item.quantity + 1 }
            : item)
        };
      }
      return { items: [...state.items, { product: action.product, quantity: 1 }] };
    }
    case 'INCREMENT':
      return { items: state.items.map((item) => item.product.slug === action.slug
        ? { ...item, quantity: item.quantity + 1 }
        : item) };
    case 'DECREMENT':
      return { items: state.items.map((item) => item.product.slug === action.slug
        ? { ...item, quantity: item.quantity - 1 }
        : item).filter((item) => item.quantity > 0) };
    case 'REMOVE':
      return { items: state.items.filter((item) => item.product.slug !== action.slug) };
    case 'CLEAR':
      return { items: [] };
    default:
      return state;
  }
}

function loadCart() {
  try {
    const saved = localStorage.getItem(STORAGE_KEY);
    return saved ? JSON.parse(saved) : { items: [] };
  } catch {
    return { items: [] };
  }
}

export function CartProvider({ children }) {
  const [state, dispatch] = useReducer(cartReducer, undefined, loadCart);

  useEffect(() => {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(state));
    } catch {
      // El carrito sigue funcionando durante la sesión si el almacenamiento falla.
    }
  }, [state]);

  const itemCount = state.items.reduce((total, item) => total + item.quantity, 0);
  const subtotalCents = state.items.reduce((total, item) => total + item.product.priceCents * item.quantity, 0);

  return (
    <CartContext.Provider value={{ ...state, itemCount, subtotalCents, dispatch }}>
      {children}
    </CartContext.Provider>
  );
}

export function useCart() {
  const context = useContext(CartContext);
  if (!context) throw new Error('useCart debe usarse dentro de CartProvider');
  return context;
}
