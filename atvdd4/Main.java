package atvdd4;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Livro> livros = new ArrayList<>();
        List<Dvd> dvds = new ArrayList<>();
        List<Cd> cds = new ArrayList<>();

        while (true) {
            int opc = sc.nextInt();
            switch (opc) {
                case 1:
                    sc.nextLine();
                    String nome = sc.nextLine();
                    String autor = sc.nextLine();
                    double preco = sc.nextDouble();
                    Livro livro = new Livro(nome, autor, preco);
                    livros.add(livro);
                    break;
                case 2:
                    sc.nextLine();
                    String titulo = sc.nextLine();
                    double preco2 = sc.nextDouble();
                    int duracao = sc.nextInt();
                    Dvd dvd = new Dvd(titulo, preco2, duracao);
                    dvds.add(dvd);
                    break;
                case 3:
                    sc.nextLine();
                    String titulo2 = sc.nextLine();
                    double preco3 = sc.nextDouble();
                    int num = sc.nextInt();
                    Cd cd = new Cd(titulo2, preco3, num);
                    cds.add(cd);
                    break;
                case 4:
                    String consulta = sc.nextLine();
                    for (Livro l : livros) {
                        if (consulta.equals(l.getTitulo())|| consulta.equals(l.getAutor())) {
                            l.exibir(); 
                        }    
                    }
                    break;
            case 5:
                    for (Dvd d : dvds) {
                        d.exibir();
                    }
                    for (Cd c : cds) {
                        c.exibir();
                    }

                    for (Livro l : livros) {
                        l.exibir();
                    }
                    break;
            case 6:
                for (Livro l : livros) {
                    System.out.println(l.calcularDesc(0.70));
                }
                for (Dvd d : dvds) {
                    System.out.println(d.calcularDesc(0.85));
                }
                for (Cd c : cds) {
                    System.out.println(c.calcularDesc(0.75));
                }
                break;
                case 0:
                    sc.close();
                    return;
            }
        }
    }
}
