package Observer;

public class InvestorObserver implements IObserver {
    private String name;

    public InvestorObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String currency, double rate) {
        System.out.println(name + " получил уведомление: Курс " + currency + " изменился на " + rate + ". Принимаем инвестиционное решение.");
    }
}