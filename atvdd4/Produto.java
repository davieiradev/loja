package atvdd4;

public class Produto {
    private String titulo;
    private double preco;
   

    public Produto(String titulo,  double preco){
        this.titulo = titulo;
        this.preco = preco;

    }

    public String getTitulo(){
        return this.titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public double getPreco(){
        return this.preco;
    }

    public void setPreco(double preco){
        this.preco = preco;
    }

 

    public void exibir(){
        System.out.println(this.titulo);
        System.out.println(this.preco);
    }

    public double calcularDesc(double desc){
       return this.preco - desc; 
        
    }
}
