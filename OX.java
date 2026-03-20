public class OX {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Você precisa digitar um número inteiro.");
            System.out.println("Criado por Guilherme Caparroz");
            return;
        }

        int numero = Integer.parseInt(args[0]);
        String letra;
        String tipo;

        if (numero % 2 == 0) {
            letra = "O";
            tipo = "par";
        } else {
            letra = "X";
            tipo = "ímpar";
        }

        System.out.println("Você digitou " + numero + ", que é " + tipo + ", então a letra é " + letra);
        System.out.println("Criado por Guilherme Caparroz");
    }
}