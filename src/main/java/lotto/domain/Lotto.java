package lotto.domain;

import lotto.LottoValidator;
import lotto.utils.NumberUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = NumberUtils.sort(numbers); //오름차순 정렬
    }

    private void validate(List<Integer> numbers) {
        LottoValidator.validateLottoNumbers(numbers);
    }

    public int countWinningNumbersMatches(List<Integer> winningNumbers) {
        Set<Integer> numbersSet = new HashSet<>(numbers);
        return winningNumbers.stream()
                .filter(numbersSet::contains)
                .mapToInt(number -> 1)
                .sum();
    }

    public boolean hasBonusNumberMatch(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }
}
