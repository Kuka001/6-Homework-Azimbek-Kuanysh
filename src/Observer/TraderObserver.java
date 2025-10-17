package Observer;

public class TraderObserver implements IObserver {
    private String name;

    public TraderObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String currency, double rate) {
        System.out.println(name + " получил уведомление: Срочно! Новый курс " + currency + ": " + rate + ". Начинаем торги.");
    }
}
