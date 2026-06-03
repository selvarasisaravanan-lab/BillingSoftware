package in.bushansirgur1.BillingSoftware.repository;

import in.bushansirgur1.BillingSoftware.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<CategoryEntity,Long> {


    Optional<CategoryEntity> findByCategoryId(String categoryId);
}

