package com.embarkx.FirstSpring;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController  {

    @GetMapping("/hello")
    public HelloResponse hello(){
        return new HelloResponse("Hello World!");
    }

    @GetMapping("/hello/{name}")
    public HelloResponse helloParam(@PathVariable String name){
        return new HelloResponse("Hello "+name+ "!");
    }

    @GetMapping("/hello/{name}/{last}")
    public HelloResponse helloTwoParam(@PathVariable String name, @PathVariable String last){
        return new HelloResponse("Hello "+name+ "! -> "+ last);
    }

    @PostMapping("/hello")
    public HelloResponse helloPost(@RequestBody String name){
        return new HelloResponse("Hello "+name+ " !");
    }
}
