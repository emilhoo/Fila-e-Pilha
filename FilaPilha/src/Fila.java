import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Fila {

    public static void main(String[] args) {
    
        
        Queue<String> fila = new LinkedList<>();
        fila.add("a");
        fila.add("b");
        fila.add("c");
        fila.add("d");
        
        System.out.println("Fila Original: " + fila);

        Stack<String> pilhaAuxiliar = new Stack<>();
        
        while (!fila.isEmpty()) {
            pilhaAuxiliar.push(fila.poll());
        }
        
        while (!pilhaAuxiliar.isEmpty()) {
            fila.add(pilhaAuxiliar.pop());
        }

        System.out.println("Fila invertida: " + fila);
    }
}