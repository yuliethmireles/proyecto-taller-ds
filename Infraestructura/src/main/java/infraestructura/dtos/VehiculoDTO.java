package infraestructura.dtos;

import infraestructura.enumeradores.CondicionVehiculo;


/**
 * @author Yulieth Mireles
 * @author Gael Galaviz
 */
public class VehiculoDTO {

    private int idVehiculo;
    private String marca;
    private String modelo;
    private int anio;
    private String placa;
    private CondicionVehiculo condicionVehiculo;

    public VehiculoDTO() {

    }

    public VehiculoDTO(int idVehiculo, String marca, String modelo, int anio, String placa, CondicionVehiculo condicionVehiculo) {
        this.idVehiculo = idVehiculo;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.placa = placa;
        this.condicionVehiculo = condicionVehiculo;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public CondicionVehiculo getCondicionVehiculo() {
        return condicionVehiculo;
    }

    public void setCondicionVehiculo(CondicionVehiculo condicionVehiculo) {
        this.condicionVehiculo = condicionVehiculo;
    }

}
