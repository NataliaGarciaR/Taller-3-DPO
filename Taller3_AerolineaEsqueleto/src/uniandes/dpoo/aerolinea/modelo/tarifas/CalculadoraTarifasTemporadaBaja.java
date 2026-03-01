package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;


public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas
{
    private static final int COSTO_POR_KM_NATURAL = 600;
    private static final int COSTO_POR_KM_CORPORATIVO = 900;

    private static final double DESCUENTO_PEQUENIA = 0.02;
    private static final double DESCUENTO_MEDIANA = 0.10;
    private static final double DESCUENTO_GRANDE = 0.20;

    @Override
    protected int calcularCostoBase(Vuelo vuelo, Cliente cliente)
    {
        int distancia = calcularDistanciaVuelo(vuelo.getRuta());

        if (cliente instanceof ClienteCorporativo)
        {
            return distancia * COSTO_POR_KM_CORPORATIVO;
        }
        else
        {
            return distancia * COSTO_POR_KM_NATURAL;
        }
    }

    @Override
    protected double calcularPorcentajeDescuento(Cliente cliente)
    {
        if (cliente instanceof ClienteCorporativo)
        {
            ClienteCorporativo corp = (ClienteCorporativo) cliente;

            int tamano = corp.getTamanoEmpresa(); 

            if (tamano == 3)
                return DESCUENTO_GRANDE;
            else if (tamano == 2)
                return DESCUENTO_MEDIANA;
            else
                return DESCUENTO_PEQUENIA;
        }

        return 0;
    }
}