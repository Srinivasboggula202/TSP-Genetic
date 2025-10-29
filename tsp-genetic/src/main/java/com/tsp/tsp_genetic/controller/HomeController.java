//package com.tsp.tsp_genetic.controller;
//
//public class HomeController {
//
//}


package com.tsp.tsp_genetic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        // loads index.html from templates folder
        return "index";
    }
}
