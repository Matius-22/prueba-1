public class metodoejemplo {
    public static void pollo(String nombre,int edad){
        System.out.println("hola " + nombre + " bievenido a java, tienes " + edad +" años");
    }
    public static void main(String[]args){
        pollo("Matius", 18);
        cerdo(3);
    }
    /*recursion metodo se llama a si mismo */ 
    public static void cerdo(int cuentaregresiva){
        if(cuentaregresiva >= 0){
        if(cuentaregresiva == 0){
            System.out.println("!EXPLOSION!");
        }else{
            System.out.println(cuentaregresiva);
            cerdo(cuentaregresiva - 1);
        }
    }
    }
}


