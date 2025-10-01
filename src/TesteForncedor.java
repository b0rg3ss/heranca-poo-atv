public class TesteForncedor {
    public static void main(String[] args) {
        Fornecedor fornecedor1 = new Fornecedor(
            "João Borges",
            "Rua 16 de abril",
            "11-4002-8922",
            5000.0,
            1200.0
        );

        System.out.println("Nome: " + fornecedor1.getNome());
        System.out.println("Endereço: " + fornecedor1.getEndereco());
        System.out.println("Telefone: " + fornecedor1.getTelefone());
        System.out.println("Saldo disponível: " + fornecedor1.obterSaldo());
}
}