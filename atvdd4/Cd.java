package atvdd4;

public class Cd extends Produto{
    private int num;

    public Cd(String titulo, double preco, int num){
        super(titulo, preco);
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    @Override
    public void exibir(){
        super.exibir();
        System.out.println(this.num);
    }

    @Override
    public double calcularDesc(double desc){
       return super.getPreco() * 0.75; 
        
    }

}