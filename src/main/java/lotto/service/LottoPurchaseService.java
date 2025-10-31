package lotto.service;

import lotto.domain.Lotto;

import java.util.List;

import static lotto.LottoConstants.LOTTO_PRICE;

public class LottoPurchaseService {
    private final LottoGenerateService lottoGenerateService;

    public LottoPurchaseService(LottoGenerateService lottoGenerateService) {
        this.lottoGenerateService = lottoGenerateService;
    }

    public List<Lotto> purchase(int money) {
        validatePurchaseCondition(money);
        int amount = getPurchaseAmount(money);
        return lottoGenerateService.generateLottos(amount);
    }

    private static void validatePurchaseCondition(int money) {
        validateMinimumPurchaseAmount(money);
        validateDivisibleByLottoPrice(money);
    }

    private static void validateDivisibleByLottoPrice(int money) {
        if(money % LOTTO_PRICE != 0)
            throw new IllegalArgumentException(String.format("[ERROR] 구입 금액은 %,d원 단위로 입력해야 합니다.", LOTTO_PRICE));
    }

    private static void validateMinimumPurchaseAmount(int money) {
        if(money < LOTTO_PRICE)
            throw new IllegalArgumentException(String.format("[ERROR] 구입 금액은 %,d원 이상이여야 합니다.", LOTTO_PRICE));
    }

    private int getPurchaseAmount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }
}
