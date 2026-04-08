package microservices.book.gamification.game;

import microservices.book.gamification.game.domain.BadgeCard;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface BadgeRepository extends CrudRepository<BadgeCard, Long> {
    /**
     * Retrieve all BadgeCards for a given user.
     * @param userId The user id.
     * @return the list of badge cards, sorted by most recent.
     */
    List<BadgeCard> findByUserIdOrderByBadgeTimeStampDesc(final Long userId);
}
