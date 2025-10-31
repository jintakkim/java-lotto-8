package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.service.LottoGenerateService;
import lotto.service.LottoPurchaseService;
import lotto.utils.ExecuteUtils;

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
        return ExecuteUtils.retryIfArgumentExceptionOccurred(() -> {
            String moneyToPurchaseText = Console.readLine();
            try {
                int moneyToPurchase = Integer.parseInt(moneyToPurchaseText);
                return lottoPurchaseService.purchase(moneyToPurchase);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 입력 값은 숫자여야 합니다.");
            }
        });
    }
}
