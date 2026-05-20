public class Main {
    public static void main(String[] args) {
        Arvore arvore = new Arvore();

        int[] valores = {5, 3, 8, 1, 4, 7, 9, 2, 6};
        for (int v : valores) {
            arvore.inserir(v);
        }

        System.out.println("=== Travessias em Profundidade (DFS) ===");

        System.out.print("Pré-ordem  (Raiz -> Esq -> Dir): ");
        arvore.preOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Em-ordem   (Esq -> Raiz -> Dir): ");
        arvore.emOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Pós-ordem  (Esq -> Dir -> Raiz): ");
        arvore.posOrdem(arvore.raiz);
        System.out.println();

        System.out.println("\n=== Busca na Árvore ===");

        int[] buscas = {7, 42};
        for (int alvo : buscas) {
            No resultado = arvore.buscar(alvo);
            if (resultado != null) {
                System.out.println("Valor " + alvo + " encontrado na árvore.");
            } else {
                System.out.println("Valor " + alvo + " NÃO encontrado na árvore.");
            }
        }
    }
}
