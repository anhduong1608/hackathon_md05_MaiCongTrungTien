package ra.edu.service.category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.model.Category;
import ra.edu.repo.CategoryRepo;

import java.util.List;

@Service
public class CategoryServiceIMP implements CategoryService {
    @Autowired
    CategoryRepo categoryRepo;

    @Override
    public List<Category> getCategories(int page, int pageSize) {
        return categoryRepo.getCategories(page, pageSize);
    }

    @Override
    public List<Category> getCategoriesByName(String categoryName) {
        return categoryRepo.getCategoriesByName(categoryName);
    }

    @Override
    public int totalPageCategory(int pageSize) {
        return categoryRepo.totalCategoryPage(pageSize);
    }

    @Override
    public Category getCategoryById(int categoryId) {
        return categoryRepo.getCategoryById(categoryId);
    }

    @Override
    public boolean updateCategory(Category category) {
        return categoryRepo.updateCategory(category);
    }

    @Override
    public boolean addCategory(Category category) {
        return categoryRepo.addCategory(category);
    }

    @Override
    public boolean deleteCategory(int categoryId) {
        return categoryRepo.deleteCategory(categoryId);
    }
}
