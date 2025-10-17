package Observer;

public class ObserverMain {
    public static void main(String[] args) {
        CurrencyExchange currencyExchange = new CurrencyExchange();

        IObserver bank = new BankObserver("Центральный Банк");
        IObserver investor = new InvestorObserver("Частный Инвестор");
        IObserver trader = new TraderObserver("Биржевой Трейдер");

        currencyExchange.registerObserver(bank);
        currencyExchange.registerObserver(investor);
        currencyExchange.registerObserver(trader);

        System.out.println("--- Установка нового курса USD ---");
        currencyExchange.setCurrencyRate("USD", 75.50);

        System.out.println("\n--- Инвестор отписывается от уведомлений ---");
        currencyExchange.unregisterObserver(investor);

        System.out.println("\n--- Установка нового курса EUR ---");
        currencyExchange.setCurrencyRate("EUR", 90.25);
    }
}