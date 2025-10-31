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
        ConsoleWriter.askInputMoney();
        List<Lotto> lottos = purchaseLotto();
        ConsoleWriter.printPurchasedAmount(lottos.size());
    }

    private List<Lotto> purchaseLotto() {
        return ExecutionUtils.retryIfArgumentExceptionOccurred(() -> {
            String moneyToPurchaseText = Console.readLine();
            int moneyToPurchase = InputParser.parsePurchaseAmount(moneyToPurchaseText);
            return lottoPurchaseService.purchase(moneyToPurchase);
        });
    }
}
