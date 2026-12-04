import { Link } from 'react-router-dom';
import Header from '../components/Header';
import ProductIllustration from '../components/ProductIllustration';
import { useCart } from '../context/CartContext';
import { formatEuros } from '../utils/format';

export default function CartPage() {
  const { items, subtotalCents, dispatch } = useCart();

  return (
    <>
      <Header />
      <main className="main">
        <p className="eyebrow">Tu selección</p>
        <h1>Carrito</h1>
        {items.length === 0 ? (
          <div className="empty-state">
            <p>Aún no hay piezas en tu carrito.</p>
            <Link className="button" to="/">Explorar la tienda</Link>
          </div>
        ) : (
          <div className="cart-layout">
            <section className="cart-items" aria-label="Productos en el carrito">
              {items.map(({ product, quantity }) => (
                <article className="cart-item" key={product.slug}>
                  <div className="cart-art">
                    <ProductIllustration type={product.type} color={product.color} name={product.name} />
                  </div>
                  <div className="cart-item-info">
                    <h2>{product.name}</h2>
                    <strong>{formatEuros(product.priceCents * quantity)}</strong>
                    <div className="quantity-controls" aria-label={`Cantidad de ${product.name}`}>
                      <button type="button" aria-label="Restar una unidad" onClick={() => dispatch({ type: 'DECREMENT', slug: product.slug })}>−</button>
                      <span aria-live="polite">{quantity}</span>
                      <button type="button" aria-label="Sumar una unidad" onClick={() => dispatch({ type: 'INCREMENT', slug: product.slug })}>+</button>
                    </div>
                    <button className="text-button" type="button" onClick={() => dispatch({ type: 'REMOVE', slug: product.slug })}>Eliminar</button>
                  </div>
                </article>
              ))}
            </section>
            <aside className="cart-summary">
              <p><span>Subtotal</span><strong>{formatEuros(subtotalCents)}</strong></p>
              <p><span>Envío</span><strong>{subtotalCents >= 6000 ? 'Gratis' : '4,90 €'}</strong></p>
              <Link className="button" to="/pago">Continuar al pago</Link>
            </aside>
          </div>
        )}
      </main>
    </>
  );
}
