import { Cultivo } from '../types';

interface CultivoInfoPanelProps {
  cultivo: Cultivo;
  onClose: () => void;
}

export default function CultivoInfoPanel({ cultivo, onClose }: CultivoInfoPanelProps) {
  return (
    <div className="w-80 bg-white border-l border-gray-200 p-4 overflow-y-auto">
      <div className="flex items-center justify-between mb-4">
        <h2 className="text-lg font-semibold text-gray-900">Detalle del Cultivo</h2>
        <button
          onClick={onClose}
          className="text-gray-400 hover:text-gray-600"
        >
          <svg className="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M6 18L18 6M6 6l12 12" />
          </svg>
        </button>
      </div>

      <div className="space-y-4">
        <div>
          <h3 className="text-xl font-bold text-gray-900">{cultivo.variedad}</h3>
          <p className="text-gray-600">{cultivo.especie}</p>
        </div>

        <div className="bg-gray-50 rounded-lg p-3">
          <h4 className="text-sm font-medium text-gray-700 mb-2">Productor</h4>
          <p className="text-gray-900 font-medium">{cultivo.productorNombre}</p>
          <p className="text-sm text-gray-500">Código: {cultivo.productorCodigo}</p>
        </div>

        <div className="grid grid-cols-2 gap-3">
          <div className="bg-gray-50 rounded-lg p-3">
            <p className="text-xs text-gray-500">Superficie</p>
            <p className="text-lg font-semibold text-gray-900">
              {cultivo.superficieHectareas?.toFixed(2) || '-'} ha
            </p>
          </div>
          <div className="bg-gray-50 rounded-lg p-3">
            <p className="text-xs text-gray-500">Ciclo</p>
            <p className="text-lg font-semibold text-gray-900">
              {cultivo.cicloProductivo || '-'}
            </p>
          </div>
        </div>

        <div className="bg-gray-50 rounded-lg p-3">
          <h4 className="text-sm font-medium text-gray-700 mb-2">Ubicación</h4>
          <p className="text-sm text-gray-600">
            Lat: {cultivo.latitud.toFixed(6)}
          </p>
          <p className="text-sm text-gray-600">
            Lng: {cultivo.longitud.toFixed(6)}
          </p>
        </div>

        {cultivo.fechaSiembra && (
          <div className="bg-gray-50 rounded-lg p-3">
            <h4 className="text-sm font-medium text-gray-700 mb-2">Fechas</h4>
            <p className="text-sm text-gray-600">
              Siembra: {new Date(cultivo.fechaSiembra).toLocaleDateString()}
            </p>
            {cultivo.fechaCosechaEstimada && (
              <p className="text-sm text-gray-600">
                Cosecha est.: {new Date(cultivo.fechaCosechaEstimada).toLocaleDateString()}
              </p>
            )}
          </div>
        )}

        {cultivo.observaciones && (
          <div className="bg-gray-50 rounded-lg p-3">
            <h4 className="text-sm font-medium text-gray-700 mb-2">Observaciones</h4>
            <p className="text-sm text-gray-600">{cultivo.observaciones}</p>
          </div>
        )}
      </div>
    </div>
  );
}
