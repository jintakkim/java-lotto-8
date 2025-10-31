package lotto;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class LottoValidatorTest {
    private static final int OUT_OF_RANGE_NUMBER = 46;

    @Test
    void 범위를_벗어난_숫자가_로또_넘버로_오면_예외가_발생한다() {
        Assertions.assertThatThrownBy(() ->
                LottoValidator.validateLottoNumbers(List.of(1, 2, 3, 4, 6, OUT_OF_RANGE_NUMBER))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_넘버_개수가_맞지_않으면_예외가_발생한다() {
        Assertions.assertThatThrownBy(() ->
                LottoValidator.validateLottoNumbers(List.of(1, 2, 3, 4, 6))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 범위를_벗어난_숫자가_당첨_숫자로_오면_예외가_발생한다() {
        Assertions.assertThatThrownBy(() ->
                LottoValidator.validateWinningNumbers(List.of(1, 2, 3, 4, 6, OUT_OF_RANGE_NUMBER))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 당첨_번호_개수가_맞지_않으면_예외가_발생한다() {
        Assertions.assertThatThrownBy(() ->
                LottoValidator.validateLottoNumbers(List.of(1, 2, 3, 4, 6))
        ).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 범위를_벗어난_숫자가_보너스_숫자로_오면_예외가_발생한다() {
        Assertions.assertThatThrownBy(
                () -> LottoValidator.validateBonusNumber(OUT_OF_RANGE_NUMBER)
        ).isInstanceOf(IllegalArgumentException.class);
    }
}
