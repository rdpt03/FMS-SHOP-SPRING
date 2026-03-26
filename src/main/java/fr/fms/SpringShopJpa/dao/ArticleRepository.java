package fr.fms.SpringShopJpa.dao;

import fr.fms.SpringShopJpa.entities.Article;
import fr.fms.SpringShopJpa.entities.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

    public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findByBrandAndDescription(String brand, String description);

    // Liste les catégories par Marque décroissant
    List<Category> findAllByOrderByBrandDesc();

    Page<Article> findAll(Pageable pageable);


    @Modifying
    @Transactional
    void deleteArticleById(long id);


    @Modifying
    @Transactional
    @Query("UPDATE Article a SET " +
            "a.brand = :brand, " +
            "a.description = :description, " +
            "a.price = :price " +
            "WHERE a.id = :id")
    int updateArticleById(Long id, String brand, String description, Double price);

}
