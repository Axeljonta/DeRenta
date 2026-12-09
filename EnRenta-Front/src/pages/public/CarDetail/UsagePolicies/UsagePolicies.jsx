import "./UsagePolicies.css";

const POLICIES = [
  {
    id: "documentation",
    title: "Requisitos y documentación",
    description:
      "El conductor principal debe presentar DNI o pasaporte vigente, licencia de conducir válida y tarjeta de crédito a su nombre al momento del retiro."
  },
  {
    id: "care-and-use",
    title: "Cuidado y uso del vehículo",
    description:
      "El vehículo debe utilizarse únicamente en vías habilitadas y respetando su capacidad y categoría. No está permitido remolcar, competir ni realizar traslados fuera de las zonas autorizadas."
  },
  {
    id: "fuel-and-return",
    title: "Combustible, limpieza y devolución",
    description:
      "La unidad debe devolverse en la fecha y sucursal acordadas, en condiciones normales de higiene y con el mismo nivel de combustible con el que fue entregada."
  },
  {
    id: "safety-and-incidents",
    title: "Seguridad, multas e imprevistos",
    description:
      "Ante cualquier choque, falla o robo, se debe dar aviso inmediato a asistencia y completar el parte correspondiente. Las multas y peajes generados durante el período corren por cuenta del arrendatario."
  }
];

export const UsagePolicies = ({
  title = "Políticas de uso",
  policies = POLICIES,
  className = ""
}) => {
  return (
    <section
      className={`usage-policies ${className}`.trim()}
      aria-labelledby="usage-policies-title"
    >
      <h2 id="usage-policies-title" className="usage-policies-title">
        {title}
      </h2>

      <div className="usage-policies-grid">
        {policies.map((policy) => (
          <article key={policy.id} className="usage-policy-item">
            <h3>{policy.title}</h3>
            <p>{policy.description}</p>
          </article>
        ))}
      </div>
    </section>
  );
};