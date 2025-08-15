package com.example.tarea1.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@EqualsAndHashCode(callSuper=false)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="TBL_PRODUCTOS")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PRODUCTO")
    @SequenceGenerator(name="SEQ_PRODUCTO", sequenceName="SEQ_PRODUCTO", allocationSize=1)
    @Column(name = "IDPRODUCTO", nullable = false, updatable = false)
    private Long idproducto;
    @NotNull(message = "El nombre no puede ser nulo")
    @NotBlank(message = "El nombre no puede estar en blanco")
    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;
    @NotNull(message = "El precio no puede ser nulo")
    @NotBlank(message = "El precio no puede estar en blanco")
    @Column(name = "PRECIO", nullable = false, length = 100)
    private Long precio;
    @NotNull(message = "El stock no puede ser nulo")
    @NotBlank(message = "El stock no puede estar en blanco")
    @Column(name = "STOCK", nullable = false, length = 100)
    private String stock;
    @ManyToOne
    @JoinColumn(name="IDCATEGORIA", nullable = false)
    @JsonBackReference
    private Categoria categoria;
    @NotNull(message = "El estado no puede ser nulo")
    @NotBlank(message = "El estado no puede estar en blanco")
    @Column(name = "ESTADO", nullable = false, length = 1)
    private Character estado;

}
