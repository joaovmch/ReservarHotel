import java.util.ArrayList;
import java.util.List;

public class Reserva {

    // Hóspede associado à reserva
    private Hospede hospede;

    // Quarto reservado
    private Quarto quarto;

    // Datas de entrada e saída (String pq tu decidiu assim lá no projeto)
    private String dataEntrada;
    private String dataSaida;

    // Lista de serviços extras adicionados na reserva
    private List<Servico> servicos;

    // Construtor que valida tudo antes de criar uma reserva
    public Reserva(Hospede hospede, Quarto quarto, String dataEntrada, String dataSaida)
            throws ReservaInvalidaException {

        // Verificação se o hóspede é válido (não pode ser null)
        if (hospede == null) {
            throw new ReservaInvalidaException("Hóspede inválido.");
        }

        // Verificação se o quarto é válido
        if (quarto == null) {
            throw new ReservaInvalidaException("Quarto inválido.");
        }

        // Checando se a data de entrada foi preenchida
        if (dataEntrada == null || dataEntrada.trim().isEmpty()) {
            throw new ReservaInvalidaException("Data de entrada inválida.");
        }

        // Checando se a data de saída foi preenchida
        if (dataSaida == null || dataSaida.trim().isEmpty()) {
            throw new ReservaInvalidaException("Data de saída inválida.");
        }

        // Aqui daria pra validar formato ou lógica das datas, mas tu preferiu manter simples
        this.hospede = hospede;
        this.quarto = quarto;
        this.dataEntrada = dataEntrada.trim();
        this.dataSaida = dataSaida.trim();

        // Criando a lista que vai armazenar os serviços adicionados
        this.servicos = new ArrayList<>();
    }

    // GETTERS E SETTERS ↓

    public Hospede getHospede() {
        return hospede;
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }

    public Quarto getQuarto() {
        return quarto;
    }

    public void setQuarto(Quarto quarto) {
        this.quarto = quarto;
    }

    public String getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(String dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public String getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(String dataSaida) {
        this.dataSaida = dataSaida;
    }

    // Adiciona um serviço caso ele não seja null
    public void adicionarServico(Servico s) {
        if (s != null) servicos.add(s);
    }

    // Retorna a lista de serviços
    public List<Servico> getServicos() {
        return servicos;
    }

    // Soma todos os valores dos serviços adicionados
    public double calcularTotalServicos() {
        double total = 0.0;
        for (Servico s : servicos) {
            total += s.getValor();
        }
        return total;
    }

    // toString que monta uma representação bonitinha da reserva
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Reserva de: ").append(hospede.getNome())
                .append(" | Quarto: ").append(quarto.getQuarto())
                .append(" (").append(quarto.getTipoQuartoDescricao()).append(")")
                .append(" | Entrada: ").append(dataEntrada)
                .append(" | Saída: ").append(dataSaida);

        // Mostra os serviços caso existam
        if (!servicos.isEmpty()) {
            sb.append("\n  Serviços:");
            for (int i = 0; i < servicos.size(); i++) {
                sb.append("\n    ").append(i).append(" - ").append(servicos.get(i).toString());
            }
            sb.append("\n  Total serviços: R$ ")
                    .append(String.format("%.2f", calcularTotalServicos()));
        } else {
            sb.append("\n  (Sem serviços)");
        }

        return sb.toString();
    }
}
