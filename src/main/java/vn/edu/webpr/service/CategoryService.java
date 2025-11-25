package vn.edu.webpr.service;

import vn.edu.webpr.model.Category;
import java.util.List;

public interface CategoryService {
    List<Category> findAll();
    List<Category> findByUserId(int userId);
    Category findById(int id);
    Category save(Category c);
    void delete(int id);
}

