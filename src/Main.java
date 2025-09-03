public class Main {
    public static void main(String[] args) {
        // Verifica se a classe Carro tem a anotação @Tabela
        if (Carro.class.isAnnotationPresent(Tabela.class)) {
            // Recupera a anotação
            Tabela tabela = Carro.class.getAnnotation(Tabela.class);

            // Imprime o valor da anotação
            System.out.println("Nome da tabela: " + tabela.value());
        } else {
            System.out.println("A classe Carro não possui a anotação @Tabela.");
        }
    }
}
