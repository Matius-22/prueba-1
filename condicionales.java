import java.util.Scanner;

public class condicionales {
    private Scanner scanner;

    public condicionales(){
        scanner = new Scanner(System.in);

    }

    public static void main(String[] args){
        condicionales exe = new condicionales();
        exe.menu();
    }

    public void menu(){
        System.out.println("Cual es tu edad?");
        int edad = scanner.nextInt();
        if(edad>=18){
            System.out.println("eres mayor de edad");
        }else{
            System.out.println("eres menor de edad");
        }

        System.out.println("escribe un numero:");
        int num = scanner.nextInt();
        
        if (num % 2 == 0){
            System.out.println("es par");
        }else{
            System.out.println("es impar");
        }
        System.out.println("Escribe una nota");
        double grade = scanner.nextDouble();
        if(grade >=4){
            if(grade >= 4.8){
                System.out.println("excelente calificacion");
            }else{
                System.out.println("pasate con buena nota");
            }
        }else if(grade>3){
            System.out.println("pasaste");
        }else if(grade == 3){
            System.out.println("pasate raspao");
        }else{
            System.out.println("resprobaste");
        }
        

        /*Metodo switch case */
        System.out.println("Escribe un numero para identificar un dia de la semana");
        int nume = scanner.nextInt();
        switch (nume){
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
    
            default:
                System.out.println("introduce un numero del 1 al 7");
                break;
        }
    }
}
