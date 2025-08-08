// Define que a classe está no pacote LeetCode (a pasta deve se chamar LeetCode)
package LeetCode;

// Classe que implementa uma solução simples (e menos eficiente) para o problema TwoSum
class TwoSumLazy { // Lazy Solution: abordagem com dois loops

    // Método que encontra dois números em um array cuja soma seja igual ao target
    public int[] TwoSumLazy(int[] nums, int target) {
        // Primeiro loop percorre o array do início ao fim
        for (int i = 0; i < nums.length; i++) {

            // Segundo loop começa do elemento seguinte a 'i' para evitar pares repetidos
            for (int j = i + 1; j < nums.length; j++) {

                // Verifica se a soma dos dois elementos é igual ao alvo
                if (nums[i] + nums[j] == target) {

                    // Retorna os índices dos dois elementos encontrados
                    return new int[] { i, j };
                }
            }
        }

        // ⚠️ CUIDADO: Aqui ele retorna o próprio array original se não encontrar o par.
        // Isso pode causar confusão. O ideal seria retornar null ou lançar uma exceção.
        return nums;
    }

    // Método principal para testar o funcionamento da função TwoSumLazy
    public static void main(String[] args) {

        // Cria uma instância da classe TwoSumLazy
        TwoSumLazy ts = new TwoSumLazy();

        // Define um array de números de exemplo
        int[] nums = { 2, 7, 11, 15 };

        // Define o valor alvo (target) que a soma de dois números deve atingir
        int target = 9;

        // Chama o método e guarda o resultado (índices dos números que somam o target)
        int[] resultado = ts.TwoSumLazy(nums, target);

        // Verifica se o resultado não é nulo
        if (resultado != null) {
            // Imprime os índices encontrados
            System.out.println("Índices encontrados: " + resultado[0] + " e " + resultado[1]);
        } else {
            // Caso não tenha encontrado uma combinação
            System.out.println("Nenhuma combinação encontrada.");
        }
    }
}
