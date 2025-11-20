package com.daniel.repository;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import com.daniel.model.Vehiculos;

public class ParqueaderoDatos {
    
    private final Set<String> placas = new HashSet<>();

    private final Map<String, Vehiculos> mapaPlacas = new HashMap<>();

    public void guardar(Vehiculos vehiculo){
        placas.add(vehiculo.getPlaca());
        mapaPlacas.put(vehiculo.getPlaca(), vehiculo);
    }

    public void registrarIngreso(String placa){
        mapaPlacas.get(placa).registrarIngreso();
    }

    public boolean existePlaca(String placa){
        return placas.contains(placa);
    }

    public Vehiculos buscar(String placa){
        return mapaPlacas.get(placa);
    }


}
