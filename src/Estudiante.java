import java.sql.SQLOutput;

public class Estudiante extends Persona {


    @Override
    public void saludar() {
        System.out.println("Saludo Estudiante");
    }

    @Override
    public void despedirse() {
        System.out.println("Despedida de estudiante");
    }
}
