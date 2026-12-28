
/*
 * Name: [Your Full Name]
 * Student ID: [Your Student ID]
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
                "Kofi Asare", "0557654321", "5678"
        );

        System.out.println("MOBILE MONEY WALLET TESTS");
        System.out.println("-------------------------");

        // Test 1: Valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(7000));

        // Test 2: Invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(-100));

        // Test 3: Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        // Test 4: Successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        // Test 5: Transfer between two wallets
        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 1500, "1234"));

        // Test 6: Withdrawal greater than balance
        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(5000, "1234"));

        // Test 7: Withdrawal exceeding daily limit
        System.out.println("Withdrawal above daily limit: "
                + wallet1.withdraw(2600, "1234"));

        // Test 8: Change PIN
        System.out.println("PIN change: "
                + wallet1.changePin("1234", "4321"));

        // Test 9: Invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "Kojo Mensah", "12345", "1111"
            );

            System.out.println(wallet3);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: "
                    + e.getMessage());
        }

        System.out.println();
        System.out.println("FINAL WALLET DETAILS");
        System.out.println("--------------------");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println();
        System.out.println("Ama's transaction count: "
                + wallet1.getTransactionCount());

        System.out.println("Kofi's transaction count: "
                + wallet2.getTransactionCount());
    }
}
