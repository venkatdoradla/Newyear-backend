
package com.surprise.newyear.controller;

import com.surprise.newyear.service.WishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins =  "https://newyear-frontend-git-main-venkat-5ad0.vercel.app/")
public class WishController {

    @Autowired
    private WishService wishService;

    @GetMapping("/wish")
    public Map<String, String> getWish() {
        return wishService.getWish();
    }
}
