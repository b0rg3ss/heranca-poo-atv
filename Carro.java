public class Carro extends Veiculo {
    private int quantidadePortas;

    public Carro() {}

    public Carro(String marca, String modelo, int quantidadePortas) {
        setMarca(marca);
        setModelo(modelo);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Carro -> Marca: " + getMarca() + 
                           " Modelo: " + getModelo() + 
                           " Portas: " + quantidadePortas);
    }
}
