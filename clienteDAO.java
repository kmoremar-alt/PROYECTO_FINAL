package com.tusistema.visitas.dao;

import com.tusistema.visitas.model.cliente;
import java.util.List;

public interface clienteDAO {
    
    /** Guarda o actualiza un objeto Cliente en la base de datos. */
    void save(cliente cliente);
    
    /** Busca un Cliente por su identificador único. */
    cliente findById(int id);
    
    /** Obtiene la lista completa de Clientes. */
    List<cliente> findAll();
    
}
