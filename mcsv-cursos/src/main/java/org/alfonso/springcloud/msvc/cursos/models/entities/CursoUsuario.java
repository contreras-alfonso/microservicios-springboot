package org.alfonso.springcloud.msvc.cursos.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cursos_usuarios")
public class CursoUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "usuario_id", unique = true)
    //@Column(name = "usuario_id", unique = true) // Con este unique true, un usuario estará registrado una sola vez en la tabla, no mas de 1 vez
    private Long usuarioId;


    @Override
    public boolean equals(Object obj) {
       if(this == obj){
           return true;
       }
       if(!(obj instanceof CursoUsuario)){
           return false;
       }
       CursoUsuario o = (CursoUsuario) obj;
       return this.usuarioId != null && this.usuarioId.equals(o.usuarioId);
    }
}
