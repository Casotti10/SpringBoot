package br.com.br.calorias.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api")
public class HelloWorldController {

    @GetMapping("/en")
    public String getHelloWorld() {
        return "Hello World!";
    }

    @GetMapping ("/pt")
    public String getOlaMundo(){
        return "Olá mundo";
    }
}
