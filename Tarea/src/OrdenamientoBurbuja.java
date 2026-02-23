import java.util.Arrays;

public class OrdenamientoBurbuja {

    public static  int[] ordenamiento(int[] arreglo){
        int marcaOptimizacion = arreglo.length - 1;
        int comparaciones = 0;

        while (marcaOptimizacion > 0){
            int nuevaMarca = 0;

            for (int i = 0; i < marcaOptimizacion; i++){
                int vIzquierda = arreglo[i];
                int vDerecha = arreglo[i+1];

                if (vIzquierda > vDerecha){
                    arreglo[i] = vDerecha;
                    arreglo[i+1] = vIzquierda;
                    nuevaMarca = i;
                }
                comparaciones++;
            }
            marcaOptimizacion = nuevaMarca;
        }

        System.out.println("comparaciones = " + comparaciones);
        return arreglo;
    }

    public static void main(String[] args) {
        int[] arr = new int[10];

        for (int i = 0; i < arr.length; i++){
            int numRandom = (int) (Math.random()*10 + 1);
            arr[i] = numRandom;
        }

        System.out.println("arr = " + Arrays.toString(arr));
        System.out.println("Despues: " + Arrays.toString(OrdenamientoBurbuja.ordenamiento(arr)));
        System.out.println("Tiempo de ejecucion: " + System.nanoTime());
    }
}
