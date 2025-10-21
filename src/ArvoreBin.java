public class ArvoreBin {
    No raiz;
    void inserir(int val) {
        raiz = inserirRecur(raiz, val);
    }

    No inserirRecur(No atual, int val) {
        if (atual == null) {
            return new No(val);
        }

        if (val < atual.valor) {
            atual.esquerda = inserirRecur(atual.esquerda, val);
        } else if (val > atual.valor) {
            atual.direita = inserirRecur(atual.direita, val);
        }

        return atual;
    }

    void mostrar(No no, String espaco) {
        if (no != null) {
            mostrar(no.direita, espaco + " ");
            System.out.println(espaco + no.valor);
            mostrar(no.esquerda, espaco + " ");
        }
    }
}