package merchant;

import bank.BankCard;


public class CoBrandedCard extends BankCard {
    public void setupPartnerCard() {
        System.out.println("\n==== Настройка карт партнерства (другой пакет, но наследник) ====");
        System.out.println("Банк: " + bankName); // public
        System.out.println("Лимит: " + creditLimit); // protected, доступ по наследованию
        // System.out.println("Внутренний счет: " + internalAccountId); // ОШИБКА, default закрыт за пределами пакета
        // System.out.println("Пин-код: " + pinCode); // ОШИБКА, private

        // Нюанс с protected в другом пакете:
        BankCard otherCard = new BankCard();
        // System.out.println("Лимит: " + otherCard.creditLimit); // ОШИБКА: нельзя смотреть лимит другой (чужой) карты
    }

}
