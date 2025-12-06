package com.cofrinho;

/**
 * ============================================================================
 * CLASSE EURO - CLASSE FILHA (SUBCLASSE DE MOEDA)
 * ============================================================================
 * 
 * Esta classe representa a moeda europeia (Euro) no sistema.
 * 
 * CONCEITOS DE POO APLICADOS:
 * 
 * 1) HERANÇA:
 *    - Euro HERDA de Moeda (extends Moeda).
 *    - Aproveita o atributo 'valor' e a estrutura da classe mãe.
 *    - Não precisa redeclarar o atributo 'valor', pois já foi herdado.
 * 
 * 2) POLIMORFISMO:
 *    - Fornece implementações específicas dos métodos abstratos
 *      info() e converter().
 *    - O método converter() usa a taxa de câmbio do Euro para
 *      transformar euros em reais.
 *    - Permite que objetos Euro sejam tratados como objetos Moeda,
 *      mas mantendo seu comportamento específico.
 */
public class Euro extends Moeda {

    /**
     * Taxa de câmbio fixa para converter Euro para Real.
     * Valor didático: 1 Euro = 6.00 Reais
     * 
     * Constante estática (static final) compartilhada por todas as
     * instâncias de Euro e que não pode ser modificada.
     */
    private static final double VALOR_CAMBIO_REAL = 6.00;

    /**
     * Construtor da classe Euro.
     * Inicializa o valor em euros chamando o construtor da superclasse.
     * 
     * @param valor quantidade em Euros (ex: 10.00 representa € 10,00)
     */
    public Euro(double valor) {
        // Invoca o construtor da classe mãe (Moeda) para inicializar o atributo 'valor'
        super(valor);
    }

    /**
     * IMPLEMENTAÇÃO POLIMÓRFICA do método info().
     * 
     * Exibe as informações da moeda Euro no formato europeu.
     * Este método sobrescreve o método abstrato declarado em Moeda.
     * 
     * Formato de saída: "Euro: € X.XX"
     */
    @Override
    public void info() {
        // Mostra o valor com o símbolo € (Euro) e 2 casas decimais
        System.out.printf("Euro: € %.2f\n", valor);
    }

    /**
     * IMPLEMENTAÇÃO POLIMÓRFICA do método converter().
     * 
     * Converte o valor de Euro para Real aplicando a taxa de câmbio.
     * Sobrescreve o método abstrato da classe Moeda com a lógica
     * específica de conversão do Euro.
     * 
     * Lógica: valorEmReais = valorEmEuro * taxaDeCambio
     * Exemplo: € 10.00 * 6.00 = R$ 60.00
     * 
     * @return valor convertido para Reais (R$)
     */
    @Override
    public double converter() {
        // Multiplica o valor em euros pela taxa de câmbio para obter reais
        return valor * VALOR_CAMBIO_REAL;
    }
    
    /**
     * Sobrescreve toString() para gerar representação textual da moeda.
     * Facilita a exibição na interface gráfica e em mensagens.
     * 
     * @return texto no formato "Euro (€ X.XX)"
     */
    @Override
    public String toString() {
        return "Euro (€ " + String.format("%.2f", valor) + ")";
    }
}
