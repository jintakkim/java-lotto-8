package lotto.service;

import lotto.LottoConstants;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.dto.LottoResult;

import java.util.List;
import java.util.Optional;

public class LottoCalculateService {
    public LottoResult summingLottoResult(List<Lotto> lottos, WinningLotto winningLotto, BonusNumber bonusNumber) {
        List<Rank> earnedRanks = lottos.stream()
                .map(lotto -> calculateRank(lotto, winningLotto, bonusNumber))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();
        return new LottoResult(earnedRanks, calculateProfitRate(lottos.size(), earnedRanks));
    }

    private Optional<Rank> calculateRank(Lotto lotto, WinningLotto winningLotto, BonusNumber bonusNumber) {
        int matchCount = lotto.countWinningLottoMatches(winningLotto);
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
