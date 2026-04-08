package microservices.book.gamification.game;

import microservices.book.gamification.game.domain.LeaderBoardRow;
import microservices.book.gamification.game.domain.ScoreCard;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;


public interface ScoreRepository extends CrudRepository<ScoreCard, Long> {
    /**
     *
     * @param userId The user id
     * @return The total score for the user, empty if the user does not exist.
     */
    @Query("SELECT SUM(s.score) FROM ScoreCard s WHERE s.userId= :userId GROUP BY s.userId")
    Optional<Integer> getTotalScoreForUser(@Param("userId") Long userId);


    /**
     * Retrieves all the ScoreCards for a given user, identified by his user id.
     *
     * @param userId the id of the user
     * @return a list containing all the ScoreCards for the given user,
     * sorted by most recent.
     */
    List<ScoreCard> findByUserIdOrderByScoreTimestampDesc(final Long userId);

    /**
     * In JPQL, you can use the constructors available in your Java classes.
     * Keep in mind that you have to use the fully qualified name of the class in JPQL.
     *
     * @return
     */
    @Query("SELECT NEW microservices.book.gamification.game.domain.LeaderBoardRow(s.userId, SUM(s.score)) "
            + "FROM ScoreCard s "
            + "GROUP BY s.userId ORDER BY SUM(s.score) DESC")

    /**
     * Retrieves a list of {@link LeaderBoardRow}s representing the Leader Board.
     * @return the leader board, sorted by highest score first.
     */
    List<LeaderBoardRow> findFirst10();
}
