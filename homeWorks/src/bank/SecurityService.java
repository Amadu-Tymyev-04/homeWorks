package bank;

public class SecurityService {
    public void auditCard() {
        BankCard clientCard = new BankCard();
        System.out.println("\n==== Аудит SecurityService (тот же пакет, но не наследник) ====");
        System.out.println("Банк: " + clientCard.bankName); // public
        System.out.println("Лимит: " + clientCard.creditLimit); // protected (можно использовать внутри пакета)
        System.out.println("Внутренний счет: " + clientCard.internalAccountId); // default
        // System.out.println("Пин-код: " + clientCard.pinCode); //ОШИБКА, private
    }
}
