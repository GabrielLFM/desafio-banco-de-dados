package desafioDB;

import java.security.SignatureSpi;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        // Pessoa p= new Pessoa(0,"",0);

        List<Pessoa> banco = new ArrayList<>();
        banco.add(new Pessoa(1, "Luciano", 16));
        banco.add(new Pessoa(2, "Silas", 19));
        banco.add(new Pessoa(3, "Luiz Miguel", 18));
        banco.add(new Pessoa(4, "Daniel", 18));
        banco.add(new Pessoa(5, "Eric", 17));
        banco.add(new Pessoa(6, "Maria", 8));
        banco.add(new Pessoa(7, "Rebeka", 16));
        banco.add(new Pessoa(8, "Lucas", 12));
        banco.add(new Pessoa(9, "Joyce", 40));
        banco.add(new Pessoa(10, "Andressa", 16));

        List<Pessoa> cache = new ArrayList<>();



        while (true) {

            Pessoa encontrado = null;

            System.out.printf("%nDigite o id da pessoa: ");
            int d = sc.nextInt();

            for (Pessoa id : cache) {
                if (id.getId() == d) {
                    System.out.printf("Pessoa encontrada no cache %n" + id);
                    encontrado = id;
                    break;

                }
            }
            if (encontrado == null) {
                for (Pessoa pessoa : banco) {
                    if (pessoa.getId() == d) {
                        cache.add(new Pessoa(pessoa.getId(), pessoa.getNome(), pessoa.getIdade()));
                        System.out.printf("Pessoa não está no cache,  consultando no banco... %n");
                        System.out.printf("Pessoa encontrada no banco, e adicionada ao cache %n" + pessoa.toString() + "%n");

                        break;
                    }else if (pessoa.getId() != d) {
                        System.out.printf("Pessoa não encontrada no banco %n");

                    }
                }
            }

            if (cache.size()>10){
                System.out.println("Removendo pessoa mais antiga do no cache");
                cache.remove(0);
            }

        }
    }
}