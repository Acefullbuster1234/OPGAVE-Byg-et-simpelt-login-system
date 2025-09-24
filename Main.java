import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static Scanner input = new Scanner(System.in);
    // Arrays ift. usernames og passwords
    static String[] usernames = new String[]{"Milflover69420", "JohnDillermand", "Jørgen1989", "admin1234"};
    static String[] passwords = new String[]{"Ja-danke", "123456789", "J2ffPLS25qRtsu", "admin1234"};

    public static void main(String[] args) {
        System.out.println("--Velkommen til terminal-login--");
        loginAttempt();

    }
    // Tjekker om det indtastede brugernavn eksisterer i username listen
    public static boolean validateUsername(String username, String[] usernames) {
        boolean valid = true;
        for (String user : usernames) {
            if (user.equals(username)) {
                valid = true;
                break;
            } else {
                valid = false;
            }
        }
        return valid;
    }

    public static void loginAttempt() {
//      String og boolean initialiser.
        String username = "";
        boolean success = false;
        boolean usernameSucces = false;

        // Et while løkke som giver brugeren så mange muligheder som muligt til at gætte brugernavne
        while (!usernameSucces) {
            System.out.print("Brugernavn: ");
            username = input.nextLine();
            if (validateUsername(username, usernames)) {
                usernameSucces = true;
            } else {
                System.out.println("Brugernavnet er ugyldigt, ligesom dit liv.");
            }
        }

//      En for løkke som giver 3 forsøg til at indtaste det korrete adgangskode til brugernavnet.
        for (int i = 1; i <= 3; i++) {
            System.out.print("Indtast adgangskode (forsøg " + i + " ud af 3" + "): ");
            String password = input.nextLine();

            if (validatePassword(username, password, usernames, passwords)) {
                System.out.println("Adgang tilladt, denne gang ✅");
                success = true;
                welcomeMessage(username);
                break;
            } else {
                System.out.println("Forkert adgangskode, ligesom dig ❌");
            }
        }
        if (!success) {
            System.out.println("Adgang nægtet - for mange forkerte forsøg! Deres konto er nu låst. Kontakt zealand support for further help");
        }
    }

//  Metode der tjekker om password ift. username er rigtigt
    public static boolean validatePassword(String username, String password, String[] usernames, String[] passwords) {
        for (int i = 0; i < usernames.length; i++) {
            if (usernames[i].equals(username) && password.equals(passwords[i])) {
                return true;
            }
        }
        return false;
    }

//  Velkomstbesked, der bliver sendt når man er kommet ind
    public static void welcomeMessage(String username) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm");
        String time = now.format(format);
        System.out.println("Velkommen " + username + " Login kl. " + time);
    }

}

// Hvorfor blev postbuddet indlagt på psykiatrisk afdeling? Han havde posttraumatisk stress.
// Hvorfor er en historieuddannelse er ubrugelig? Der er ingen fremtid i det.