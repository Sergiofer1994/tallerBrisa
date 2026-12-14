import cuencoBrumaPhoto from '../assets/cuenco-bruma.webp';
import jarronOlaPhoto from '../assets/jarron-ola.webp';
import platoCenizaPhoto from '../assets/plato-ceniza.webp';
import platoSalPhoto from '../assets/plato-sal.webp';
import tazaDunaPhoto from '../assets/taza-duna.webp';
import vasosArcillaPhoto from '../assets/vasos-arcilla.webp';
import ProductIllustration from './ProductIllustration';

const productPhotos = {
  'cuenco-bruma': cuencoBrumaPhoto,
  'fuente-ceniza': platoCenizaPhoto,
  'jarron-ola': jarronOlaPhoto,
  'plato-sal': platoSalPhoto,
  'taza-duna': tazaDunaPhoto,
  'vasos-arcilla-set-de-4': vasosArcillaPhoto,
};

export default function ProductArtwork({ product }) {
  const photo = productPhotos[product.slug];

  if (photo) {
    return <img className="product-illustration product-photo" src={photo} alt={product.name} />;
  }

  return <ProductIllustration type={product.type} color={product.color} name={product.name} />;
}
