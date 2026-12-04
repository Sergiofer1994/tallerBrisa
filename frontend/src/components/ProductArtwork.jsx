import cuencoBrumaPhoto from '../assets/cuenco-bruma.png';
import jarronOlaPhoto from '../assets/jarron-ola.png';
import platoCenizaPhoto from '../assets/plato-ceniza.png';
import platoSalPhoto from '../assets/plato-sal.png';
import tazaDunaPhoto from '../assets/taza-duna.png';
import vasosArcillaPhoto from '../assets/vasos-arcilla.png';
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
