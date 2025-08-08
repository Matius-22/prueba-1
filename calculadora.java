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

    }
}
