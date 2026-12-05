import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import Header from '../components/Header';
import { useCart } from '../context/CartContext';
import { apiRequest } from '../services/apiClient';
import { formatEuros } from '../utils/format';

const APPROVED_TEST_CARD = '4242424242424242';
const DECLINED_TEST_CARD = '4000000000000002';

export default function PaymentPage() {
  const { items, subtotalCents, dispatch } = useCart();
  const navigate = useNavigate();
  const [paymentMethod, setPaymentMethod] = useState('card');
  const [processing, setProcessing] = useState(false);
  const [paymentError, setPaymentError] = useState('');
  const [processingStatus, setProcessingStatus] = useState('');
  const shippingCents = subtotalCents >= 6000 ? 0 : 490;

  async function handlePayment(event) {
    event.preventDefault();
    setPaymentError('');

    const formData = new FormData(event.currentTarget);
    const cardNumber = String(formData.get('cardNumber') || '').replace(/\D/g, '');
    const email = String(formData.get('email') || '').trim();
    if (paymentMethod === 'card' && cardNumber.length !== 16) {
      setPaymentError('Introduce una tarjeta de prueba de 16 dígitos.');
      return;
    }

    setProcessing(true);
    setProcessingStatus('Procesando pago de prueba…');
    await new Promise((resolve) => setTimeout(resolve, 800));

    if (paymentMethod === 'card' && cardNumber !== APPROVED_TEST_CARD) {
      setPaymentError(cardNumber === DECLINED_TEST_CARD
        ? 'El pago de prueba ha sido rechazado. Puedes probar con la tarjeta aprobada.'
        : 'Tarjeta de prueba no reconocida. Usa uno de los números indicados.');
      setProcessing(false);
      setProcessingStatus('');
      return;
    }

    setProcessingStatus('Pago aprobado en modo prueba; enviando la factura…');
    try {
      const confirmation = await apiRequest('/orders/demo-confirmation', {
        method: 'POST',
        body: JSON.stringify({
          email,
          paymentMethod,
          items: items.map(({ product, quantity }) => ({
            slug: product.slug,
            quantity
          }))
        })
      });
      dispatch({ type: 'CLEAR' });
      navigate('/gracias', {
        state: { email, orderReference: confirmation.orderReference }
      });
    } catch (exception) {
      setPaymentError(`La simulación de pago se aprobó, pero no se pudo enviar la factura: ${exception.message}`);
    } finally {
      setProcessing(false);
      setProcessingStatus('');
    }
  }

  return (
    <>
      <Header />
      <main className="main checkout-page">
        <p className="eyebrow">Último paso</p>
        <h1>Revisar tu pedido</h1>
        <p className="checkout-notice">
          El pago es una simulación. Al aprobarlo, enviaremos por Resend una factura de demostración no fiscal al correo indicado. No introduzcas datos reales de tarjeta.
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
              <p>Los datos de tarjeta no se envían ni se guardan. El correo y el pedido sí se envían al servidor y a Resend para preparar el mensaje.</p>
              <form className="payment-form" autoComplete="off" onSubmit={handlePayment}>
                <label className="card-field payment-email">
                  Correo electrónico para recibir la factura
                  <input
                    name="email"
                    type="email"
                    autoComplete="email"
                    maxLength="254"
                    required
                  />
                </label>
                <fieldset className="payment-methods">
                  <legend>Método de pago</legend>
                  <div className="payment-method-options">
                    <label className={`payment-method${paymentMethod === 'card' ? ' selected' : ''}`}>
                      <input
                        type="radio"
                        name="paymentMethod"
                        value="card"
                        checked={paymentMethod === 'card'}
                        disabled={processing}
                        onChange={() => {
                          setPaymentMethod('card');
                          setPaymentError('');
                        }}
                      />
                      <span>
                        <strong>Tarjeta</strong>
                        <small>Crédito o débito</small>
                      </span>
                    </label>
                    <label className={`payment-method${paymentMethod === 'google-pay' ? ' selected' : ''}`}>
                      <input
                        type="radio"
                        name="paymentMethod"
                        value="google-pay"
                        checked={paymentMethod === 'google-pay'}
                        disabled={processing}
                        onChange={() => {
                          setPaymentMethod('google-pay');
                          setPaymentError('');
                        }}
                      />
                      <span>
                        <strong>Google Pay</strong>
                        <small>Simulación de portfolio</small>
                      </span>
                    </label>
                  </div>
                </fieldset>

                {paymentMethod === 'card' ? (
                  <>
                    <div className="card-fields">
                      <label className="card-field card-field-full">
                        Nombre del titular
                        <input name="cardholder" type="text" maxLength="70" required />
                      </label>
                      <label className="card-field card-field-full">
                        Número de tarjeta de prueba
                        <input
                          name="cardNumber"
                          type="text"
                          inputMode="numeric"
                          placeholder="4242 4242 4242 4242"
                          maxLength="19"
                          pattern="[0-9 ]{16,19}"
                          required
                        />
                      </label>
                      <label className="card-field">
                        Caducidad
                        <input
                          name="expiry"
                          type="text"
                          inputMode="numeric"
                          placeholder="MM/AA"
                          maxLength="5"
                          pattern="(0[1-9]|1[0-2])/[0-9]{2}"
                          required
                        />
                      </label>
                      <label className="card-field">
                        CVC de prueba
                        <input
                          name="cvc"
                          type="password"
                          inputMode="numeric"
                          maxLength="4"
                          pattern="[0-9]{3,4}"
                          required
                        />
                      </label>
                    </div>
                    <p className="payment-test-hint">
                      Tarjeta aprobada: 4242 4242 4242 4242 · Para probar un rechazo: 4000 0000 0000 0002.
                      Usa cualquier fecha futura y CVC de prueba.
                    </p>
                  </>
                ) : (
                  <p className="payment-test-hint">
                    Al continuar se simulará Google Pay. No se abrirá la cartera ni se realizará ningún cobro.
                  </p>
                )}

                {paymentError && <p className="payment-error" role="alert">{paymentError}</p>}
                {processing && <p className="payment-processing" role="status">{processingStatus}</p>}
                <div className="checkout-actions">
                  <button className="button checkout-submit" type="submit" disabled={processing}>
                    {processing
                      ? 'Procesando…'
                      : paymentMethod === 'google-pay'
                        ? `Simular Google Pay y enviar factura · ${formatEuros(subtotalCents + shippingCents)}`
                        : `Simular pago y enviar factura · ${formatEuros(subtotalCents + shippingCents)}`}
                  </button>
                  <Link to="/carrito">Volver al carrito</Link>
                </div>
              </form>
            </section>
          </div>
        )}
      </main>
    </>
  );
}
