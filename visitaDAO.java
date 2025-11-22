package com.tusistema.visitas.dao;

import com.tusistema.visitas.model.visita;
import java.util.List;

public interface visitaDAO {
    
    /** Guarda o actualiza una Visita. */
    void save(visita visita);
    
    /** Busca una Visita por su identificador. */
    visita findById(int id);
    
    /** Obtiene la lista de todas las Visitas. */
    List<visita> findAll();
    

}
