import { useEffect, useState } from 'react';
import Header from '../components/Header';
import ProductArtwork from '../components/ProductArtwork';
import { useCart } from '../context/CartContext';
import { apiRequest } from '../services/apiClient';
import { formatEuros } from '../utils/format';

export default function ShopPage() {
  const [products, setProducts] = useState([]);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(true);
  const { dispatch } = useCart();

  useEffect(() => {
    apiRequest('/products')
      .then(setProducts)
      .catch((exception) => setError(exception.message))
      .finally(() => setLoading(false));
  }, []);

  return (
    <>
      <Header />
      <main className="main shop-page">
        <section className="intro">
          <p className="eyebrow">Objetos de barro / Serie 2026</p>
          <h1>Piezas para vivir despacio.</h1>
        </section>
        {loading && <p role="status">Cargando piezas…</p>}
        {error && <p className="error" role="alert">{error}</p>}
        <section className="product-grid" aria-label="Catálogo de cerámica">
          {products.map((product) => (
            <article className={`product-card${product.slug === 'fuente-ceniza' ? ' product-card--ceniza' : ''}`} key={product.id}>
              <div className="product-art">
                <ProductArtwork product={product} />
              </div>
              <div className="product-info">
                <div>
                  <h2>{product.name}</h2>
                  <p>{product.description}</p>
                </div>
                <strong>{formatEuros(product.priceCents)}</strong>
                <button type="button" onClick={() => dispatch({ type: 'ADD', product })}>
                  Añadir al carrito
                </button>
              </div>
            </article>
          ))}
        </section>
      </main>
    </>
  );
}
