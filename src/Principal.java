import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Listas principais do sistema
        ArrayList<Hospede> hospedes = new ArrayList<>();
        ArrayList<Quarto> quartos = new ArrayList<>();
        ArrayList<Reserva> reservas = new ArrayList<>();
        ArrayList<Servico> servicosSoltos = new ArrayList<>();
        // "servicosSoltos" é opcional, caso queira armazenar serviços cadastrados sem reserva

        // Quartos cadastrados por padrão (exemplo)
        quartos.add(new Quarto(101, true, 1)); // true = disponível
        quartos.add(new Quarto(102, true, 2));
        quartos.add(new Quarto(201, true, 3));

        int opcao = -1;

        // LOOP PRINCIPAL DO SISTEMA
        while (opcao != 0) {

            // Menu
            System.out.println("\n===== SISTEMA HOTEL =====");
            System.out.println("1 - Cadastrar Hóspede");
            System.out.println("2 - Listar Hóspedes");
            System.out.println("3 - Cadastrar Reserva");
            System.out.println("4 - Listar Reservas");
            System.out.println("5 - Adicionar Serviço a uma Reserva");
            System.out.println("6 - Listar Quartos");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            // TRY/CATCH #1: garante que a entrada seja número
            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número para a opção.");
                opcao = -1;
                continue;
            }

            switch (opcao) {

                // CADASTRAR HÓSPEDE
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine().trim();

                    System.out.print("Email: ");
                    String email = sc.nextLine().trim();

                    System.out.print("CPF: ");
                    String cpf = sc.nextLine().trim();

                    // cria e adiciona o hóspede na lista
                    hospedes.add(new Hospede(nome, email, cpf));

                    System.out.println("Hóspede cadastrado!");
                    break;

                // LISTAR HÓSPEDES
                case 2:
                    if (hospedes.isEmpty()) {
                        System.out.println("Nenhum hóspede cadastrado.");
                    } else {
                        for (int i = 0; i < hospedes.size(); i++) {
                            System.out.println(i + " - " + hospedes.get(i).toString());
                        }
                    }
                    break;

                // CADASTRAR RESERVA
                case 3:
                    try {
                        if (hospedes.isEmpty()) {
                            throw new ReservaInvalidaException("Nenhum hóspede cadastrado.");
                        }

                        // Seleção do hóspede
                        System.out.println("Selecione o hóspede:");
                        for (int i = 0; i < hospedes.size(); i++)
                            System.out.println(i + " - " + hospedes.get(i).getNome());

                        int idH = Integer.parseInt(sc.nextLine());
                        if (idH < 0 || idH >= hospedes.size()) {
                            throw new ReservaInvalidaException("Hóspede inválido.");
                        }

                        // Filtra apenas os quartos disponíveis
                        List<Integer> indicesDisponiveis = new ArrayList<>();
                        System.out.println("Selecione o quarto disponível:");
                        for (int i = 0; i < quartos.size(); i++) {
                            if (quartos.get(i).isStatus()) { // se estiver disponível
                                indicesDisponiveis.add(i);
                                System.out.println(
                                        (indicesDisponiveis.size() - 1)
                                                + " - Quarto "
                                                + quartos.get(i).getQuarto()
                                                + " (" + quartos.get(i).getTipoQuartoDescricao() + ")"
                                );
                            }
                        }

                        if (indicesDisponiveis.isEmpty()) {
                            throw new ReservaInvalidaException("Nenhum quarto disponível.");
                        }

                        int escolhaQ = Integer.parseInt(sc.nextLine());
                        if (escolhaQ < 0 || escolhaQ >= indicesDisponiveis.size()) {
                            throw new ReservaInvalidaException("Escolha de quarto inválida.");
                        }

                        // Pega índice real do quarto na lista principal
                        int idQreal = indicesDisponiveis.get(escolhaQ);
                        Quarto quartoSelecionado = quartos.get(idQreal);

                        if (!quartoSelecionado.isStatus()) {
                            throw new ReservaInvalidaException("Quarto já está ocupado.");
                        }

                        // Datas (mantidas como String)
                        System.out.print("Data de entrada (dd/mm/yyyy): ");
                        String dataEntrada = sc.nextLine().trim();

                        System.out.print("Data de saída (dd/mm/yyyy): ");
                        String dataSaida = sc.nextLine().trim();

                        // Cria reserva (pode lançar ReservaInvalidaException)
                        Reserva r = new Reserva(hospedes.get(idH), quartoSelecionado, dataEntrada, dataSaida);
                        reservas.add(r);

                        // Marca quarto como ocupado
                        quartoSelecionado.setStatus(false);

                        System.out.println("Reserva criada!");

                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Utilize apenas números.");
                    } catch (ReservaInvalidaException e) {
                        System.out.println("Erro ao criar reserva: " + e.getMessage());
                    }
                    break;

                // LISTAR RESERVAS
                case 4:
                    if (reservas.isEmpty()) {
                        System.out.println("Nenhuma reserva cadastrada.");
                    } else {
                        for (Reserva rsv : reservas) {
                            System.out.println(rsv);
                        }
                    }
                    break;

                // ADICIONAR SERVIÇO À RESERVA
                case 5:
                    if (reservas.isEmpty()) {
                        System.out.println("Nenhuma reserva disponível para adicionar serviço.");
                        break;
                    }

                    System.out.println("Selecione a reserva:");
                    for (int i = 0; i < reservas.size(); i++) {
                        System.out.println(i + " - "
                                + reservas.get(i).getHospede().getNome()
                                + " | Quarto " + reservas.get(i).getQuarto().getQuarto());
                    }

                    int idR;
                    try {
                        idR = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido.");
                        break;
                    }

                    if (idR < 0 || idR >= reservas.size()) {
                        System.out.println("Reserva inválida.");
                        break;
                    }

                    // Escolher serviço
                    System.out.println("Selecione o tipo de serviço:");
                    System.out.println("1 - Lavanderia");
                    System.out.println("2 - Alimentação");
                    System.out.println("3 - Transfer");
                    System.out.println("4 - Frigobar");
                    System.out.println("5 - Spa");

                    int t;
                    try {
                        t = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Tipo inválido.");
                        break;
                    }

                    if (t < 1 || t > 5) {
                        System.out.println("Tipo de serviço inválido.");
                        break;
                    }

                    // Valor do serviço
                    double v;
                    try {
                        System.out.print("Valor: ");
                        v = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido.");
                        break;
                    }

                    // Cria serviço e adiciona na reserva
                    Servico serv = new Servico(t, v);
                    reservas.get(idR).adicionarServico(serv);

                    System.out.println("Serviço adicionado!");
                    break;

                // LISTAR QUARTOS
                case 6:
                    System.out.println("Lista de quartos:");
                    for (int i = 0; i < quartos.size(); i++) {
                        System.out.println(i + " - " + quartos.get(i));
                    }
                    break;

                // SAIR
                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
