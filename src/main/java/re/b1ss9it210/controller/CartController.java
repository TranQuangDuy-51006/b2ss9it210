package re.b1ss9it210.controller;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;

@Controller
@ComponentScan(basePackages = "re.b1ss9it210")
public class CartController {

    // API 1: Thêm vào giỏ
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId,
                            HttpSession session) {

        // Lấy cart từ session
        List<String> cart = (List<String>) session.getAttribute("myCart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        cart.add(productId);

        session.setAttribute("myCart", cart);

        return "redirect:/checkout";
    }

    // API 2: Checkout
    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {

        List<String> cart = (List<String>) session.getAttribute("myCart");

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm");
            model.addAttribute("cart", cart);
        }

        return "checkout-page";
    }
}