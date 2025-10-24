/**
 * Classe para ...
 * @author Luiz Felipe de Oliveira
 * @since Classe criada em 19/09/2024
 */
public class Concerssionária {
    public static void main(String[] args) {
        Carro carro = new Carro("Volksvagen", "Fusca", 1959, 20000, 1.6f, 310, 4);
        Caminhão caminhao = new Caminhão("Volksvagen", "Fusca", 1959, 887000, "Variavel", 3, 6, true);
        carro.exibirDadosCarro();
        caminhao.exibirDadosCaminhão();
    }//fim do main
}//fim da classe
