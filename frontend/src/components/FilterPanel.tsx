import { useMapStore } from '../store/mapStore';

export default function FilterPanel() {
  const {
    mapData,
    filtroEspecie,
    filtroVariedad,
    filtroCiclo,
    setFiltroEspecie,
    setFiltroVariedad,
    setFiltroCiclo,
    clearFilters,
  } = useMapStore();

  if (!mapData) return null;

  return (
    <div className="w-64 bg-white border-r border-gray-200 p-4 overflow-y-auto">
      <div className="flex items-center justify-between mb-4">
        <h2 className="text-lg font-semibold text-gray-900">Filtros</h2>
        <button
          onClick={clearFilters}
          className="text-sm text-primary-600 hover:text-primary-800"
        >
          Limpiar
        </button>
      </div>

      <div className="space-y-4">
        <div>
          <label className="block text-sm font-medium text-gray-700 mb-1">
            Especie
          </label>
          <select
            value={filtroEspecie || ''}
            onChange={(e) => setFiltroEspecie(e.target.value || null)}
            className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary-500 focus:border-primary-500 text-sm"
          >
            <option value="">Todas las especies</option>
            {mapData.especies.map((especie) => (
              <option key={especie} value={especie}>
                {especie}
              </option>
            ))}
          </select>
        </div>

        <div>
          <label className="block text-sm font-medium text-gray-700 mb-1">
            Variedad
          </label>
          <select
            value={filtroVariedad || ''}
            onChange={(e) => setFiltroVariedad(e.target.value || null)}
            className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary-500 focus:border-primary-500 text-sm"
          >
            <option value="">Todas las variedades</option>
            {mapData.variedades.map((variedad) => (
              <option key={variedad} value={variedad}>
                {variedad}
              </option>
            ))}
          </select>
        </div>

        <div>
          <label className="block text-sm font-medium text-gray-700 mb-1">
            Ciclo Productivo
          </label>
          <select
            value={filtroCiclo || ''}
            onChange={(e) => setFiltroCiclo(e.target.value || null)}
            className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary-500 focus:border-primary-500 text-sm"
          >
            <option value="">Todos los ciclos</option>
            {mapData.ciclosProductivos.map((ciclo) => (
              <option key={ciclo} value={ciclo}>
                {ciclo}
              </option>
            ))}
          </select>
        </div>
      </div>

      <div className="mt-6 pt-4 border-t border-gray-200">
        <h3 className="text-sm font-medium text-gray-700 mb-2">Resumen</h3>
        <div className="text-sm text-gray-600 space-y-1">
          <p>Productores: {mapData.productores.length}</p>
          <p>Cultivos: {mapData.cultivos.length}</p>
        </div>
      </div>
    </div>
  );
}
