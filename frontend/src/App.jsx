import { BrowserRouter, HashRouter, Route, Routes } from 'react-router-dom';
import { CartProvider } from './context/CartContext';
import ShopPage from './pages/ShopPage';
import CartPage from './pages/CartPage';
import PaymentPage from './pages/PaymentPage';
import ThanksPage from './pages/ThanksPage';

const Router = import.meta.env.BASE_URL === '/' ? BrowserRouter : HashRouter;

function App() {
  return (
    <Router>
      <CartProvider>
        <Routes>
          <Route path="/" element={<ShopPage />} />
          <Route path="/carrito" element={<CartPage />} />
          <Route path="/pago" element={<PaymentPage />} />
          <Route path="/gracias" element={<ThanksPage />} />
        </Routes>
      </CartProvider>
    </Router>
  )
}

export default App
