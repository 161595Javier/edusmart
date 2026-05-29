package com.edusmart.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(
        name = "tbl_cursos_base",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_tbl_cursos_base_nombre",
                        columnNames = "nombre_curso"
                )
        }
)
public class CursoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_curso")
    private Long idCurso;

    @Column(name = "nombre_curso", length = 120, nullable = false)
    private String nombreCurso;

    @Column(name = "precio_usd", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUsd;

    @Column(name = "horas_duracion", nullable = false)
    private Integer horasDuracion;

    public CursoEntity() {
    }

    public CursoEntity(Long idCurso, String nombreCurso, BigDecimal precioUsd, Integer horasDuracion) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.precioUsd = precioUsd;
        this.horasDuracion = horasDuracion;
    }

    public Long getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(Long idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public BigDecimal getPrecioUsd() {
        return precioUsd;
    }

    public void setPrecioUsd(BigDecimal precioUsd) {
        this.precioUsd = precioUsd;
    }

    public Integer getHorasDuracion() {
        return horasDuracion;
    }

    public void setHorasDuracion(Integer horasDuracion) {
        this.horasDuracion = horasDuracion;
    }
}