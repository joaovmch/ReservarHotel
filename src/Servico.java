public class Servico {

    // Código que representa o tipo do serviço:
    // 1 = Lavanderia, 2 = Alimentação, 3 = Transfer, 4 = Frigobar, 5 = Spa...
    private int tipoServico;

    // Valor monetário do serviço
    private double valor;

    // Construtor: cria um serviço já informando o tipo e o valor
    public Servico(int tipoServico, double valor) {
        this.tipoServico = tipoServico;
        this.valor = valor;
    }

    // Getter do código do serviço (1,2,3...)
    public int getTipoServico() {
        return tipoServico;
    }

    // Retorna o nome do serviço baseado no número selecionado
    public String getNomeServico() {
        switch (tipoServico) {
            case 1:
                return "Lavanderia";
            case 2:
                return "Alimentação";
            case 3:
                return "Transfer";
            case 4:
                return "Frigobar";
            case 5:
                return "Spa";
            default:
                return "Serviço desconhecido";
        }
    }

    // Setter do tipo de serviço
    public void setTipoServico(int tipoServico) {
        this.tipoServico = tipoServico;
    }

    // Getter do valor do serviço
    public double getValor() {
        return valor;
    }

    // Setter do valor
    public void setValor(double valor) {
        this.valor = valor;
    }

    // toString exibindo nome e valor formatado
    @Override
    public String toString() {
        return "Serviço: " + getNomeServico() + " | Valor: R$ " + String.format("%.2f", valor);
    }
}
