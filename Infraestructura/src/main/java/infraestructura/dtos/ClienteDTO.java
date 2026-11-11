package infraestructura.dtos;

import java.util.*;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record ClienteDTO(Long id, String nombre, String telefono, String correo, String direccion, List<VehiculoDTO> vehiculos) {
    public static Builder builder() {
        return new Builder();
    }
    public static class Builder {
        private Long id;
        private String nombre;
        private String telefono;
        private String correo;
        private String direccion;
        private List<VehiculoDTO> vehiculos;
        
        public Builder idCliente(Long idCliente) {
            this.id = idCliente;
            return this;
        }
        
        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }
        
        public Builder telefono(String telefono) {
            this.telefono = telefono;
            return this;
        }
        
        public Builder correo(String correo) {
            this.correo = correo;
            return this;
        }
        
        public Builder direccion(String direccion) {
            this.direccion = direccion;
            return this;
        }
        
        public Builder vehiculos(List<VehiculoDTO> vehiculos) {
            this.vehiculos = vehiculos;
            return this;
        }
        
        public ClienteDTO build() {
            return new ClienteDTO(id, nombre,telefono,correo, direccion,vehiculos);
        }
    }
}
