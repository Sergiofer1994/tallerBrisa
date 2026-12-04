import { Link } from 'react-router-dom';
import Header from '../components/Header';

export default function ThanksPage() {
  return (
    <>
      <Header />
      <main className="main narrow">
        <p className="eyebrow">Pedido de prueba confirmado</p>
        <h1>¡Gracias por tu pedido!</h1>
        <p>La compra se ha simulado correctamente. No se ha realizado ningún cobro.</p>
        <Link className="button" to="/">Volver a la tienda</Link>
      </main>
    </>
  );
}
