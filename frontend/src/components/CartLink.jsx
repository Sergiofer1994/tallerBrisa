import { NavLink } from 'react-router-dom';
import { useCart } from '../context/CartContext';

function cartLabel(itemCount) {
  return itemCount === 1 ? 'Carrito, 1 producto' : `Carrito, ${itemCount} productos`;
}

export default function CartLink() {
  const { itemCount } = useCart();

  return (
    <NavLink to="/carrito" className="cart-link" aria-label={cartLabel(itemCount)}>
      <svg className="cart-icon" viewBox="0 0 24 24" aria-hidden="true" focusable="false">
        <path d="M3 4h2l2.4 10.2a1 1 0 0 0 1 .8h8.8a1 1 0 0 0 1-.8L20 8H6.2" />
        <circle cx="9.5" cy="19.5" r="1.5" />
        <circle cx="17" cy="19.5" r="1.5" />
      </svg>
      {itemCount > 0 && <span className="cart-badge" aria-hidden="true">{itemCount}</span>}
    </NavLink>
  );
}