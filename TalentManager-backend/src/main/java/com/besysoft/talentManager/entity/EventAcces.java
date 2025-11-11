package com.besysoft.talentManager.entity;

import lombok.*;
import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "EventAcces")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventAcces implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "tiempo", nullable = false)
    private Date tiempo;

    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "nombre", length = 100)
    private String nombre;

    @Column(name = "apellido", length = 100)
    private String apellido;

    @Column(name = "numero_tarjeta", length = 64)
    private String numeroDeTarjeta;

    @Column(name = "dispositivo", length = 64)
    private String dispositivo;

    @Column(name = "punto_evento", length = 64)
    private String puntoDelEvento;

    @Column(name = "verificacion", length = 64)
    private String verificacion;

    @Column(name = "estado", length = 64)
    private String estado;

    @Column(name = "evento", length = 128)
    private String evento;

    @Column(name = "notas", length = 512)
    private String notas;
}
