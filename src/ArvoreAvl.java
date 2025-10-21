public class ArvoreAvl {
    No raiz;

    void inserir(int val) {
        raiz = inserirBal(raiz, val);
    }

    No inserirBal(No no, int val) {
        if (no == null) return new No(val);

        if (val < no.valor)
            no.esquerda = inserirBal(no.esquerda, val);
        else
            no.direita = inserirBal(no.direita, val);

        return no;
    }

    void mostrar(No no, String espaco) {
        if (no != null) {
            mostrar(no.direita, espaco + " ");
            System.out.println(espaco + no.valor);
            mostrar(no.esquerda, espaco + " ");
        }
    }
}
