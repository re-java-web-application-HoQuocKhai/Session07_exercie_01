package com.restaurant.exercise_01.controller;

import com.restaurant.exercise_01.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/merchant")
public class ProfileController {


    @GetMapping("/profile")
    public String showProfile(Model model) {
        // Tạo dữ liệu mẫu để hiển thị lên form
        RestaurantProfile profile = new RestaurantProfile("Nhà Hàng Ngon", "0901234567", true);
        model.addAttribute("profile", profile);
        return "restaurant/profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute("profile") RestaurantProfile profile,
                                RedirectAttributes redirectAttributes) {
        // TODO: Gọi service để lưu dữ liệu vào DB khi có persistence layer
        System.out.println("=== Cập nhật thông tin cửa hàng ===");
        System.out.println("Tên     : " + profile.getName());
        System.out.println("SĐT     : " + profile.getPhone());
        System.out.println("Mở cửa  : " + profile.isActive());

        // Gửi flash message để hiển thị sau redirect
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật thông tin thành công!");
        return "redirect:/merchant/profile";
    }
}

