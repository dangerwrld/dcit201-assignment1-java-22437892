// Name: Patrick Tetteh
// Student ID: 22437892
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "5678");

        System.out.println("Valid deposit 6000: " + ama.deposit(6000));
        System.out.println("Invalid deposit -100: " + ama.deposit(-100));
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(500, "0000"));
        System.out.println("Withdraw 1000 correct PIN: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer 500 to Kwame: " + ama.transfer(kwame, 500, "1234"));
        System.out.println("Withdraw more than balance: " + ama.withdraw(6000, "1234"));
        System.out.println("Withdraw breaking daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));

        try {
            MoMoWallet bad = new MoMoWallet("Bad User", "12345", "1234");
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kwame);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kwame transactions: " + kwame.getTransactionCount());
    }
}