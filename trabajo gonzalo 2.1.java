/**
 * Aplicación de facturación para una tienda.
 * Calcula el importe final de una compra aplicando descuentos,
 * gastos de envío e impuestos.
 *
 * @author Gonzalo
 * @version 1.0
 */
public class FacturacionTienda {

    /**
     * Método principal de ejecución.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {

        double resultado = calc(100.0, 2, 1, true);

        System.out.println("Importe total a pagar: " + resultado);
    }

    /**
     * Calcula el importe final de una compra.
     *
     * @param precioBase precio unitario del producto
     * @param cantidad número de unidades compradas
     * @param tipoCliente tipo de cliente
     *                     (1 = Estudiante, 2 = Jubilado)
     * @param conEnvio indica si se aplica envío urgente
     * @return importe total con descuentos, envío e IVA
     */
    public static double calc(double precioBase,
                              int cantidad,
                              int tipoCliente,
                              boolean conEnvio) {

        double subtotal = precioBase * cantidad;

        double descuentoEstudiante = 0.10;
        double descuentoJubilado = 0.15;
        double descuentoexclusivo = 0.20
        double recargoEnvio = 4.95;
        double iva = 0.21;

        if (tipoCliente == 1) {
            subtotal = subtotal - (subtotal * descuentoEstudiante);
        } else if (tipoCliente == 2) {
            subtotal = subtotal - (subtotal * descuentoJubilado);
        } else if (tipoCliente == 3) {
            subtotal = subtotal - (subtotal * descuentoexclusivo);
        }

        if (conEnvio) {
            subtotal = subtotal + recargoEnvio;
        }

        return subtotal * (1 + iva);
    }
}
