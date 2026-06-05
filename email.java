import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class email {

    public static int numUniqueEmails(String[] emails) {

        Set<String> emailsUnicos = new HashSet<>();

        for (String email : emails) {

            String[] partes = email.split("@");

            String local = partes[0];
            String dominio = partes[1];

            int indiceMais = local.indexOf('+');

            if (indiceMais != -1) {
                local = local.substring(0, indiceMais);
            }

            local = local.replace(".", "");

            emailsUnicos.add(local + "@" + dominio);
        }

        return emailsUnicos.size();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos e-mails deseja cadastrar? ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] emails = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o e-mail " + (i + 1) + ": ");
            emails[i] = sc.nextLine();
        }

        System.out.println("\nQuantidade de e-mails únicos: "
                + numUniqueEmails(emails));

        sc.close();
    }
}