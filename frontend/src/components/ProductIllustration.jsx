export default function ProductIllustration({ type, color, name }) {
  const common = { fill: color, stroke: '#1d1b19', strokeWidth: 2 };

  return (
    <svg className="product-illustration" viewBox="0 0 260 220" role="img" aria-label={`Ilustración de ${name}`}>
      {type === 'mug' && <><path d="M62 62h118v118H62z" rx="18" {...common}/><path d="M180 82c38 0 38 72 0 72" fill="none" stroke="#1d1b19" strokeWidth="12"/><ellipse cx="121" cy="62" rx="59" ry="16" {...common}/></>}
      {type === 'bowl' && <><path d="M42 75c8 82 168 82 176 0H42z" {...common}/><ellipse cx="130" cy="75" rx="88" ry="18" {...common}/></>}
      {type === 'vase' && <><path d="M105 40h50l-8 42c28 18 34 78 18 106H95c-16-28-10-88 18-106l-8-42z" {...common}/><ellipse cx="130" cy="40" rx="25" ry="8" {...common}/></>}
      {type === 'plate' && <><ellipse cx="130" cy="110" rx="96" ry="76" {...common}/><ellipse cx="130" cy="110" rx="68" ry="50" fill="#f3f2ef" stroke="#1d1b19" strokeWidth="2"/></>}
      {type === 'glasses' && <>{[60, 115, 170].map((x, index) => <g key={x}><path d={`M${x} ${60 + index * 8}h32l-5 92h-22l-5-92z`} {...common}/><ellipse cx={x + 16} cy={60 + index * 8} rx="16" ry="5" {...common}/></g>)}</>}
      {type === 'platter' && <><ellipse cx="130" cy="118" rx="110" ry="64" {...common}/><ellipse cx="130" cy="118" rx="82" ry="42" fill="#f3f2ef" stroke="#1d1b19" strokeWidth="2"/></>}
    </svg>
  );
}
