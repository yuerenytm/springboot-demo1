package com.example.demo1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class CalcController {
    @GetMapping("/calc")
    public Map<String, Object> calc(
            @RequestParam double a, @RequestParam String op, @RequestParam double b
    ){
        double result = 0;
        switch (op){
            case "+" : result = a + b; break;
            case "-" : result = a - b; break;
            case "*" : result = a * b; break;
            case "/" : result = a / b; break;
        }
        Map<String, Object> map = new HashMap<>();
        map.put("result", result);
        return map;
    }
}