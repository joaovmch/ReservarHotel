public class Pagamento {

    // Valor total do pagamento (pode ser do quarto + serviços, depende do sistema)
    private double valor;

    // Reserva associada a esse pagamento
    private Reserva reserva;

    // Forma de pagamento representada por um número:
    // 1 = PIX | 2 = Cartão de Crédito | 3 = Débito | 4 = Dinheiro
    private int formapagamento;

    // Construtor: cria o pagamento já dizendo valor, reserva associada e forma usada
    public Pagamento(double valor, Reserva reserva, int formapagamento) {
        this.valor = valor;
        this.reserva = reserva;
        this.formapagamento = formapagamento;
    }

    // Getter do valor pago
    public double getValor() {
        return valor;
    }

    // Setter do valor pago
    public void setValor(double valor) {
        this.valor = valor;
    }

    // Getter da reserva que está sendo paga
    public Reserva getReserva() {
        return reserva;
    }

    // Setter para trocar a reserva se necessário
    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    // Getter do código da forma de pagamento (1,2,3,4...)
    public int getFormapagamento() {
        return formapagamento;
    }

    // Método que traduz o código numérico para uma descrição textual
    public String getFormaPagamentoDescricao() {
        switch (formapagamento) {
            case 1:
                return "PIX";
            case 2:
                return "Cartão de Crédito";
            case 3:
                return "Cartão de Débito";
            case 4:
                return "Dinheiro";
            default:
                return "Indefinido";
        }
    }

    // Setter da forma de pagamento
    public void setFormapagamento(int formapagamento) {
        this.formapagamento = formapagamento;
    }

    // toString mostrando informações do pagamento
    @Override
    public String toString() {
        return "Pagamento: R$ " + String.format("%.2f", valor) +
                " | Forma: " + getFormaPagamentoDescricao() +
                " | Reserva de: " + (reserva != null ? reserva.getHospede().getNome() : "N/A");
    }
}
