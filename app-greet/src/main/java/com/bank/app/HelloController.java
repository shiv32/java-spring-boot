package com.bank.app;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping
    //@RequestMapping(method = RequestMethod.GET)
    public String sayHello() {
        return "Welcome to hello banking API";
    }

    @PostMapping
    public String greetUser(@RequestBody String name) {
        return "Hello, " + name + "! Welcome to hello banking API";
    }

}
