public class TarjetaDeCredito implements MetodoDePago {
    @Override
    public void pagar() {
        System.out.println("Ejecutando pago");
    }

    @Override
    public void consultarSaldo() {
        System.out.println("Consultando saldo");
    }
}
