package vn.edu.webpr.service.impl;

import vn.edu.webpr.dao.CategoryDao;
import vn.edu.webpr.dao.impl.CategoryDaoImpl;
import vn.edu.webpr.model.Category;
import vn.edu.webpr.service.CategoryService;

import java.util.List;

public class CategoryServiceImpl implements CategoryService {
    private final CategoryDao dao = new CategoryDaoImpl();

    @Override
    public List<Category> findAll() { return dao.findAll(); }

    @Override
    public List<Category> findByUserId(int userId) { return dao.findByUserId(userId); }

    @Override
    public Category findById(int id) { return dao.findById(id); }

    @Override
    public Category save(Category c) { return dao.save(c); }

    @Override
    public void delete(int id) { dao.delete(id); }
}

