// Exceção personalizada usada quando alguma reserva é criada de forma inválida
public class ReservaInvalidaException extends Exception {

    // Construtor recebe a mensagem de erro e repassa para a classe Exception
    public ReservaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
