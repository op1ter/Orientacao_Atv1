import java.io.*;
import java.util.*;

public class Main {

    // Função principal
    public static void main(String[] args) {
        try {
            int[][] matriz1 = lerMatrizDeArquivo("matriz1.txt");
            int[][] matriz2 = lerMatrizDeArquivo("matriz2.txt");

            if (!ehQuadrada(matriz1) || !ehQuadrada(matriz2)) {
                System.out.println("Uma ou ambas as matrizes não são quadradas.");
                return;
            }

            if (matriz1.length != matriz2.length) {
                System.out.println("As matrizes devem ter o mesmo tamanho para multiplicação.");
                return;
            }

            System.out.println("Matriz 1:");
            imprimirMatriz(matriz1);

            System.out.println("Matriz 2:");
            imprimirMatriz(matriz2);

            int[][] resultado = multiplicarMatrizes(matriz1, matriz2);

            System.out.println("Resultado da multiplicação:");
            imprimirMatriz(resultado);

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }

    // ======= Funções auxiliares =======

    public static int somar(int a, int b) {
        return a + b;
    }

    public static int multiplicar(int a, int b) {
        return a * b;
    }

    public static int[][] lerMatrizDeArquivo(String caminho) throws IOException {
        List<int[]> linhas = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(caminho));
        String linha;
        while ((linha = br.readLine()) != null) {
            String[] valores = linha.trim().split("\\s+");
            int[] linhaNumeros = new int[valores.length];
            for (int i = 0; i < valores.length; i++) {
                linhaNumeros[i] = Integer.parseInt(valores[i]);
            }
            linhas.add(linhaNumeros);
        }
        br.close();
        return linhas.toArray(new int[0][]);
    }

    public static boolean ehQuadrada(int[][] matriz) {
        int linhas = matriz.length;
        for (int[] linha : matriz) {
            if (linha.length != linhas) {
                return false;
            }
        }
        return true;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] linha : matriz) {
            for (int valor : linha) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }

    public static int[][] multiplicarMatrizes(int[][] A, int[][] B) {
        int n = A.length;
        int[][] resultado = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int soma = 0;
                for (int k = 0; k < n; k++) {
                    int mult = multiplicar(A[i][k], B[k][j]);
                    soma = somar(soma, mult);
                    System.out.printf("Passo [%d][%d]: %d * %d = %d, soma parcial = %d%n",
                            i, j, A[i][k], B[k][j], mult, soma);
                }
                resultado[i][j] = soma;
            }
        }

        return resultado;
    }
}
