package lotto.service;

import lotto.LottoConstants;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.dto.LottoResult;

import java.util.List;
import java.util.Optional;

public class LottoCalculateService {
    public LottoResult summingLottoResult(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        List<Rank> earnedRanks = lottos.stream()
                .map(lotto -> calculateRank(lotto, winningNumbers, bonusNumber))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();
        return new LottoResult(earnedRanks, calculateProfitRate(lottos.size(), earnedRanks));
    }

    private Optional<Rank> calculateRank(Lotto lotto, List<Integer> winningNumbers, int bonusNumber) {
        int matchCount = lotto.countWinningNumbersMatches(winningNumbers);
        boolean hasBonusMatch = lotto.hasBonusNumberMatch(bonusNumber);
        return Rank.findRank(matchCount, hasBonusMatch);
    }

    private double calculateProfitRate(int purchasedLottoAmount, List<Rank> ranks) {
        if(purchasedLottoAmount == 0) return 0.0; //zero divide 방어 코드
        long usedMoney = (long) purchasedLottoAmount * LottoConstants.LOTTO_PRICE;
        long profit = ranks.stream().map(Rank::getPrize).mapToLong(Long::longValue).sum();
        return ((double) profit / usedMoney) * 100.0;
    }
}
