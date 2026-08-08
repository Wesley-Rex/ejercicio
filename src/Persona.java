public abstract class Persona {

    protected String nombre;
    protected String dpi;

    public abstract void saludar();
    public abstract void despedirse();

    public void caminar(){
        System.out.println("Estoy caminando");
    }

    private void dormir(){
        //algo
    }
}
