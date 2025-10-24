package atvdd4;

public class Dvd extends Produto{
    private int duracao;

    public Dvd(String titulo, double preco, int duracao){
        super(titulo, preco);
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
    
    @Override
     public void exibir(){
        System.out.println(this.duracao);
        super.exibir();
    }

    @Override
    public double calcularDesc(double desc){
       return super.getPreco() * 0.85; 
    }
    
}
