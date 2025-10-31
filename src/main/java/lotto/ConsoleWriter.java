package lotto;

public final class ConsoleWriter {
    private static final String ASK_INPUT_MONEY_TEMPLATE = "구입금액을 입력해 주세요.";
    private static final String PURCHASED_AMOUNT_TEMPLATE = "%d 개를 구매했습니다.";
    private static final String ASK_WINNING_NUMBER_TEMPLATE = "당첨 번호를 입력해 주세요.";
    private static final String ASK_BONUS_NUMBER_TEMPLATE = "보너스 번호를 입력해 주세요.";

    private ConsoleWriter() {}

    public static void askInputMoney() {
        print(ASK_INPUT_MONEY_TEMPLATE);
    }

    public static void printPurchasedAmount(int purchasedAmount) {
        print(String.format(PURCHASED_AMOUNT_TEMPLATE, purchasedAmount));
    }

    public static void askWinningNumber() {
        print(ASK_WINNING_NUMBER_TEMPLATE);
    }

    public static void askBonusNumber() {
        print(ASK_BONUS_NUMBER_TEMPLATE);
    }

    public static void printException(Exception e) {
        print(e.getMessage());
    }

    private static void print(String message) {
        System.out.println(message);
    }
}
