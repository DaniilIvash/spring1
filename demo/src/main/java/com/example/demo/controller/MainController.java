package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    // Главная страница
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // Страница калькулятора
    @GetMapping("/calculator")
    public String calculator() {
        return "calculator";
    }

    // Обработка POST-запроса от калькулятора
    @PostMapping("/calculate")
    public String calculate(
            @RequestParam double num1,
            @RequestParam double num2,
            @RequestParam String operation,
            Model model) {

        double result = switch (operation) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> num1 / num2;
            default -> 0;
        };

        model.addAttribute("result", result);
        return "result";
    }

    // Страница конвертера валют
    @GetMapping("/converter")
    public String converter() {
        return "converter";
    }

    // Обработка POST-запроса от конвертера валют
    @PostMapping("/convert")
    public String convert(
            @RequestParam double amount,
            @RequestParam String fromCurrency,
            @RequestParam String toCurrency,
            Model model) {

        double convertedAmount;

        // Логика конвертации
        switch (fromCurrency + "->" + toCurrency) {
            case "USD->EUR":
                convertedAmount = amount * 0.85;
                break;
            case "EUR->USD":
                convertedAmount = amount * 1.18;
                break;
            case "USD->RUB":
                convertedAmount = amount * 75.0;
                break;
            case "RUB->USD":
                convertedAmount = amount * 0.013;
                break;
            default:
                convertedAmount = amount;
                break;
        }

        model.addAttribute("convertedAmount", convertedAmount);
        model.addAttribute("fromCurrency", fromCurrency);
        model.addAttribute("toCurrency", toCurrency);
        return "converter";
    }
}
