package lab308.lab308.repository;

import lab308.lab308.model.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChapterRepository extends JpaRepository <Chapter, Integer> {

}
