import java.util.Scanner;
void main() {
int nota = 85;
Scanner entrada;
double suma;
 //   for (int i = 1; i <=90; i++) {
   //      IO.println("i = " + i);
    //}
    Estudiante bryan= new Estudiante();
    Catedratico jp= new Catedratico();
    bryan.saludar();
    bryan.despedirse();
    jp.saludar();
    jp.despedirse();

    TarjetaDeCredito tc = new TarjetaDeCredito();
    tc.consultarSaldo();
    tc.pagar();
}
