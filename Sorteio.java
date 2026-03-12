import java.util.ArrayList;
import java.util.Random;

public class Sorteio {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Luis");
        nomes.add("Joao");
        nomes.add("Moacir");
        nomes.add("Ronaldo");
        nomes.add("Leo");

        Random random = new Random();
        int indiceSorteado = random.nextInt(nomes.size());
        String nomeSorteado = nomes.get(indiceSorteado);
        
        System.out.println("O nome sorteado foi: " + nomeSorteado);
    }
}