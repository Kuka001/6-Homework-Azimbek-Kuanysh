package Observer;

public class BankObserver implements IObserver {
    private String name;

    public BankObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String currency, double rate) {
        System.out.println(name + " получил уведомление: Новый курс " + currency + " составляет " + rate + ". Обновляем внутренние системы.");
    }
}