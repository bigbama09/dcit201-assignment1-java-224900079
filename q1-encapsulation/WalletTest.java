// Albert Nagotey | 224900079 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Deposit 0: " + ama.deposit(0));
        System.out.println("Withdraw 100, wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500, correct PIN: " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw -10: " + ama.withdraw(-10, "1234"));
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to own wallet: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Kofi withdraws 2000 (more than balance): " + kofi.withdraw(2000, "5678"));
        System.out.println("Withdraw 4000 (over daily limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Withdraw 3500 (exactly reaches limit): " + ama.withdraw(3500, "1234"));
        System.out.println("Transfer 1 after limit reached: " + ama.transfer(kofi, 1, "1234"));
        System.out.println("Change PIN, wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN, bad new PIN: " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN 1234 to 4321: " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN after change: " + ama.withdraw(1, "1234"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0551112222", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama's phone: " + ama.getMaskedPhone());
        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
