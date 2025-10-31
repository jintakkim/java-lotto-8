package lotto.domain;

import lotto.LottoValidator;
import lotto.utils.NumberUtils;

import java.util.List;

public class WinningNumber {
    private final List<Integer> numbers;

    public WinningNumber(List<Integer> numbers) {
        LottoValidator.validateWinningNumber(numbers);
        this.numbers = NumberUtils.sort(numbers);
    }
}
