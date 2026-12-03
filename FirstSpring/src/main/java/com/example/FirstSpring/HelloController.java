package com.example.FirstSpring;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

//    @GetMapping("/hello")
//    public String hello() {
//        return "Hello World";
//    }

    @GetMapping("/hello")
    public HelloResponse hello() {
        return new HelloResponse("Hello World");
    }

    @GetMapping("/hello/{name}")
    public HelloResponse helloParam(@PathVariable String name) {
        return new HelloResponse("Hello, "+name);
    }

    @GetMapping("/hello/{name}/show")
    public HelloResponse helloParam2(@PathVariable String name) {
        return new HelloResponse("Hello, "+name);
    }

//    @PostMapping("/hello")
//    public String helloPost(@RequestBody String name) {
//        return "Hello "+name+"!";
//    }

    @PostMapping("/hello")
    public HelloResponse helloPost(@RequestBody String name) {
        return new HelloResponse("Hello "+name+"!");
    }
}
