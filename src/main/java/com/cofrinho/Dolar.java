package com.cofrinho;

/**
 * ============================================================================
 * CLASSE DOLAR - CLASSE FILHA (SUBCLASSE DE MOEDA)
 * ============================================================================
 * 
 * Esta classe representa a moeda americana (Dólar) no sistema.
 * 
 * CONCEITOS DE POO APLICADOS:
 * 
 * 1) HERANÇA:
 *    - Dolar HERDA de Moeda (extends Moeda).
 *    - Herda o atributo 'valor' e pode usá-lo diretamente.
 *    - Reutiliza o construtor da classe mãe através do super().
 * 
 * 2) POLIMORFISMO:
 *    - Implementa os métodos abstratos info() e converter() de forma
 *      específica para o Dólar.
 *    - O método converter() aplica a taxa de câmbio para transformar
 *      dólares em reais.
 *    - Uma variável do tipo Moeda pode referenciar um objeto Dolar,
 *      e o método correto será executado em tempo de execução.
 */
public class Dolar extends Moeda {

    /**
     * Taxa de câmbio fixa usada para converter Dólar para Real.
     * Valor didático: 1 Dólar = 5.00 Reais
     * 
     * É uma constante (final) e estática (static), ou seja, é compartilhada
     * por todas as instâncias da classe Dolar e não pode ser alterada.
     */
    private static final double VALOR_CAMBIO_REAL = 5.00;

    /**
     * Construtor da classe Dolar.
     * Recebe o valor em dólares e repassa para a classe mãe.
     * 
     * @param valor quantidade em Dólares (ex: 10.00 representa US$ 10,00)
     */
    public Dolar(double valor) {
        // Chama o construtor da superclasse (Moeda) para inicializar o atributo 'valor'
        super(valor);
    }

    /**
     * IMPLEMENTAÇÃO POLIMÓRFICA do método info().
     * 
     * Exibe as informações da moeda Dólar no formato americano.
     * Sobrescreve o método abstrato da classe Moeda.
     * 
     * Formato de saída: "Dólar: US$ X.XX"
     */
    @Override
    public void info() {
        // Exibe o valor com o símbolo US$ e 2 casas decimais
        System.out.printf("Dólar: US$ %.2f\n", valor);
    }

    /**
     * IMPLEMENTAÇÃO POLIMÓRFICA do método converter().
     * 
     * Converte o valor de Dólar para Real usando a taxa de câmbio.
     * Este método sobrescreve o método abstrato da classe Moeda,
     * fornecendo a lógica específica de conversão do Dólar.
     * 
     * Lógica: valorEmReais = valorEmDolar * taxaDeCambio
     * Exemplo: US$ 10.00 * 5.00 = R$ 50.00
     * 
     * @return valor convertido para Reais (R$)
     */
    @Override
    public double converter() {
        // Multiplica o valor em dólares pela taxa de câmbio para obter o valor em reais
        return valor * VALOR_CAMBIO_REAL;
    }
    
    /**
     * Sobrescreve toString() para representação textual da moeda.
     * Usado na interface gráfica e em mensagens do sistema.
     * 
     * @return texto no formato "Dólar (US$ X.XX)"
     */
    @Override
    public String toString() {
        return "Dólar (US$ " + String.format("%.2f", valor) + ")";
    }
}
