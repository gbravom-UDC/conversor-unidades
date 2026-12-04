package src;

public class ConversorUnidades {

    public double convertirKilometrosAMillas(double km) {
        return km * 0.621371;
    }

    public double convertirCelsiusAFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32.0;
    }

    public double convertirKilogramosALibras(double kg) {
        return kg * 2.20462;
    }

    public double convertirCentimetrosAPulgadas(double cm) {
        return cm / 2.54;
    }
}
