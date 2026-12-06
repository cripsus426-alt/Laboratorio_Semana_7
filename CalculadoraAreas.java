public class CalculadoraAreas {

    public double sumarAreas(Figura[] figuras) {
        double total = 0;

        for (Figura figura : figuras) {
            total += figura.calcularArea();
        }

        return total;
    }
}