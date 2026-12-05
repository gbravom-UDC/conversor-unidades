package src;

public class ConversorUnidades {

    public double convertirKilometrosAMillas(double km) {
        return km * 0.621371;
    }
// Módulo 2: conversión de grados Celsius a Fahrenheit
    public double convertirCelsiusAFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32.0;
    }
// Modulo 3: Kilogramos a libras
    public double convertirKilogramosALibras(double kg) {
        return kg * 2.20462;
    }
// Modulo 4: Centimetros a pulgadas
    public double convertirCentimetrosAPulgadas(double cm) {
        return cm / 2.54;
    }
}
