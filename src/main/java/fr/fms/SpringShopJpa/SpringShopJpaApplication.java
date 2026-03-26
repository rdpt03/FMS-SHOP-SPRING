package fr.fms.SpringShopJpa;

import fr.fms.SpringShopJpa.dao.ArticleRepository;
import fr.fms.SpringShopJpa.dao.CategoryRepository;
import fr.fms.SpringShopJpa.entities.Article;
import fr.fms.SpringShopJpa.view.MainView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	private ArticleRepository articleRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringShopJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception{

		//start the logic
		//create view
		MainView mainView = new MainView(articleRepository, categoryRepository);
		//execute
		mainView.showOptions();


		//create category
		//Category smartphone = new Category();
		//smartphone.setName("Samsung");
		//categoryRepository.save(smartphone);

		//create phone
		//Article s25 = new Article("I17","Iphone 17",1499);

		//articleRepository.save(s25);
	}


	public List<Article> findByBrandAndDescription(String brand, String description){
		return articleRepository.findByBrandAndDescription(brand, description);
	}
	public void deleteArticleById(Long id) {
		articleRepository.deleteById(id);
	}

	//update values



}
