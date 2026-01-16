import java.util.Scanner;
public class Mini_practica{
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        final double IVA=.16;
        double suma, multiplicacion, total;

        System.out.print("Ingrese el precio del primer producto: ");
        double precio1 =sc.nextDouble();
          System.out.print("Ingrese el precio del segundo producto: ");
        double precio2 =sc.nextDouble();
          System.out.print("Ingrese el precio del tercer producto: ");
        double precio3 =sc.nextDouble();

        suma = precio1+precio2+precio3;
        multiplicacion = suma*IVA;
        total = suma+multiplicacion;
//hola
          System.out.print("su total es de: "+total);

        System.out.print("su IVA es de: "+multiplicacion);


    }
}