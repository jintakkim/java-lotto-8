package lotto;

import java.util.List;

public final class LottoValidator {
    private LottoValidator() {}

    public static void validateLottoNumbers(List<Integer> numbers) {
        validateLottoSize(numbers);
        numbers.forEach(LottoValidator::validateNumberInRange);
    }

    public static void validateWinningNumbers(List<Integer> numbers) {
        validateLottoSize(numbers);
        numbers.forEach(LottoValidator::validateNumberInRange);
    }

    public static void validateBonusNumber(int bonusNumber, List<Integer> winningNumbers) {
        LottoValidator.validateNumberInRange(bonusNumber);
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static void validateLottoSize(List<Integer> numbers) {
        if(numbers == null || numbers.size() != LottoConstants.LOTTO_LENGTH)
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    private static void validateNumberInRange(int number) {
        if(number < LottoConstants.MIN_LOTTO_NUMBER || number > LottoConstants.MAX_LOTTO_NUMBER)
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }
}
