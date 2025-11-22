package com.tusistema.visitas.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {

    // La EntityManagerFactory es costosa de crear, se inicializa una sola vez (Singleton).
    private static final EntityManagerFactory entityManagerFactory = buildEntityManagerFactory();

    /**
     * Método privado para inicializar la EntityManagerFactory.
     * Se usa el nombre de la Unidad de Persistencia definida en el archivo persistence.xml.
     * Asegúrate de que 'visitas-pu' coincida con tu configuration.
     */
    private static EntityManagerFactory buildEntityManagerFactory() {
        try {
            // Cargar la unidad de persistencia (Persistence Unit)
            return Persistence.createEntityManagerFactory("visitas-pu");
        } catch (Exception ex) {
            System.err.println("La creación de la EntityManagerFactory falló." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Método público para obtener una instancia de EntityManager.
     * Los DAOs usarán este método para obtener una conexión a la DB.
     */
    public static EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }
    
    /**
     * Método para cerrar la EntityManagerFactory cuando la aplicación finaliza.
     */
    public static void close() {
        if (entityManagerFactory != null) {
            entityManagerFactory.close();
        }
    }
}
