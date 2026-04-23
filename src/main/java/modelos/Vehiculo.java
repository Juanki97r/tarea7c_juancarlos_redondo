package modelos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Vehiculo {

    @JsonProperty("vehicle_make")
    private String vehicleMake;

    @JsonProperty("vehicle_model")
    private String vehicleModel;

    @JsonProperty("vehicle_year")
    private int vehicleYear;

    @JsonProperty("vehicle_vin")
    private String vehicleVin;

    @JsonProperty("vehicle_color")
    private String vehicleColor;

    @JsonProperty("vehicle_license_plate")
    private String vehicleLicensePlate;

    // Getters and Setters
    public String getVehicleMake() {
        return vehicleMake;
    }

    public void setVehicleMake(String vehicleMake) {
        this.vehicleMake = vehicleMake;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }

    public int getVehicleYear() {
        return vehicleYear;
    }

    public void setVehicleYear(int vehicleYear) {
        this.vehicleYear = vehicleYear;
    }

    public String getVehicleVin() {
        return vehicleVin;
    }

    public void setVehicleVin(String vehicleVin) {
        this.vehicleVin = vehicleVin;
    }

    public String getVehicleColor() {
        return vehicleColor;
    }

    public void setVehicleColor(String vehicleColor) {
        this.vehicleColor = vehicleColor;
    }

    public String getVehicleLicensePlate() {
        return vehicleLicensePlate;
    }

    public void setVehicleLicensePlate(String vehicleLicensePlate) {
        this.vehicleLicensePlate = vehicleLicensePlate;
    }

    // toString
    @Override
    public String toString() {
        return "Vehiculo{" +
                "vehicleMake='" + vehicleMake + '\'' +
                ", vehicleModel='" + vehicleModel + '\'' +
                ", vehicleYear=" + vehicleYear +
                ", vehicleVin='" + vehicleVin + '\'' +
                ", vehicleColor='" + vehicleColor + '\'' +
                ", vehicleLicensePlate='" + vehicleLicensePlate + '\'' +
                '}';
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Vehiculo vehiculo = (Vehiculo) o;

        if (vehicleYear != vehiculo.vehicleYear) return false;
        if (vehicleMake != null ? !vehicleMake.equals(vehiculo.vehicleMake) : vehiculo.vehicleMake != null) return false;
        if (vehicleModel != null ? !vehicleModel.equals(vehiculo.vehicleModel) : vehiculo.vehicleModel != null) return false;
        if (vehicleVin != null ? !vehicleVin.equals(vehiculo.vehicleVin) : vehiculo.vehicleVin != null) return false;
        if (vehicleColor != null ? !vehicleColor.equals(vehiculo.vehicleColor) : vehiculo.vehicleColor != null) return false;
        return vehicleLicensePlate != null ? vehicleLicensePlate.equals(vehiculo.vehicleLicensePlate) : vehiculo.vehicleLicensePlate == null;
    }

    @Override
    public int hashCode() {
        int result = vehicleMake != null ? vehicleMake.hashCode() : 0;
        result = 31 * result + (vehicleModel != null ? vehicleModel.hashCode() : 0);
        result = 31 * result + vehicleYear;
        result = 31 * result + (vehicleVin != null ? vehicleVin.hashCode() : 0);
        result = 31 * result + (vehicleColor != null ? vehicleColor.hashCode() : 0);
        result = 31 * result + (vehicleLicensePlate != null ? vehicleLicensePlate.hashCode() : 0);
        return result;
    }
}