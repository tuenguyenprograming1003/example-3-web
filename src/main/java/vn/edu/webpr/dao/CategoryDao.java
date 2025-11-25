package vn.edu.webpr.dao;

import vn.edu.webpr.model.Category;
import java.util.List;

public interface CategoryDao {
    List<Category> findAll();
    List<Category> findByUserId(int userId);
    Category findById(int id);
    Category save(Category c);
    void delete(int id);
}

