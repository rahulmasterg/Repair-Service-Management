package repairsiteproject.rahul.repairsite.repository;

import repairsiteproject.rahul.repairsite.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}