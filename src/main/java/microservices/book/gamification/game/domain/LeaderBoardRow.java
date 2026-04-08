package microservices.book.gamification.game.domain;

import lombok.AllArgsConstructor;
import lombok.Value;
import lombok.With;

import java.util.List;

@Value  //  Generates an immutable class
@AllArgsConstructor
public class LeaderBoardRow {
    Long userId;
    Long totalScore;
    @With   // Generates a method to clone an object and add a new field value to the copy (withBadges)
    List<String> badges;

    public LeaderBoardRow(final Long userId, final Long totalScore) {
        this.userId = userId;
        this.totalScore = totalScore;
        this.badges = List.of();
    }
}
