public class Main {
    public static void main(String[] args) {
        Produto prod = new Produto();

        prod.nome = "Mouse";
        prod.quantidade = 100;
        prod.setPreco(40);
        prod.venderProduto(20);
        prod.exibirInfo();
        System.out.println("Valor da unidade do produto: " + "R$" + prod.getPreco());
    }
}
