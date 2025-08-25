public class contador {
    public static void main(String[] args) {
        int[] numeros = {1,1,1,2,3,4,5};

        for (int i = 0; i < numeros.length; i++) {
            int contador = 0;
            for (int j = 0; j < numeros.length; j++) {
                if (numeros[i] == numeros[j]) {
                    contador++;
                }
            }
            System.out.println(numeros[i] + " se repite " + contador);
        }
    }
}
