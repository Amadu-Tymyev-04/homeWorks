package bank;

public class BankCard {

    public String bankName = "Sber";
    protected double creditLimit = 100000;
    String internalAccountId =  "ACC-111111"; // default (package-private)
    private String pinCode = "0000";

    public void checkCard () {
        System.out.println("==== Проверка банковской карты ====");
        System.out.println("Банк: " + bankName);
        System.out.println("Кредитный лимит: " + creditLimit);
        System.out.println("Внутренний лицевой счет: " + internalAccountId);
        System.out.println("ПИН-код карты: " + pinCode);
    }
}
