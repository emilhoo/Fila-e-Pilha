import java.util.Stack;

public class VerificarPalindromo {

    public static void main(String[] args) {
                
        String texto = "cabeça";
        System.out.println(texto);

        String normalizado = texto.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        Stack<Character> pilha = new Stack<>();
        
        for (int i = 0; i < normalizado.length(); i++) {
            pilha.push(normalizado.charAt(i));
        }

        boolean ehPalindromo = true;
        
        for (int i = 0; i < normalizado.length(); i++) {
            if (normalizado.charAt(i) != pilha.pop()) {
                ehPalindromo = false;
                break; 
            }
        }

        if (ehPalindromo) {
            System.out.println("É um palíndromo.");
        } else {
            System.out.println("Não é um palíndromo.");
        }
    }
}