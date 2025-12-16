package lista;

public class ListaEncadeada<T> {
    private No<T> inicio;
    private No<T> fim;
    private int tamanho;

    public ListaEncadeada() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public void adiciona(T elemento) {
        No<T> novo = new No<>(elemento);
        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }
        tamanho++;
    }

    public void adicionaInicio(T elemento) {
        No<T> novo = new No<>(elemento);
        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            novo.setProximo(inicio);
            inicio = novo;
        }
        tamanho++;
    }

    public int tamanho() {
        return tamanho;
    }

    public void percorre() {
        No<T> atual = inicio;
        while (atual != null) {
            System.out.print(atual.getElemento() + " -> ");
            atual = atual.getProximo();
        }
        System.out.println("null");
    }

    public boolean contem(T valor) {
        No<T> atual = inicio;
        while (atual != null) {
            if (atual.getElemento().equals(valor)) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    public void removeInicio() {
        if (inicio == null) return;
        inicio = inicio.getProximo();
        tamanho--;
        if (inicio == null) {
            fim = null;
        }
    }

    public void removeFinal() {
        if (inicio == null) return;
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            No<T> atual = inicio;
            while (atual.getProximo() != fim) {
                atual = atual.getProximo();
            }
            atual.setProximo(null);
            fim = atual;
        }
        tamanho--;
    }

    public void removePosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida!");
        }
        if (posicao == 0) {
            removeInicio();
            return;
        }
        No<T> atual = inicio;
        for (int i = 0; i < posicao - 1; i++) {
            atual = atual.getProximo();
        }
        No<T> removido = atual.getProximo();
        atual.setProximo(removido.getProximo());
        if (removido == fim) {
            fim = atual;
        }
        tamanho--;
    }

    public T getElemento(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida!");
        }
        No<T> atual = inicio;
        for (int i = 0; i < posicao; i++) {
            atual = atual.getProximo();
        }
        return atual.getElemento();
    }

    public int buscaPosicao(T valor) {
        No<T> atual = inicio;
        int indice = 0;
        while (atual != null) {
            if (atual.getElemento().equals(valor)) {
                return indice;
            }
            atual = atual.getProximo();
            indice++;
        }
        return -1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        No<T> atual = inicio;
        while (atual != null) {
            sb.append(atual.getElemento());
            if (atual.getProximo() != null) sb.append(" -> ");
            atual = atual.getProximo();
        }
        return sb.toString();
    }
}
