
public class Main {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        int[] listNumeros = {1,2,3,4,5,6,7,8,9,10};

         numeros[0] = 10;
         numeros[1] = 20;
         numeros[2] = 30;
         numeros[3] = 40;
         numeros[4] = 50;
         numeros[5] = 60;
         numeros[6] = 70;
         numeros[7] = 80;
         numeros[8] = 90;
         numeros[9] = 100;

         for(int i = 0; i < numeros.length; i++) {
             System.out.println( "Elemento " + (i+1) + ": " + numeros[i]);
         }

        for (int num: numeros) {
            System.out.println(num);
        }

    }
}