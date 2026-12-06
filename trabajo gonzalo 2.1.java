
public class trabajo {

    public static void main(String[] args) {
        // Prueba de funcionamiento:
        // precioBase = 100.0, unidades = 2, tipoCliente = 1 (estudiante), conEnvio = true
        double resultado = calc(100.0, 2, 1, true);
        System.out.println("Importe total a pagar: " + resultado);
    }

    public static double calc(double preciobase, int cantidades, int tipocliente, boolean conEnvio) {
        double subtotal = preciobase * cantidades;
double descuentoEstudiante = 0.10;
double descuentoJubilado = 0.15;
double recargoEnvio = 4.95;
double iva = 0.21;
        // Descuento según tipo de cliente: 1 = Estudiante (10%), 2 = Jubilado (15%)
        if (tipocliente == 1) {
            subtotal = subtotal - (subtotal * descuentoEstudiante);
        } else if (tipocliente == 2) {
            subtotal = subtotal - (subtotal * descuentoJubilado);
        }

        // Recargo por gastos de envío urgente a domicilio
        if (conEnvio) {
            subtotal = subtotal + recargoEnvio;
        }

        // Impuesto general indirecto (IVA 21%)
        double total = subtotal * iva;

        return total;
    }
}

