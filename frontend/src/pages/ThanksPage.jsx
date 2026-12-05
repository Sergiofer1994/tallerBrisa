import { Link, useLocation } from 'react-router-dom';
import Header from '../components/Header';

export default function ThanksPage() {
  const { state } = useLocation();

  return (
    <>
      <Header />
      <main className="main narrow">
        <p className="eyebrow">Pedido de prueba confirmado</p>
        <h1>¡Gracias por tu pedido!</h1>
        <p>El pago se ha simulado correctamente. No se ha realizado ningún cobro.</p>
        {state?.email && (
          <p>La factura de demostración no fiscal se ha enviado a <strong>{state.email}</strong>.</p>
        )}
        {state?.orderReference && <p>Referencia del pedido: <strong>{state.orderReference}</strong>.</p>}
        <Link className="button" to="/">Volver a la tienda</Link>
      </main>
    </>
  );
}
