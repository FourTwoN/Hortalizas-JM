import { Distancia } from '../types';

interface DistanciasPanelProps {
  distancias: Distancia[];
  onClose: () => void;
}

export default function DistanciasPanel({ distancias, onClose }: DistanciasPanelProps) {
  return (
    <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <div className="bg-white rounded-lg shadow-xl max-w-2xl w-full mx-4 max-h-[80vh] overflow-hidden">
        <div className="flex items-center justify-between p-4 border-b border-gray-200">
          <h2 className="text-lg font-semibold text-gray-900">
            Distancias a otros cultivos
          </h2>
          <button
            onClick={onClose}
            className="text-gray-400 hover:text-gray-600"
          >
            <svg className="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M6 18L18 6M6 6l12 12" />
            </svg>
          </button>
        </div>

        <div className="p-4 overflow-y-auto max-h-[60vh]">
          {distancias.length === 0 ? (
            <p className="text-center text-gray-500 py-8">
              No hay otros cultivos para comparar
            </p>
          ) : (
            <div className="space-y-3">
              {distancias.map((distancia, index) => (
                <div
                  key={index}
                  className={`p-4 rounded-lg border ${
                    distancia.cumpleDistanciaMinima
                      ? 'bg-green-50 border-green-200'
                      : 'bg-red-50 border-red-200'
                  }`}
                >
                  <div className="flex items-center justify-between">
                    <div>
                      <p className="font-medium text-gray-900">
                        {distancia.productorDestinoNombre}
                      </p>
                      <p className="text-sm text-gray-600">
                        {distancia.cultivoDestinoVariedad} - Código: {distancia.productorDestinoCodigo}
                      </p>
                    </div>
                    <div className="text-right">
                      <p className={`text-lg font-bold ${
                        distancia.cumpleDistanciaMinima ? 'text-green-700' : 'text-red-700'
                      }`}>
                        {distancia.distanciaMetros >= 1000
                          ? `${distancia.distanciaKm.toFixed(2)} km`
                          : `${Math.round(distancia.distanciaMetros)} m`
                        }
                      </p>
                      <p className="text-xs text-gray-500">
                        Min. requerida: {distancia.distanciaMinimaRequerida} m
                      </p>
                    </div>
                  </div>
                  <div className="mt-2">
                    {distancia.cumpleDistanciaMinima ? (
                      <span className="inline-flex items-center px-2 py-1 rounded-full text-xs font-medium bg-green-100 text-green-800">
                        <svg className="w-3 h-3 mr-1" fill="currentColor" viewBox="0 0 20 20">
                          <path fillRule="evenodd" d="M16.707 5.293a1 1 0 010 1.414l-8 8a1 1 0 01-1.414 0l-4-4a1 1 0 011.414-1.414L8 12.586l7.293-7.293a1 1 0 011.414 0z" clipRule="evenodd" />
                        </svg>
                        Cumple distancia mínima
                      </span>
                    ) : (
                      <span className="inline-flex items-center px-2 py-1 rounded-full text-xs font-medium bg-red-100 text-red-800">
                        <svg className="w-3 h-3 mr-1" fill="currentColor" viewBox="0 0 20 20">
                          <path fillRule="evenodd" d="M4.293 4.293a1 1 0 011.414 0L10 8.586l4.293-4.293a1 1 0 111.414 1.414L11.414 10l4.293 4.293a1 1 0 01-1.414 1.414L10 11.414l-4.293 4.293a1 1 0 01-1.414-1.414L8.586 10 4.293 5.707a1 1 0 010-1.414z" clipRule="evenodd" />
                        </svg>
                        NO cumple distancia mínima
                      </span>
                    )}
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>

        <div className="p-4 border-t border-gray-200 bg-gray-50">
          <div className="flex items-center justify-between text-sm">
            <span className="text-gray-600">
              Total de cultivos cercanos: {distancias.length}
            </span>
            <span className={`font-medium ${
              distancias.some(d => !d.cumpleDistanciaMinima)
                ? 'text-red-600'
                : 'text-green-600'
            }`}>
              {distancias.filter(d => !d.cumpleDistanciaMinima).length} conflictos
            </span>
          </div>
        </div>
      </div>
    </div>
  );
}
