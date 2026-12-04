import { Link } from 'react-router-dom';
import Header from '../components/Header';

export default function PaymentPage() {
  return (
    <>
      <Header />
      <main className="main narrow">
        <p class="eyebrow">Último paso</p>
        <h1>Datos de envío y pago</h1>
        <p>El proceso completo estará disponible en las siguientes fases.</p>
        <Link className="button" to="/">Volver a la tienda</Link>
      </main>
    </>
  );
}
