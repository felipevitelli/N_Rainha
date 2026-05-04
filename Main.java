import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int n = 4;// Define o tamanho do tabuleiro (N x N) e o número de rainhas
        List<List<String>> resultados = sol.solveNQueens(n);//Chama o método e armazena as soluções

        System.out.println("Encontradas " + resultados.size() + " soluções para N=" + n + ":\n");
        //Percorre cada solução individual encontrada
        for (List<String> solucao : resultados) {
            //Percorre cada linha de uma solução específica
            for (String linha : solucao) {
                System.out.println(linha);
            }
            System.out.println();
        }
    }
}

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> solucoes = new ArrayList<>(); //Array list que armazena as combinações que deram certo
        char[][] tabuleiro = new char[n][n]; //matriz utilizada para representação visual do tabuleiro

        //estruturas de repetição para inserir um ponto em cada linha e coluna do tabuleiro.
        for (int linha = 0; linha < n; linha++) {
            for (int coluna = 0; coluna < n; coluna++) {
                tabuleiro[linha][coluna] = '.';
            }
        }

        backtracking(n, solucoes, tabuleiro, 0); //inicializa a busca pela primeira linha do tabuleiro
        return solucoes;
    }

    void backtracking(int n, List<List<String>> solucoes, char[][] tabuleiro, int linhaAtual) {
        //Se a linha atual for igual a N, significa que todas as rainhas foram posicionadas corretamente
        if (linhaAtual == n) {
            List<String> solucao = new ArrayList<>(); // lista temproaria da configuração atual do tabuleiro
            for (char[] linha : tabuleiro) {
                solucao.add(new String(linha)); // converte o array em string e adiciona na lista de solução
            }
            solucoes.add(solucao); //Adiciona a combinação completa na lista de soluções
            return; //Faz o backtracking para tentar outras combinações
        }

        for (int coluna = 0; coluna < n; coluna++) { // Percorre todas as colunas da linha atual para tentar posicionar uma rainha
            if (posicaoSegura(n, tabuleiro, linhaAtual, coluna)) { //Verifica se é possivel colocar uma rainha na posição
                tabuleiro[linhaAtual][coluna] = 'Q'; // coloca a rainha no tabuleiro representada pela letra Q
                backtracking(n, solucoes, tabuleiro, linhaAtual + 1); //Chama a função recursivamente para tentar posicionar a rainha na próxima linha
                tabuleiro[linhaAtual][coluna] = '.'; // Usa o backtracking e remove a rainha para liberar o espaço e testar a próxima coluna disponível
            }
        }
    }

    boolean posicaoSegura(int n, char[][] tabuleiro, int linha, int coluna) {
        //Percorre todas as linhas acima da linha atual na mesma coluna
        for (int i = 0; i < linha; i++) {
            if (tabuleiro[i][coluna] == 'Q') return false; //Se encontrar uma rainha a posição não é segura
        }

        //Percorre a diagonal da esquerda para verificar se é uma posição segura
        for (int i = linha - 1, j = coluna - 1; i >= 0 && j >= 0; i--, j--) {
            if (tabuleiro[i][j] == 'Q') return false;
        }

        //Percorre a diagonal da direita para verificar se é uma posição segura
        for (int i = linha - 1, j = coluna + 1; i >= 0 && j < n; i--, j++) {
            if (tabuleiro[i][j] == 'Q') return false;
        }

        return true; // se nao encontrar nada, retorna como posição segura.
    }
}