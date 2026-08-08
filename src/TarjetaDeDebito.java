public class TarjetaDeDebito implements MetodoDePago{
    @Override
    public void pagar() {
        System.out.println("Ejecuando pago con tarjeta debido");
    }

    @Override
    public void consultarSaldo() {
        System.out.println("Ejecutando pago con tarjeta debito");
    }

    private void asociarCuenta(){
        System.out.println("Asociar una cuenta bancaria");
    }
}
