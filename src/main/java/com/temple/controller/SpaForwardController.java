package com.temple.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 將前端 React Router 路由轉發至 index.html，避免在子頁面按 F5 重新整理時出現 404 Whitelabel Error Page
 */
@Controller
public class SpaForwardController {

    @GetMapping({"/Believer", "/Receipt", "/Light"})
    public String forwardToIndex() {
        return "forward:/index.html";
    }
}
