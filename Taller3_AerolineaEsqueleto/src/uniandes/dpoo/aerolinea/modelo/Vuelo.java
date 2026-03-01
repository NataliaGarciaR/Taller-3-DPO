package uniandes.dpoo.aerolinea.modelo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.tiquetes.GeneradorTiquetes;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;

public class Vuelo
{
    private Ruta ruta;
    private String fecha;
    private Avion avion;
    private List<Tiquete> tiquetes;

    public Vuelo(Ruta ruta, String fecha, Avion avion)
    {
        this.ruta = ruta;
        this.fecha = fecha;
        this.avion = avion;
        this.tiquetes = new ArrayList<>();
    }

    public Ruta getRuta()
    {
        return ruta;
    }

    public String getFecha()
    {
        return fecha;
    }

    public Avion getAvion()
    {
        return avion;
    }

    public Collection<Tiquete> getTiquetes()
    {
        return tiquetes;
    }

    public int venderTiquetes(Cliente cliente, CalculadoraTarifas calculadora, int cantidad)
    {
        int total = 0;

        for (int i = 0; i < cantidad; i++)
        {
            int tarifa = calculadora.calcularTarifa(this, cliente);

            Tiquete nuevo = GeneradorTiquetes.generarTiquete(this, cliente, tarifa);

            tiquetes.add(nuevo);
            cliente.agregarTiquete(nuevo);
            GeneradorTiquetes.registrarTiquete(nuevo);

            total += tarifa;
        }

        return total;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (obj instanceof Vuelo)
        {
            Vuelo otro = (Vuelo) obj;
            return this.ruta.equals(otro.ruta) && this.fecha.equals(otro.fecha);
        }
        return false;
    }
}
