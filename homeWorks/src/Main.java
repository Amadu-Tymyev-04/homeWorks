import bank.BankCard;
import bank.GoldCard;
import bank.SecurityService;
import merchant.CoBrandedCard;
import merchant.PosTerminal;

public class Main {
    public static void main(String[] args) {
        // 1. Внутри класса BankCard
        BankCard card = new BankCard();
        card.checkCard();

        // 2. Наследник в том же пакете (bank)
        GoldCard goldCard = new GoldCard();
        goldCard.upGradeToGold();

        // 3. Обычный класс (не наследник) в том же пакете
        SecurityService securityService = new SecurityService();
        securityService.auditCard();

        // 4. Наследник в другом пакете (merchant)
        CoBrandedCard partnerCard = new CoBrandedCard();
        partnerCard.setupPartnerCard();

        // 5. Обычный класс (не наследник) в другом пакете (merchant)
        PosTerminal terminal = new PosTerminal();
        terminal.processPayment();
    }
}