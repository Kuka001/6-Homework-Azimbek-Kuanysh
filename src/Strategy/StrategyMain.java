package Strategy;

import java.util.Scanner;

public class StrategyMain {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();
        Scanner scanner = new Scanner(System.in);
        int amount = 100;

        System.out.println("Сумма к оплате: " + amount);
        System.out.println("Выберите способ оплаты:");
        System.out.println("1: Банковская карта");
        System.out.println("2: PayPal");
        System.out.println("3: Криптовалюта");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                context.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
                break;
            case 2:
                context.setPaymentStrategy(new PayPalPayment("user@example.com"));
                break;
            case 3:
                context.setPaymentStrategy(new CryptoPayment("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa"));
                break;
            default:
                System.out.println("Неверный выбор. Пожалуйста, попробуйте снова.");
                scanner.close();
                return;
        }

        context.executePayment(amount);
        scanner.close();
    }
}