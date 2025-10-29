public class Produto {
    public String nome; // o nome do produto.
    private double preco; // o preço do produto, que só pode ser acessado ou modificado dentro da classe Produto
    protected int quantidade; //a quantidade em estoque, acessível dentro do mesmo pacote ou por subclasses.

        public void venderProduto(int unidades){
            if (quantidade > unidades) {
                quantidade -= unidades;
                
            }
            else{
                System.out.println("Erro! Quantidade indisponivel em estoque.");
            }
        }
        public void exibirInfo(){
            System.out.println("Nome do produto: " + nome + "\nQuantidade atual em estoque: " + quantidade);
        }
        public double getPreco() {
            return preco;
        }
        public void setPreco(double preco) {
            this.preco = preco;
        }
}
