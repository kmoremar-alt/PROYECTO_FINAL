package com.tusistema.visitas.dao;

import com.tusistema.visitas.model.visita;
// Asegúrate de que JpaUtil exista y contenga el método getEntityManager()
import com.tusistema.visitas.util.JpaUtil; 

import jakarta.persistence.EntityManager;
import java.util.List;

public class visitaDAOImpl implements visitaDAO {

    private final EntityManager em = JpaUtil.getEntityManager();

    /** * Implementación del método save: 
     * Guarda una nueva visita (persist) o actualiza una existente (merge).
     * Esto se usa tanto para Programar una visita (Crear) como para Cerrarla (Actualizar).
     */
    @Override
    public void save(visita v) {
        try {
            em.getTransaction().begin();
            // Si el ID es nulo, es una nueva inserción.
            if (v.getIdVisita() == null) { 
                em.persist(v);
            } else {
                // Si el ID existe, es una actualización (Cierre/Edición).
                em.merge(v);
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
    public visita findById(int id) {
        return em.find(visita.class, id);
    }
    
    /** Implementación del método findAll para listar todas las visitas. */
    @Override
    public List<visita> findAll() {
        // HQL (Hibernate Query Language) para seleccionar todos los objetos 'visita'
        return em.createQuery("SELECT v FROM visita v", visita.class).getResultList();
    }
    
    // Aquí podrías añadir métodos como findByTecnico(int tecnicoId) o findByEstado(String estado)
    // para los Dashboards de Gestión.
}