// Define que a classe pertence ao pacote LeetCode (opcional, mas exige estar na pasta LeetCode)
package LeetCode;

import java.util.HashMap;
import java.util.Map;

// Classe principal que implementa a solução do problema
public class TwoSum {

    // Método que encontra dois números em um array cuja soma é igual ao target
    public int[] twoSum(int[] nums, int target) {
        // Cria um HashMap para armazenar os valores que precisamos encontrar
        // A chave será o número que falta para atingir o target, e o valor será o índice
        Map<Integer, Integer> map = new HashMap<>();

        // Itera sobre o array nums
        for (int i = 0; i < nums.length; i++) {
            // Verifica se o número atual (nums[i]) já foi armazenado como chave no mapa
            if (map.containsKey(nums[i])) {
                // Se sim, encontramos os dois índices cujos valores somam o target
                // Retornamos os índices: o que estava no mapa e o índice atual
                return new int[]{map.get(nums[i]), i};
            }

            // Caso contrário, calcula o número que falta para atingir o target
            // e o associa ao índice atual
            map.put(target - nums[i], i);
        }

        // Se não encontrar nenhuma combinação, retorna null
        return null;
    }

    // Método main para testar a função twoSum
    public static void main(String[] args) {
        // Cria uma instância da classe TwoSum
        TwoSum ts = new TwoSum();

        // Define um array de números de exemplo
        int[] nums = {2, 7, 11, 15};

        // Define o valor alvo (target) para a soma
        int target = 9;

        // Chama o método twoSum e armazena o resultado
        int[] resultado = ts.twoSum(nums, target);

        // Verifica se encontrou um par de índices
        if (resultado != null) {
            System.out.println("Índices encontrados: " + resultado[0] + " e " + resultado[1]);
        } else {
            System.out.println("Nenhuma combinação encontrada.");
        }
    }
}
