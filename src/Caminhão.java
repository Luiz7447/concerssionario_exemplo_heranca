/**
 * Classe herdeira para gerar um objeto do tipo Caminhão
 * @author Luiz Felipe de Oliveira
 * @since Classe criada em 19/09/2024
 */
public class Caminhão extends Veiculo{
    String tipoCarroceria;
    int nEixos;
    int qtdPneus;
    boolean refrigerado;
    
    public Caminhão(String marca, String modelo, int ano, float preço, String tipoCarroceria, int nEixos, int qtdPneus, boolean refrigerado){
        super(marca, modelo, ano, preço);
        this.tipoCarroceria = tipoCarroceria;
        this.nEixos = nEixos;
        this.qtdPneus = qtdPneus;
        this.refrigerado = refrigerado;
    }
    
    
    //Método comum para exibir os dados do objeto Caminhão
    public void exibirDadosCaminhão(){
        super.exibirDadosVeiculo();
        System.out.println("Tipo de Carroceria: " + tipoCarroceria);
        System.out.println("Número de Eixo: " + nEixos);
        System.out.println("Quantidade de Pneus: " + qtdPneus);
        System.out.println("Refrigerador: " + (refrigerado?"Sim":"Não"));
    }
}//fim da classe
