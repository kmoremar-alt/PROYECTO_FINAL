package com.tusistema.visitas.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "VISITA")
public class visita implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_visita")
    private Integer idVisita;
    
    // RELACIÓN: Muchas Visitas tienen un Cliente (FK a Cliente)
    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private String cliente;
    
    // RELACIÓN: Muchas Visitas son asignadas a un Usuario/Técnico (FK a Usuario)
    @ManyToOne
    @JoinColumn(name = "id_tecnico", nullable = false)
    private usuario tecnico;

    @Column(name = "motivo", nullable = false, length = 255)
    private String motivo;

    @Column(name = "fecha_programada", nullable = false)
    private LocalDate fechaProgramada;

    @Column(name = "hora_programada", nullable = false)
    private LocalTime horaProgramada;
    
    @Column(name = "estado", nullable = false, length = 50)
    private String estado; // Ejemplo: 'Programada', 'Completada', 'Cancelada'

    // --- Campos para el Cierre de la Visita (Reporte) ---
    @Column(name = "hora_llegada_real")
    private LocalTime horaLlegadaReal;

    @Column(name = "hora_salida_real")
    private LocalTime horaSalidaReal;

    @Column(name = "reporte_final", columnDefinition = "TEXT")
    private String reporteFinal;

    @Column(name = "gps_coordenadas", length = 100)
    private String gpsCoordenadas;
    
    // --- CONSTRUCTORES, GETTERS Y SETTERS ---

    public visita() {
    }

    // Getters y Setters para todos los campos...

    public Integer getIdVisita() {
        return idVisita;
    }

    public void setIdVisita(Integer idVisita) {
        this.idVisita = idVisita;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public usuario getTecnico() {
        return tecnico;
    }

    public void setTecnico(usuario tecnico) {
        this.tecnico = tecnico;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public LocalDate getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(LocalDate fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public LocalTime getHoraProgramada() {
        return horaProgramada;
    }

    public void setHoraProgramada(LocalTime horaProgramada) {
        this.horaProgramada = horaProgramada;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalTime getHoraLlegadaReal() {
        return horaLlegadaReal;
    }

    public void setHoraLlegadaReal(LocalTime horaLlegadaReal) {
        this.horaLlegadaReal = horaLlegadaReal;
    }

    public LocalTime getHoraSalidaReal() {
        return horaSalidaReal;
    }

    public void setHoraSalidaReal(LocalTime horaSalidaReal) {
        this.horaSalidaReal = horaSalidaReal;
    }

    public String getReporteFinal() {
        return reporteFinal;
    }

    public void setReporteFinal(String reporteFinal) {
        this.reporteFinal = reporteFinal;
    }

    public String getGpsCoordenadas() {
        return gpsCoordenadas;
    }

    public void setGpsCoordenadas(String gpsCoordenadas) {
        this.gpsCoordenadas = gpsCoordenadas;
    }
}
