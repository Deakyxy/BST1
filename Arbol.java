import java.util.List;
import java.util.ArrayList;

class Arbol {

    // Contar BST posibles con memoización
    public int contarArboles(int n) {
        int[] memo = new int[n + 1];
        return contarRecursivo(n, memo);
    }

    private int contarRecursivo(int n, int[] memo) {
        if (n <= 1) return 1;
        if (memo[n] != 0) return memo[n];

        int total = 0;
        for (int root = 1; root <= n; root++) {
            int left = contarRecursivo(root - 1, memo);
            int right = contarRecursivo(n - root, memo);
            total += left * right;
        }

        memo[n] = total;
        return total;
    }

    // Generar todos los BST posibles (opcional)
    public List<Nodo> generarArboles(int start, int end) {
        List<Nodo> lista = new ArrayList<>();
        if (start > end) {
            lista.add(null);
            return lista;
        }
        for (int i = start; i <= end; i++) {
            List<Nodo> izquierdos = generarArboles(start, i - 1);
            List<Nodo> derechos = generarArboles(i + 1, end);
            for (Nodo izq : izquierdos) {
                for (Nodo der : derechos) {
                    Nodo root = new Nodo(i);
                    root.izquierdo = izq;
                    root.derecho = der;
                    lista.add(root);
                }
            }
        }
        return lista;
    }

    // Imprimir árbol en inorden
    public void imprimirInorden(Nodo nodo) {
        if (nodo != null) {
            imprimirInorden(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            imprimirInorden(nodo.derecho);
        }
    }
}
