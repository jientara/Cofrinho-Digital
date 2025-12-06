package com.cofrinho;

/**
 * ============================================================================
 * CLASSE ABSTRATA MOEDA - CLASSE MÃE (SUPERCLASSE)
 * ============================================================================
 * 
 * Esta classe representa o conceito genérico de uma moeda no sistema.
 * Por ser abstrata, ela NÃO pode ser instanciada diretamente, servindo apenas
 * como modelo (template) para as classes filhas.
 * 
 * CONCEITOS DE POO APLICADOS:
 * 
 * 1) HERANÇA:
 *    - Esta é a classe mãe (superclasse) de Real, Dolar e Euro.
 *    - As classes filhas herdam o atributo 'valor' e devem implementar
 *      os métodos abstratos info() e converter().
 *    - Isso evita duplicação de código, pois o atributo 'valor' é comum
 *      a todas as moedas.
 * 
 * 2) POLIMORFISMO:
 *    - Os métodos info() e converter() são declarados como abstratos,
 *      forçando cada classe filha a fornecer sua própria implementação.
 *    - Isso permite que o programa trate diferentes tipos de moedas
 *      de forma unificada: uma variável do tipo Moeda pode referenciar
 *      objetos Real, Dolar ou Euro, e o método correto será chamado
 *      em tempo de execução (polimorfismo dinâmico).
 * 
 * 3) ENCAPSULAMENTO:
 *    - O atributo 'valor' é protected, permitindo acesso direto apenas
 *      pelas classes filhas, mantendo a segurança dos dados.
 */
public abstract class Moeda {

    /**
     * Atributo que armazena o valor numérico da moeda.
     * É protected para que as classes filhas (Real, Dolar, Euro) possam
     * acessá-lo diretamente, mas outras classes não.
     * Exemplo: se valor = 10.50, significa 10,50 unidades daquela moeda.
     */
    protected double valor;

    /**
     * Construtor da classe Moeda.
     * Recebe o valor da moeda e o armazena no atributo 'valor'.
     * Este construtor será chamado pelas classes filhas através do super().
     * 
     * @param valor quantidade da moeda (ex: 2.5 representa 2,50 unidades)
     */
    public Moeda(double valor) {
        // Atribui o valor recebido ao atributo da classe
        this.valor = valor;
    }

    /**
     * MÉTODO ABSTRATO - info()
     * 
     * Exibe as informações da moeda no console.
     * Por ser abstrato, cada classe filha DEVE implementar este método
     * com seu próprio formato de exibição.
     * 
     * POLIMORFISMO EM AÇÃO:
     * - Real exibirá: "Real: R$ X.XX"
     * - Dolar exibirá: "Dólar: US$ X.XX"
     * - Euro exibirá: "Euro: € X.XX"
     * 
     * Quando chamamos moeda.info() em uma variável do tipo Moeda,
     * o Java automaticamente executa a versão correta do método
     * baseado no tipo real do objeto (polimorfismo dinâmico).
     */
    public abstract void info();

    /**
     * MÉTODO ABSTRATO - converter()
     * 
     * Converte o valor da moeda para Reais (moeda base do sistema).
     * Cada classe filha implementa sua própria lógica de conversão:
     * - Real: retorna o próprio valor (já está em Reais)
     * - Dolar: multiplica pela taxa de câmbio do dólar
     * - Euro: multiplica pela taxa de câmbio do euro
     * 
     * POLIMORFISMO EM AÇÃO:
     * Este método permite que o Cofrinho calcule o total convertido
     * sem precisar saber qual tipo específico de moeda está processando.
     * O método correto será chamado automaticamente em tempo de execução.
     * 
     * @return valor da moeda convertido para Reais (R$)
     */
    public abstract double converter();

    /**
     * Método getter para acessar o valor da moeda.
     * Retorna o valor na unidade original da moeda (sem conversão).
     * 
     * @return valor numérico da moeda
     */
    public double getValor() {
        return valor;
    }
}
