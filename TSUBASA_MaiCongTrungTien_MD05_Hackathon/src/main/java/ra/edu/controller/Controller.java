package ra.edu.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.model.Category;
import ra.edu.service.category.CategoryServiceIMP;

import java.util.List;

@org.springframework.stereotype.Controller
@RequestMapping(value = {"/", "home"})

public class Controller {
    private final int ROW_OF_PAGE = 5;

    @Autowired
    CategoryServiceIMP categoryService;

    @GetMapping
    public String home() {
        return "home";
    }

    @GetMapping("/categoryList")
    public String category(@RequestParam(value = "page", defaultValue = "1") int page, Model model) {
        List<Category> categoryList = categoryService.getCategories(page, ROW_OF_PAGE);
        System.out.println(categoryList);
        model.addAttribute("categoryList", categoryList);
        int totalPage = categoryService.totalPageCategory(ROW_OF_PAGE);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("currentPage", page);
        return "category/categoryList";
    }

    @GetMapping("/addHomeCategory")
    public String addHomeCategory(Model model) {
        Category category = new Category();
        model.addAttribute("category", category);
        return "category/addHomeCategory";
    }

    @PostMapping("/add")
    public String addCategory(@Valid @ModelAttribute(value = "category") Category category, BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            result.reject("loadError", "Load Error");
            return "category/addHomeCategory";
        }
        boolean bl = categoryService.addCategory(category);
        if (bl) {
            return "redirect:/categoryList";
        } else {
            result.reject("loadError", "Load Error");
            model.addAttribute("category", category);
            return "category/addHomeCategory";
        }
    }

    @PostMapping("/search")
    public String search(@RequestParam(value = "search", defaultValue = "") String search, Model model) {
        List<Category> categoryList = categoryService.getCategoriesByName(search);
        model.addAttribute("categoryList", categoryList);
        return "category/categoryList";
    }

    @GetMapping("/deleteHome/{id}")
    public String deleteHome(@PathVariable(value = "id") int id, Model model) {
        boolean bl = categoryService.deleteCategory(id);
        if (bl) {
            return "category/categoryList";
        } else {
            model.addAttribute("msg", "Xóa không thành công danh mục hiện có sản phẩm!");
            return "redirect:/categoryList";
        }
    }

    @GetMapping("/editHome/{id}")
    public String editHome(@PathVariable(value = "id") int id, Model model) {
        Category category = categoryService.getCategoryById(id);
        model.addAttribute("category", category);
        return "category/editHomeCategory";
    }

    @PostMapping("/edit")
    public String edit(@Valid @ModelAttribute(value = "category") Category category, BindingResult result, Model model) {
        if (result.hasErrors()) {
            result.reject("loadError", "Load Error");
            return "/category/editHomeCategory";
        }

        boolean bl = categoryService.updateCategory(category);
        if (bl) {
            return "redirect:/categoryList";
        }else {
            result.reject("loadError", "Load Error");
            model.addAttribute("category", category);
            return "/category/editHomeCategory";
        }
    }
}
