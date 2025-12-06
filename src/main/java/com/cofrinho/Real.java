package com.cofrinho;

/**
 * ============================================================================
 * CLASSE REAL - CLASSE FILHA (SUBCLASSE DE MOEDA)
 * ============================================================================
 * 
 * Esta classe representa a moeda brasileira (Real) no sistema.
 * 
 * CONCEITOS DE POO APLICADOS:
 * 
 * 1) HERANÇA:
 *    - A palavra-chave 'extends' indica que Real HERDA de Moeda.
 *    - Real herda o atributo 'valor' e o construtor da classe mãe.
 *    - Isso evita reescrever código que já existe na superclasse.
 * 
 * 2) POLIMORFISMO:
 *    - Real IMPLEMENTA (sobrescreve) os métodos abstratos info() e converter().
 *    - A anotação @Override indica que estamos sobrescrevendo um método
 *      da classe mãe, fornecendo comportamento específico para o Real.
 *    - Quando uma variável do tipo Moeda aponta para um objeto Real,
 *      os métodos desta classe serão executados (polimorfismo dinâmico).
 */
public class Real extends Moeda {

    /**
     * Construtor da classe Real.
     * Recebe o valor e repassa para o construtor da classe mãe (Moeda)
     * através da chamada super(valor).
     * 
     * @param valor quantidade em Reais (ex: 10.50 representa R$ 10,50)
     */
    public Real(double valor) {
        // Chama o construtor da classe mãe (Moeda) para inicializar o atributo 'valor'
        super(valor);
    }

    /**
     * IMPLEMENTAÇÃO POLIMÓRFICA do método info().
     * 
     * Exibe as informações da moeda Real no formato brasileiro.
     * Este método sobrescreve o método abstrato da classe Moeda,
     * fornecendo a implementação específica para o Real.
     * 
     * Formato de saída: "Real: R$ X.XX"
     */
    @Override
    public void info() {
        // Exibe o valor formatado com 2 casas decimais e o símbolo R$
        System.out.printf("Real: R$ %.2f\n", valor);
    }

    /**
     * IMPLEMENTAÇÃO POLIMÓRFICA do método converter().
     * 
     * Como o Real já é a moeda base do sistema (não precisa conversão),
     * este método simplesmente retorna o próprio valor.
     * 
     * Lógica: 1 Real = 1 Real (sem multiplicação por taxa de câmbio)
     * 
     * @return o próprio valor, pois já está em Reais
     */
    @Override
    public double converter() {
        // Não há conversão necessária, retorna o valor original
        return valor;
    }
    
    /**
     * Sobrescreve o método toString() para facilitar a exibição da moeda
     * em mensagens e na interface gráfica.
     * 
     * @return representação textual da moeda no formato "Real (R$ X.XX)"
     */
    @Override
    public String toString() {
        return "Real (R$ " + String.format("%.2f", valor) + ")";
    }
}
