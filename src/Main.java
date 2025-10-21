public class Main {
    public static void main(String[] args) {
        int[] valores = {1,2,3,10,4,5,9,7,8,6};

        ArvoreBin bst = new ArvoreBin();
        ArvoreAvl avl = new ArvoreAvl();

        for (int v : valores) {
            bst.inserir(v);
            avl.inserir(v);
        }

        System.out.println("Árvore Binária de Busca (sem balancear):");
        bst.mostrar(bst.raiz, "");

        System.out.println("\nÁrvore AVL (balanceada - forma simples):");
        avl.mostrar(avl.raiz, "");
    }
}
