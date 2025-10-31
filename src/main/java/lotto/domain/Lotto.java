package lotto.domain;

import lotto.LottoValidator;
import lotto.utils.NumberUtils;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = NumberUtils.sort(numbers);
    }

    private void validate(List<Integer> numbers) {
        LottoValidator.validateLottoNumber(numbers);
    }
}
