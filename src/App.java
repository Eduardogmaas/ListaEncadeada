import lista.ListaEncadeada;

public class App {
    public static void main(String[] args) {
        ListaEncadeada<Integer> lista = new ListaEncadeada<>();

        lista.adiciona(1);
        lista.adiciona(5);
        lista.adiciona(2);
        System.out.println("Lista: " + lista);

        lista.adicionaInicio(9);
        System.out.println("Após adicionar no início: " + lista);

        System.out.println("Tamanho: " + lista.tamanho());

        System.out.print("Percorrendo: ");
        lista.percorre();

        System.out.println("Contém 5? " + lista.contem(5));
        System.out.println("Posição do valor 2: " + lista.buscaPosicao(2));
        System.out.println("Elemento na posição 1: " + lista.getElemento(1));

        lista.removeInicio();
        System.out.println("Após remover início: " + lista);

        lista.removeFinal();
        System.out.println("Após remover final: " + lista);

        lista.removePosicao(1);
        System.out.println("Após remover posição 1: " + lista);

        System.out.println("Tamanho final: " + lista.tamanho());
    }
}
