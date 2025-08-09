import java.util.List;
public class Main {
    public static void main(String[] args) {
        Arbol arbol = new Arbol();

        int n=1;

        // Contar BST posibles
        System.out.println("Número de BST posibles con " + n + " nodos: " + arbol.contarArboles(n));

        // Generar e imprimir todos los BST posibles
        List<Nodo> arboles = arbol.generarArboles(1, n);
        System.out.println("Generados " + arboles.size() + " árboles BST posibles con " + n + " nodos.");

    }
}
