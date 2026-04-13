package ra.edu.Bai2.controller;

import org.springframework.web.bind.annotation.*;
import ra.edu.Bai2.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {
    @ModelAttribute("categories")
    public List<String> populateCategories() {
        return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    // ADD
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @PostMapping("/add")
    public String processAdd(@ModelAttribute("dish") Dish dish) {
        System.out.println("Đã thêm món: " + dish.getName());
        return "redirect:/";
    }

    // EDIT
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    @PostMapping("/edit")
    public String processEdit(@ModelAttribute("dish") Dish dish) {
        System.out.println("Đã sửa thành: " + dish.getName());
        return "redirect:/";
    }

    // SEARCH
    @GetMapping("/search")
    public String showSearchForm() {
        return "dish-search";
    }

    @PostMapping("/search")
    public String processSearch(@RequestParam("categorySearch") String cat) {
        System.out.println("Đang tìm nhóm: " + cat);
        return "dish-search";
    }
}