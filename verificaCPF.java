
import java.util.Scanner;

public class verificaCPF {

    public static boolean validarCPF(String cpf) {


        // Verifica tamanho
        if (cpf.length() != 11)
            return false;

        // Evita CPFs iguais (11111111111 etc)
        if (cpf.matches("(\\d)\\1{10}"))
            return false;

        try {

            // Primeiro dígito
            int soma = 0;

            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * (10 - i);
            }

            int resto = soma % 11;
            int digito1 = (resto < 2) ? 0 : 11 - resto;

            // Segundo dígito
            soma = 0;

            for (int i = 0; i < 10; i++) {
                soma += (cpf.charAt(i) - '0') * (11 - i);
            }

            resto = soma % 11;
            int digito2 = (resto < 2) ? 0 : 11 - resto;

            // Verificação final
            return digito1 == (cpf.charAt(9) - '0')
                    && digito2 == (cpf.charAt(10) - '0');

        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o CPF: ");
        String cpf = scanner.nextLine();

        if (validarCPF(cpf))
            System.out.println("CPF válido");
        else
            System.out.println("CPF inválido");

        scanner.close();
    }
}