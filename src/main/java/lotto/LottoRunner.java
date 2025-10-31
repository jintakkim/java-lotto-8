package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.WinningNumber;
import lotto.service.LottoGenerateService;
import lotto.service.LottoPurchaseService;
import lotto.utils.ExecutionUtils;

import java.util.List;

public class LottoRunner {
    private final LottoGenerateService lottoGenerateService = new LottoGenerateService();
    private final LottoPurchaseService lottoPurchaseService = new LottoPurchaseService(lottoGenerateService);

    public void run() {
        List<Lotto> lottos = purchaseLotto();
        WinningNumber winningNumber = getWinningNumber();
        BonusNumber bonusNumber = getBonusNumber();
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

    private WinningNumber getWinningNumber() {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askWinningNumber();
            String winningNumberText = Console.readLine();
            List<Integer> numbers = InputParser.parseWinningNumber(winningNumberText);
            return new WinningNumber(numbers);
        });
    }

    private BonusNumber getBonusNumber() {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            ConsoleWriter.askBonusNumber();
            String bonusNumberText = Console.readLine();
            int number = InputParser.parseBonusNumber(bonusNumberText);
            return new BonusNumber(number);
        });
    }
}
