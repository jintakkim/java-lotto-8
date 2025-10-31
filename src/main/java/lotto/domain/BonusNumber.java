package lotto.domain;

import lotto.LottoValidator;

public class BonusNumber {
    private final int value;

    public BonusNumber(int value) {
        LottoValidator.validateBonusNumber(value);
        this.value = value;
    }
}
