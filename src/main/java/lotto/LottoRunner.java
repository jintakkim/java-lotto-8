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
        List<Integer> winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber(winningNumbers);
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

    private List<Integer> readWinningNumbers() {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askWinningNumber();
            String winningNumberText = Console.readLine();
            List<Integer> winningNumbers = InputParser.parseWinningNumber(winningNumberText);
            LottoValidator.validateWinningNumbers(winningNumbers);
            return winningNumbers;
        });
    }

    private int readBonusNumber(List<Integer> winningNumbers) {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askBonusNumber();
            String bonusNumberText = Console.readLine();
            int bonusNumber = InputParser.parseBonusNumber(bonusNumberText);
            LottoValidator.validateBonusNumber(bonusNumber, winningNumbers);
            return bonusNumber;
        });
    }
}
