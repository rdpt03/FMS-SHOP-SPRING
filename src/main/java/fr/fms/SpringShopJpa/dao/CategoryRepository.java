package fr.fms.SpringShopJpa.dao;

import fr.fms.SpringShopJpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Modifying
    @Transactional
    void deleteCategoryById(long id);

    @Modifying
    @Transactional
    @Query("UPDATE Category c SET " +
            "c.name = :name " +
            "WHERE c.id = :id")
    int updateCategoryById(Long id, String name);
}
