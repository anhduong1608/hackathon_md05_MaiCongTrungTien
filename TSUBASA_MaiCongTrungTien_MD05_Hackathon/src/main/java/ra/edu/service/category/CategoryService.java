package ra.edu.service.category;

import ra.edu.model.Category;

import java.util.List;

public interface CategoryService {
    public List<Category> getCategories(int page, int pageSize);

    public List<Category> getCategoriesByName(String categoryName);

    public int totalPageCategory(int pageSize);

    public Category getCategoryById(int categoryId);
     public boolean updateCategory(Category category);
    public boolean addCategory(Category category);
    public boolean deleteCategory(int categoryId);
}
