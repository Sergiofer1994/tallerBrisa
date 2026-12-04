import { Link, NavLink } from 'react-router-dom';
import { useCart } from '../context/CartContext';

export default function Header() {
  const { itemCount } = useCart();

  return (
    <>
      <div className="demo-banner">Tienda de demostración: no se realiza ningún cobro ni se guardan datos personales.</div>
      <header className="header">
        <Link className="brand" to="/" aria-label="Taller Brisa, inicio">Taller Brisa</Link>
        <nav aria-label="Navegación principal">
          <NavLink to="/" end>Tienda</NavLink>
          <NavLink to="/carrito">Carrito ({itemCount})</NavLink>
        </nav>
      </header>
    </>
  );
}
