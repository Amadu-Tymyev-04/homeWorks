package merchant;

import bank.BankCard;

public class PosTerminal {
    public void processPayment () {
        BankCard customerCard = new BankCard();
        System.out.println("\n==== Оплата через PosTerminal (другой пакет, не наследник) ====");
        System.out.println("Банк обслуживания: " + customerCard.bankName); // public
        // System.out.println("Лимит: " + customerCard.creditLimit); // ОШИБКА protected скрыт
        // System.out.println("Внутренний счет: " + customerCard.internalAccountId); // ОШИБКА default скрыт
        // System.out.println("Пин-код: " + customerCard.pinCode); // ОШИБКА private скрыт
    }
}
