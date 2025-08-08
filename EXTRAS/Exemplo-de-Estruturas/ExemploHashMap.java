import java.util.HashMap;
import java.util.Map;

public class ExemploHashMap {
    public static void main(String[] args) {
        Map<String, Integer> idades = new HashMap<>();

        // Adicionando elementos
        idades.put("Ana", 25);
        idades.put("João", 30);
        idades.put("Carlos", 22);

        // Acessando um valor
        System.out.println("Idade do João: " + idades.get("João"));

        // Verificando se uma chave existe
        if (idades.containsKey("Ana")) {
            System.out.println("Ana está no mapa.");
        }

        // Iterando sobre as chaves
        for (String nome : idades.keySet()) {
            System.out.println(nome + " tem " + idades.get(nome) + " anos.");
        }
    }
}
