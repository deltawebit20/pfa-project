package isetmd.tn.pfa.Repository;

import isetmd.tn.pfa.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}