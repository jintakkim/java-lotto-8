package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.service.LottoGenerateService;
import lotto.service.LottoPurchaseService;
import lotto.utils.ExecutionUtils;

import java.util.List;

public class LottoRunner {
    private final LottoGenerateService lottoGenerateService = new LottoGenerateService();
    private final LottoPurchaseService lottoPurchaseService = new LottoPurchaseService(lottoGenerateService);

    public void run() {
        List<Lotto> lottos = purchaseLotto();
        List<Integer> winningNumbers = getWinningNumbers();
        LottoValidator.validateWinningNumbers(winningNumbers);
        int bonusNumber = getBonusNumber();
        LottoValidator.validateBonusNumber(bonusNumber);
    }

    private List<Lotto> purchaseLotto() {
        List<Lotto> lottos = ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askInputMoney();
            String moneyToPurchaseText = Console.readLine();
            int moneyToPurchase = InputParser.parsePurchaseAmount(moneyToPurchaseText);
            return lottoPurchaseService.purchase(moneyToPurchase);
        });
        ConsoleWriter.printPurchasedAmount(lottos.size());
        return lottos;
    }

    private List<Integer> getWinningNumbers() {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askWinningNumber();
            String winningNumberText = Console.readLine();
            return InputParser.parseWinningNumber(winningNumberText);
        });
    }

    private int getBonusNumber() {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askBonusNumber();
            String bonusNumberText = Console.readLine();
            return InputParser.parseBonusNumber(bonusNumberText);
        });
    }
}
