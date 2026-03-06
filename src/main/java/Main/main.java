package Main;

import java.util.Scanner;
import Banco.Cuenta;

public class main {

    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    Cuenta saldo = new Cuenta();

        System.out.println("Desea crear una cuenta?");
        System.out.println("1-si" + "\n" + "2-no");

        int res = sc.nextInt();

        if (res == 1){
            System.out.println("Ingrese el valor inicial de la cuenta");

            saldo.setSaldo(sc.nextDouble());

            if(saldo.getSaldo() < 0 ){
                System.out.println("El valor no puede ser menor a 0 ");

            }

            else {
                System.out.println("Su cuenta a sido creada con exito su saldo inicial es de: " + saldo.toString());

                while (true){
                    System.out.println("Que desea hacer ahora?" + "\n" + "1-Deposito" + "\n" + "2-Retiro" + "\n" +
                            "3-Consultar saldo" + "\n" + "4-Salir");

                    int opc = sc.nextInt();
                    switch (opc) {
                        case 1:
                            if (opc==1) {
                                boolean stop = true;
                               while(stop) {
                                   System.out.println("Ingrese el monto que desea depositar");
                                   double monto = sc.nextDouble();
                                   if (monto <= 0) {
                                       System.out.println("El monto no puede ser menor que 0");

                                   }
                                   else {
                                       saldo.setSaldo(saldo.getSaldo()+monto);
                                       System.out.println("Su saldo es de " + saldo.toString());
                                       stop = false;

                                   }
                               }

                            }
                            break;
                        case 2:
                            if (opc==2) {
                                boolean stop = true;
                                while(stop) {
                                    System.out.println("Ingrese el monto que desea retirar");
                                    double monto = sc.nextDouble();

                                    if (monto > saldo.getSaldo() ) {
                                        System.out.println("Dinero insuficiente para realizar el retiro" + "\n" +
                                                "Saldo actual: " + saldo.getSaldo());

                                    } else if (monto < 0) {
                                        System.out.println("No se puede retirar un numero negativo");

                                    }
                                    else {
                                        saldo.setSaldo(saldo.getSaldo()-monto);
                                        System.out.println("Retiro exitoso" + "\n" +
                                                   "Su saldo es de: " + saldo.toString());
                                        stop = false;

                                    }
                                }

                            }
                            break;
                        case 3:
                            if(opc==3){
                                System.out.println("Su saldo actual es de: " + saldo.toString());
                            }
                            break;
                        case 4:
                            if(opc==4){
                                System.out.println("Hasta la proxima");
                                System.exit(0);
                            }
                            break;
                        default:
                            System.out.println("Opcion no valida");
                    }

                }
            }

        }
        else {
            System.out.println("Adios");
        }
    }
}
