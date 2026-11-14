package infraestructura.dtos;

import infraestructura.enumeradores.CondicionVehiculo;

/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public record VehiculoDTO(Long idVehiculo, String marca, String modelo, int anio, String placa, CondicionVehiculo condicionVehiculo, Long idCliente) {
    @Override
    public String toString() {
        return "marca= " + marca + "placa= " + placa;
    }
    public static class Builder {
        private Long idVehiculo;
        private String marca;
        private String modelo;
        private int anio;
        private String placa;
        private CondicionVehiculo condicionVehiculo;
        private Long idCliente;
        
        public Builder() {
            this.condicionVehiculo = CondicionVehiculo.BUENO;
        }
        
        public Builder idVehiculo(Long idVehiculo){
            this.idVehiculo = idVehiculo;
            return this;
        }
        
        public Builder marca(String marca) {
            this.marca = marca;
            return this;
        }
        
        public Builder modelo(String modelo) {
            this.modelo = modelo;
            return this;
        }
        
        public Builder anio(int anio) {
            this.anio = anio;
            return this;
        }
        
        public Builder placa(String placa) {
            this.placa = placa;
            return this;
        }
        
        public Builder condicionVehiculo(CondicionVehiculo condicionVehiculo) {
            this.condicionVehiculo = condicionVehiculo;
            return this;
        }
        
        public Builder idCliente(Long idCliente) {
            this.idCliente = idCliente;
            return this;
        }
        
        public VehiculoDTO build() {
            return new VehiculoDTO(idVehiculo, marca, modelo, anio, placa, condicionVehiculo, idCliente);
        }
    }
}
