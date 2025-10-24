package atvdd4;

public class Livro extends Produto{
    private String autor;

    public Livro(String nome, String autor, double preco){
        super(nome, preco);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }



    public void setAutor(String autor) {
        this.autor = autor;
    }

     @Override
     public double calcularDesc(double desc){
       return super.getPreco() *0.70;
    }

    @Override
     public void exibir(){
        super.exibir();
        System.out.println(this.autor);
    }

}
