package dao;

import java.util.List;

import entity.Category;

public interface CategoryDao {
	void insert(Category category);

	void update(Category category);

	void delete(int cateid);

	Category findById(int cateid);

	List<Category> findAll();
}