import java.util.Scanner;
public class Program {
    final static int OPCION_INGRESA = 1, OPCION_RETIRAR = 2 , OPCION_SALDO = 3, OP_SALIR = 4;
    public static void main(String[] args) {

        BankAccount bankAccount = new BankAccount();
        while(true){
            System.out.println("Introduce tu acción");
            System.out.println("\t1.Ingresa");
            System.out.println("\t2.Retira");
            System.out.println("\t3.Saldo");
            System.out.println("\t3.Salir");

            Scanner sc = new Scanner (System.in);
            int opcionUsuario = sc.nextInt();
            double saldo = 0;
            if(opcionUsuario == OPCION_INGRESA){
                System.out.println("Introduce el dinero a ingresar:");
                double ingreso = sc.nextDouble();
                saldo = bankAccount.ingresarDinero(ingreso);
            }

            if(opcionUsuario == OPCION_RETIRAR){
                System.out.println("Introduce el dinero a retirar:");
                double ingreso = sc.nextDouble();
                saldo = bankAccount.retirarDinero(ingreso);
                if(saldo == -1){
                    System.err.println("Saldo insuficiente");
                }
            }

            if(opcionUsuario == OPCION_SALDO){
                saldo = bankAccount.getSaldo();
            }

            if(opcionUsuario == OP_SALIR){
                System.out.println("Adiós, gracias por tu dinero");
                break;
            }

            System.out.println("El saldo actual es; " + saldo);
        }
    }
}
