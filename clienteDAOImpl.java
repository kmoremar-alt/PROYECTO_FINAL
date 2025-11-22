package com.tusistema.visitas.dao;

import com.tusistema.visitas.model.cliente;
// Asegúrate de que JpaUtil exista y contenga el método getEntityManager()
import com.tusistema.visitas.util.JpaUtil; 

import jakarta.persistence.EntityManager;
import java.util.List;

public class clienteDAOImpl implements clienteDAO {

    private final EntityManager em = JpaUtil.getEntityManager();

    /** * Implementación del método save: 
     * Guarda un nuevo cliente (persist) o actualiza uno existente (merge).
     */
    @Override
    public void save(cliente c) {
        try {
            em.getTransaction().begin();
            // Si el ID es nulo, es una nueva inserción.
            if (c.getIdCliente() == null) { 
                em.persist(c);
            } else {
                // Si el ID existe, es una actualización.
                em.merge(c);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            // Si hay un error, deshacer la transacción
            em.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    
    /** Implementación del método findById. */
    @Override
    public cliente findById(int id) {
        return em.find(cliente.class, id);
    }
    
    /** Implementación del método findAll para listar todos los clientes. */
    @Override
    public List<cliente> findAll() {
        // HQL (Hibernate Query Language) para seleccionar todos los objetos 'cliente'
        return em.createQuery("SELECT c FROM cliente c", cliente.class).getResultList();
    }
}
