package com.cofrinho;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 * CLASSE COFRINHO - GERENCIADOR DE MOEDAS
 * ============================================================================
 * 
 * Esta classe representa um cofrinho digital que armazena diferentes tipos
 * de moedas (Real, Dolar, Euro) e realiza operações sobre elas.
 * 
 * CONCEITOS DE POO APLICADOS:
 * 
 * 1) POLIMORFISMO (CONCEITO PRINCIPAL):
 *    - O atributo 'colecaoDeMoedas' é do tipo List<Moeda>, ou seja,
 *      uma lista que armazena referências do tipo Moeda (classe mãe).
 *    - Porém, dentro desta lista podemos guardar objetos Real, Dolar e Euro
 *      (classes filhas), pois todas são subtipos de Moeda.
 *    - Isso é POLIMORFISMO: uma variável do tipo da classe mãe pode
 *      referenciar objetos de qualquer classe filha.
 *    - Quando chamamos métodos como info() ou converter() em objetos
 *      da lista, o Java automaticamente executa a versão correta do
 *      método baseado no tipo real do objeto (Real, Dolar ou Euro).
 * 
 * 2) ENCAPSULAMENTO:
 *    - O atributo 'colecaoDeMoedas' é private, protegendo os dados internos.
 *    - O acesso à coleção só é possível através dos métodos públicos
 *      (adicionar, remover, listagemMoedas, totalConvertido).
 */
class Cofrinho {
    
    /**
     * Coleção que armazena todas as moedas guardadas no cofrinho.
     * 
     * POLIMORFISMO EM AÇÃO:
     * - Tipo declarado: List<Moeda> (classe mãe)
     * - Tipos armazenados: Real, Dolar, Euro (classes filhas)
     * - Isso permite tratar todas as moedas de forma unificada,
     *   sem precisar criar listas separadas para cada tipo.
     */
    private List<Moeda> colecaoDeMoedas;

    /**
     * Construtor da classe Cofrinho.
     * Inicializa a coleção de moedas como uma lista vazia.
     * Quando o cofrinho é criado, ele começa sem nenhuma moeda.
     */
    public Cofrinho() {
        // Cria uma nova ArrayList vazia para armazenar as moedas
        this.colecaoDeMoedas = new ArrayList<>();
    }

    /**
     * Adiciona uma moeda ao cofrinho.
     * 
     * POLIMORFISMO EM AÇÃO:
     * - O parâmetro é do tipo Moeda (classe mãe).
     * - Mas podemos passar objetos Real, Dolar ou Euro (classes filhas).
     * - Exemplo: adicionar(new Real(10.0)) funciona perfeitamente,
     *   pois Real é um subtipo de Moeda.
     * 
     * @param moeda objeto do tipo Moeda (ou suas subclasses) a ser adicionado
     */
    public void adicionar(Moeda moeda) {
        // Adiciona a moeda na coleção (ArrayList)
        this.colecaoDeMoedas.add(moeda);
    }

    /**
     * Remove uma moeda específica do cofrinho.
     * 
     * Busca a primeira ocorrência da moeda na coleção e a remove.
     * A comparação é feita pelo método equals() (compara tipo e valor).
     * 
     * @param moeda objeto a ser removido
     * @return true se a moeda foi encontrada e removida, false caso contrário
     */
    public boolean remover(Moeda moeda) {
        // Tenta remover a moeda da lista e retorna true se conseguiu
        return this.colecaoDeMoedas.remove(moeda);
    }
    
    /**
     * Lista todas as moedas armazenadas no cofrinho.
     * Exibe as informações de cada moeda no console.
     * 
     * POLIMORFISMO EM AÇÃO (EXEMPLO IMPORTANTE):
     * - No laço for, a variável 'moeda' é do tipo Moeda (classe mãe).
     * - Porém, em cada iteração, ela pode estar referenciando um objeto
     *   Real, Dolar ou Euro (classes filhas).
     * - Quando chamamos moeda.info(), o Java executa automaticamente
     *   a versão correta do método baseado no tipo real do objeto:
     *   * Se for Real, executa Real.info() -> exibe "Real: R$ X.XX"
     *   * Se for Dolar, executa Dolar.info() -> exibe "Dólar: US$ X.XX"
     *   * Se for Euro, executa Euro.info() -> exibe "Euro: € X.XX"
     * - Isso é polimorfismo dinâmico (resolvido em tempo de execução).
     */
    public void listagemMoedas() {
        // Verifica se o cofrinho está vazio
        if (colecaoDeMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio! Não há moedas guardadas.");
            return;
        }
        
        System.out.println("--- MOEDAS NO COFRINHO ---");
        
        // Percorre todas as moedas e chama o método info() de cada uma
        // POLIMORFISMO: cada moeda executa sua própria versão de info()
        for (Moeda moeda : colecaoDeMoedas) {
            moeda.info(); // Chamada polimórfica
        }
        
        System.out.println("--------------------------");
    }

    /**
     * Calcula o valor total de todas as moedas convertidas para Reais.
     * 
     * POLIMORFISMO EM AÇÃO (EXEMPLO IMPORTANTE):
     * - Percorremos a lista de moedas e chamamos moeda.converter() para cada uma.
     * - Mesmo que a variável seja do tipo Moeda (classe mãe), o Java
     *   executa o método converter() correto baseado no tipo real:
     *   * Real.converter() -> retorna o próprio valor (sem conversão)
     *   * Dolar.converter() -> multiplica por 5.00 (taxa do dólar)
     *   * Euro.converter() -> multiplica por 6.00 (taxa do euro)
     * - Não precisamos usar if/else para verificar o tipo de cada moeda,
     *   o polimorfismo faz isso automaticamente!
     * - Isso torna o código mais limpo, flexível e fácil de manter.
     * 
     * @return soma de todas as moedas convertidas para Reais (R$)
     */
    public double totalConvertido() {
        // Variável acumuladora para somar os valores convertidos
        double total = 0;
        
        // Se o cofrinho estiver vazio, retorna 0
        if (colecaoDeMoedas.isEmpty()) {
            return 0;
        }

        // Percorre todas as moedas e soma os valores convertidos
        // POLIMORFISMO: cada moeda usa sua própria lógica de conversão
        for (Moeda moeda : colecaoDeMoedas) {
            total += moeda.converter(); // Chamada polimórfica
        }

        return total;
    }

    /**
     * Retorna a quantidade total de moedas armazenadas no cofrinho.
     * 
     * @return número de moedas na coleção
     */
    public int getQuantidade() {
        return colecaoDeMoedas.size();
    }

    /**
     * Retorna a moeda localizada em uma posição específica da lista.
     * 
     * @param index posição da moeda na lista (começa em 0)
     * @return objeto Moeda na posição especificada
     * @throws IndexOutOfBoundsException se o índice for inválido
     */
    public Moeda getMoedaAt(int index) {
        return colecaoDeMoedas.get(index);
    }

    /**
     * Remove a moeda em uma posição específica da lista.
     * Usado pela interface gráfica para remover moedas selecionadas.
     * 
     * @param index posição da moeda a ser removida
     * @return true se a remoção foi bem-sucedida, false se o índice for inválido
     */
    public boolean removerPorIndice(int index) {
        // Valida se o índice está dentro dos limites da lista
        if (index < 0 || index >= colecaoDeMoedas.size()) return false;
        // Remove a moeda na posição especificada
        colecaoDeMoedas.remove(index);
        return true;
    }
}
