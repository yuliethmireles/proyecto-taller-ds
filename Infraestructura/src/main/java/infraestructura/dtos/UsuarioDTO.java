package infraestructura.dtos;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record UsuarioDTO(Long idUsuario, String nombre, String contrasenia, String rol) {
    public static class Builder {
        private Long idUsuario;
        private String nombre;
        private String contrasenia;
        private String rol;
        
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
        
        public Builder rol(String rol) {
            this.rol = rol;
            return this;
        }
        
        public UsuarioDTO build() {
            return new UsuarioDTO(idUsuario, nombre, contrasenia, rol);
        }
    }

}
