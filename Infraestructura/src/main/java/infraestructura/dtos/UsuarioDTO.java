package infraestructura.dtos;

import infraestructura.enumeradores.Roles;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record UsuarioDTO(Long idUsuario, String nombre, String contrasenia, Roles rol) {
    public static class Builder {
        private Long idUsuario;
        private String nombre;
        private String contrasenia;
        private Roles rol;
        
        public Builder idUsuario(Long idUsuario) {
            this.idUsuario = idUsuario;
            return this;
        }
        
        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }
        
        public Builder contrasenia(String contrasenia) {
            this.contrasenia = contrasenia;
            return this;
        }
        
        public Builder rol(Roles rol) {
            this.rol = rol;
            return this;
        }
        
        public UsuarioDTO build() {
            return new UsuarioDTO(idUsuario, nombre, contrasenia, rol);
        }
    }

}
