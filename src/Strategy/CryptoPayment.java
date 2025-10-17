package Strategy;

public class CryptoPayment implements IPaymentStrategy {
    private String walletAddress;

    public CryptoPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Оплачено " + amount + " криптовалютой с кошелька " + walletAddress);
    }
}