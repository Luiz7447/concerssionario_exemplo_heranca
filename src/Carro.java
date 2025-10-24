/**
 * Classe herdeira para gerar um objeto do tipo Carro
 * @author Luiz Felipe de Oliveira
 * @since Classe criada em 19/09/2024
 */
public class Carro extends Veiculo{
    float potencia;
    int volumePM;
    int numPass;
    
    //Construtor do objeto Carro
    public Carro(String marca, String modelo, int ano, float preço, float potencia, int volumePM, int numPass){
        super(marca, modelo, ano, preço);
        this.potencia = potencia;
        this.volumePM = volumePM;
        this.numPass = numPass;
    }
    
    //Método comum para exibir os dados do objeto Carro
    public void exibirDadosCarro(){
        super.exibirDadosVeiculo();
        System.out.println("Potencia: " + potencia);
        System.out.println("Volume do porta malas: " + volumePM);
        System.out.println("Número de Passageiros: " + numPass);
    }
}//fim da classe
