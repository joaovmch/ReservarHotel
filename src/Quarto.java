public class Quarto {

    // Número do quarto (ex: 101, 202...)
    private int quarto;

    // Status do quarto:
    // true  = disponível
    // false = ocupado
    private boolean status;

    // Tipo do quarto representado por números:
    // 1 = Solteiro | 2 = Casal | 3 = Suíte | 4 = Luxo
    private int tipoquarto;

    // Construtor: cria o quarto já passando número, status e tipo
    public Quarto(int quarto, boolean status, int tipoquarto) {
        this.quarto = quarto;
        this.status = status;
        this.tipoquarto = tipoquarto;
    }

    // Getter: pega o número do quarto
    public int getQuarto() {
        return quarto;
    }

    // Setter: altera o número do quarto
    public void setQuarto(int quarto) {
        this.quarto = quarto;
    }

    // Getter booleano: retorna se tá ocupado ou não
    public boolean isStatus() {
        return status;
    }

    // Setter: muda o status do quarto
    public void setStatus(boolean status) {
        this.status = status;
    }

    // Getter: retorna o número do tipo do quarto (1,2,3,4...)
    public int getTipoquarto() {
        return tipoquarto;
    }

    // Método que traduz o número do tipo para uma descrição em texto
    public String getTipoQuartoDescricao() {
        switch (tipoquarto) {
            case 1:
                return "Solteiro";
            case 2:
                return "Casal";
            case 3:
                return "Suíte";
            case 4:
                return "Luxo";
            default:
                return "Indefinido";
        }
    }

    // Setter: muda o tipo do quarto
    public void setTipoquarto(int tipoquarto) {
        this.tipoquarto = tipoquarto;
    }

    // Sobrescrita do toString:
    // Mostra algo tipo: "Quarto 101 (Suíte) - Disponível"
    @Override
    public String toString() {
        return "Quarto " + quarto + " (" + getTipoQuartoDescricao() + ") - "
                + (status ? "Disponível" : "Ocupado");
    }
}
