import java.util.Scanner;

public class calculadora {
    private Scanner sc;

    public static void main(String[] args){
        calculadora run = new calculadora();
        run.m1();
    }
    public void m1(){
        sc = new Scanner(System.in);
        System.out.println("Bienvenido a mi calculadora basica");
        System.out.println("ingresa tu primer numero");
        int num1 = sc.nextInt();
        System.out.println("ingresa tu segundo numero");
        int num2 = sc.nextInt();
        System.out.println("Ingresa la funcion que deseas utilizar:\n" +
                   "1) suma\n" +
                   "2) resta\n" +
                   "3) multiplicacion\n" +
                   "4) division");
        int opcion = sc.nextInt();
        double resultado = 0;
        if (opcion == 1){
            System.out.println("Resultado suma "+ sum(num1,num2));

        }else if(opcion ==2){
            System.out.println("resultado resta " + res(num1,num2));
        }else if (opcion ==3){
            System.out.println("resultado multiplicacion "+ mult(num1, num1));
        }else if (opcion ==4){
            System.out.println("resultado division"+ div(num1, num2));
        }else{
            System.out.println("por favor ingresa una opcion valida");
        }
    }
    
    public int sum(int n1,int n2){
        int resultado = n1 + n2;
        return resultado;

    }
    public int res(int n1,int n2){
        int resultado = n1 - n2;
        return resultado;

    }
        public int mult(int n1,int n2){
        int resultado = n1 * n2;
        return resultado;
    }
        public double div(int n1,int n2){
        double resultado = n1 / n2;
        return resultado;
    }
}
