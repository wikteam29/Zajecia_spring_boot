package com.example.demo.zajecia1;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

//@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

//    @GetMapping("/hello")
//    public String sayHello(){
//        return userService.sayHello();
//    }

    @RequestMapping(value = "/discPrice/{price}")
    public String getUser(@PathVariable double price) {
        return userService.getDiscountPrice(price);
    }
}
