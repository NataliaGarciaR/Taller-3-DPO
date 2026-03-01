package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;

public abstract class CalculadoraTarifas
{
    public static final double IMPUESTO = 0.28;

    public int calcularTarifa(Vuelo vuelo, Cliente cliente)
    {
        int costoBase = calcularCostoBase(vuelo, cliente);

        double porcentajeDescuento = calcularPorcentajeDescuento(cliente);
        int valorDescuento = (int)(costoBase * porcentajeDescuento);

        int subtotal = costoBase - valorDescuento;

        int impuestos = calcularValorImpuestos(subtotal);

        return subtotal + impuestos;
    }

    protected abstract int calcularCostoBase(Vuelo vuelo, Cliente cliente);

    protected abstract double calcularPorcentajeDescuento(Cliente cliente);

    protected int calcularDistanciaVuelo(Ruta ruta)
    {
        Aeropuerto origen = ruta.getOrigen();
        Aeropuerto destino = ruta.getDestino();

        double lat1 = origen.getLatitud();
        double lon1 = origen.getLongitud();
        double lat2 = destino.getLatitud();
        double lon2 = destino.getLongitud();

        double distancia = Math.sqrt(
            Math.pow(lat2 - lat1, 2) +
            Math.pow(lon2 - lon1, 2)
        );

        return (int) distancia;
    }

    protected int calcularValorImpuestos(int costoBase)
    {
        return (int)(costoBase * IMPUESTO);
    }
}
