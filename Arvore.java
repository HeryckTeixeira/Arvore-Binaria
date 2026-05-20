import java.util.LinkedList;
import java.util.Queue;

public class Arvore {
    No raiz;

    public Arvore() {
        this.raiz = null;
    }

    public void inserir(int valor) {
        No novo = new No(valor);

        if (raiz == null) {
            raiz = novo;
            return;
        }

        Queue<No> fila = new LinkedList<>();
        fila.add(raiz);

        while (!fila.isEmpty()) {
            No atual = fila.poll();

            if (atual.esquerdo == null) {
                atual.esquerdo = novo;
                return;
            } else {
                fila.add(atual.esquerdo);
            }

            if (atual.direito == null) {
                atual.direito = novo;
                return;
            } else {
                fila.add(atual.direito);
            }
        }
    }

    public void preOrdem(No no) {
        if (no == null) return;
        System.out.print(no.valor + " ");
        preOrdem(no.esquerdo);
        preOrdem(no.direito);
    }

    public void emOrdem(No no) {
        if (no == null) return;
        emOrdem(no.esquerdo);
        System.out.print(no.valor + " ");
        emOrdem(no.direito);
    }

    public void posOrdem(No no) {
        if (no == null) return;
        posOrdem(no.esquerdo);
        posOrdem(no.direito);
        System.out.print(no.valor + " ");
    }

    public No buscar(int valor) {
        if (raiz == null) return null;

        Queue<No> fila = new LinkedList<>();
        fila.add(raiz);

        while (!fila.isEmpty()) {
            No atual = fila.poll();

            if (atual.valor == valor) {
                return atual;
            }

            if (atual.esquerdo != null) fila.add(atual.esquerdo);
            if (atual.direito != null) fila.add(atual.direito);
        }

        return null;
    }
}
