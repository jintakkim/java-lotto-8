package lotto.dto;

import lotto.domain.Rank;

import java.util.List;

public record LottoResult(
        List<Rank> earnedRanks,
        double profitRate
) {
}
