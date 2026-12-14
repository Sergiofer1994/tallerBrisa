import { useEffect, useRef, useState } from 'react';

const confirmationDurationMs = 2000;

export default function AddToCartButton({ onAdd }) {
  const [added, setAdded] = useState(false);
  const resetTimeoutRef = useRef(null);

  useEffect(() => () => clearTimeout(resetTimeoutRef.current), []);

  function handleClick() {
    onAdd();
    setAdded(true);
    clearTimeout(resetTimeoutRef.current);
    resetTimeoutRef.current = setTimeout(() => setAdded(false), confirmationDurationMs);
  }

  return (
    <button type="button" className={added ? 'is-added' : undefined} onClick={handleClick} aria-live="polite">
      {added ? 'Producto añadido con éxito ✓' : 'Añadir al carrito'}
    </button>
  );
}