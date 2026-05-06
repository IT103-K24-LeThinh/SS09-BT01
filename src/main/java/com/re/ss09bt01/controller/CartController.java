package com.re.ss09bt01.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

//    // API 1: Khách hàng bấm nút Thêm vào giỏ
//    @PostMapping("/add-to-cart")
//    public String addToCart(@RequestParam("productId") String productId, HttpServletRequest request) {
//        // Lấy giỏ hàng từ request, nếu chưa có thì tạo mới
//        List<String> cart = (List<String>) request.getAttribute("myCart");
//        if (cart == null) {
//            cart = new ArrayList<>();
//        }
//        cart.add(productId);
//
//        // Cất giỏ hàng lại vào request
//        request.setAttribute("myCart", cart);
//
//        // Chuyển hướng sang trang thanh toán
//        return "redirect:/checkout";
//    }
//
//    // API 2: Hiển thị trang thanh toán
//    @GetMapping("/checkout")
//    public String viewCheckout(HttpServletRequest request, Model model) {
//        List<String> cart = (List<String>) request.getAttribute("myCart");
//
//        if (cart == null || cart.isEmpty()) {
//            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
//        } else {
//            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
//        }
//        return "checkout-page";
//    }
    // Phân tích logic: Lỗi do cơ chế của HttpServletRequest. Vì HTTP là stateless tức là phi trạng thái. Ko lưu trữ thông tin phiên của client nên bị mất trí nhớ
    // Giải pháp là sử dụng Cookie hoặc Session

    //Code đúng
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart == null) {
            cart = new ArrayList<>();
        }

        cart.add(productId);

        session.setAttribute("myCart", cart);
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpServletRequest request, Model model) {
        List<String> cart = (List<String>) request.getAttribute("myCart");

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
        }
        return "checkout-page";
    }
}