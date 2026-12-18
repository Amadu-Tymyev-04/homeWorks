package bank;

public class GoldCard extends BankCard {
    public void upGradeToGold() {
        System.out.println("\n ==== Выпуск GoldCard (тот же пакет, наследник) ====");
        creditLimit = 500000; // поле имеет protected, т.к. мы наследуем, то у нас есть доступ
        System.out.println("Банк: " + bankName); // public
        System.out.println("Новый лимит: " + creditLimit); // protected
        System.out.println("Внутренний счет: " + internalAccountId); // default - свой пакет
        // System.out.println(pinCode); // ОШИБКА: pinCode является private
    }
}
