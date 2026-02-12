public class OperacionesMatriz {

    public static int[][] sumaMatrices(int[][] matrizA, int[][] matrizB) {
        
        int[][] matrizResultado = new int[matrizA.length][matrizA[0].length];

        for (int i = 0; i < matrizA.length; i++){
            for(int j = 0; j < matrizA[0].length; j++){
                matrizResultado[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }
        return matrizResultado;
    }

    public static int[][] multiplicaMatrices(int[][] matrizA, int[][] matrizB) {
        int[][] matrizProducto = new int[matrizA.length][matrizB[0].length];

        for (int i = 0; i < matrizA.length; i++){
            for (int j = 0; j < matrizB[0].length; j++){
                for (int k = 0; k < matrizA[0].length; k++){
                    matrizProducto[i][j] += matrizA[i][k] * matrizB[k][j];
                }
            }
        }
        return matrizProducto;
    }

    public static int[][] traspuestaMatriz(int[][] matriz) {
        int [][] matrizT = new int[matriz.length][matriz[0].length];
        for(int i = 0 ; i < matriz.length; i++){
            for(int j = 0; j < matriz[0].length; j++){
                matrizT[i][j] = matriz[j][i];
            }
        }
        return matrizT;
    }

    public static String imprimeMatriz(int[][] matriz) {
        String cadena = "";
        for (int renglon = 0; renglon < matriz.length; renglon++) {
            cadena += "( ";
            for (int columna = 0; columna < matriz[0].length; columna++) {
                cadena += matriz[renglon][columna];
                if (columna < matriz[0].length - 1) {
                    cadena += ", ";
                }
            }
            cadena += " )\n";
        }
        return cadena;
    }


public static void main(String[] args){
    

    int[][] m3 = { { 3, 2, 1}, { 9, 11, 5}, { 6, 0, 13}};
    int[][] m1 = { { 1, 0, 0}, { 0, 1, 0}, { 0, 0, 1}};

    int[][] mR1 = sumaMatrices(m3, m1);
    int[][] mR2 = multiplicaMatrices(m1, m3);
    int[][] mR3 = traspuestaMatriz(m3);
    System.out.println(imprimeMatriz(mR1) + "\n" + imprimeMatriz(mR2) + "\n" + imprimeMatriz(mR3) + "\n");

}
}