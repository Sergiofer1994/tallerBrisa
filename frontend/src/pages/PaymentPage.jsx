import { Link, useNavigate } from 'react-router-dom';
import Header from '../components/Header';
import { useCart } from '../context/CartContext';
import { formatEuros } from '../utils/format';

export default function PaymentPage() {
  const { items, subtotalCents, dispatch } = useCart();
  const navigate = useNavigate();
  const shippingCents = subtotalCents >= 6000 ? 0 : 490;

  function confirmDemoOrder() {
    dispatch({ type: 'CLEAR' });
    navigate('/gracias');
  }

  return (
    <>
      <Header />
      <main className="main checkout-page">
        <p className="eyebrow">Último paso</p>
        <h1>Revisar tu pedido</h1>
        <p className="checkout-notice">
          Compra de demostración para el portfolio: no se realizará ningún cobro ni se pedirán datos bancarios.
        </p>
        {items.length === 0 ? (
          <section className="checkout-card checkout-empty">
            <p>Tu carrito está vacío. Añade alguna pieza antes de continuar.</p>
            <Link className="button" to="/">Explorar la tienda</Link>
          </section>
        ) : (
          <div className="checkout-layout">
            <section className="checkout-card" aria-labelledby="order-summary-title">
              <h2 id="order-summary-title">Resumen del pedido</h2>
              <ul className="checkout-items">
                {items.map(({ product, quantity }) => (
                  <li className="checkout-item" key={product.slug}>
                    <span>{product.name} × {quantity}</span>
                    <strong>{formatEuros(product.priceCents * quantity)}</strong>
                  </li>
                ))}
              </ul>
              <div className="checkout-totals">
                <p><span>Subtotal</span><strong>{formatEuros(subtotalCents)}</strong></p>
                <p><span>Envío</span><strong>{shippingCents === 0 ? 'Gratis' : formatEuros(shippingCents)}</strong></p>
                <p className="checkout-grand-total">
                  <span>Total</span>
                  <strong>{formatEuros(subtotalCents + shippingCents)}</strong>
                </p>
              </div>
            </section>
            <section className="checkout-card checkout-confirmation" aria-labelledby="demo-payment-title">
              <h2 id="demo-payment-title">Pago de prueba</h2>
              <p>Confirma el pedido para completar el recorrido de compra de la tienda.</p>
              <div className="checkout-actions">
                <button className="button" type="button" onClick={confirmDemoOrder}>
                  Confirmar pedido de prueba
                </button>
                <Link to="/carrito">Volver al carrito</Link>
              </div>
            </section>
          </div>
        )}
      </main>
    </>
  );
}
