package edu.infnet.servicos_springboot;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MathController {

    @RequestMapping(value = "/add", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<Double> add(@RequestParam double a, @RequestParam double b) {
        double result = a + b;
        return ResponseEntity.ok(result);
    }

    @RequestMapping(value = "/subtract", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<Double> subtract(@RequestParam double a, @RequestParam double b) {
        double result = a - b;
        return ResponseEntity.ok(result);
    }

    @RequestMapping(value = "/multiply", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<Double> multiply(@RequestParam double a, @RequestParam double b) {
        double result = a * b;
        return ResponseEntity.ok(result);
    }

    @RequestMapping(value = "/divide", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<Double> divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        double result = a / b;
        return ResponseEntity.ok(result);
    }

    @RequestMapping(value = "/power", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<Double> power(@RequestParam double base, @RequestParam double exponent) {
        double result = Math.pow(base, exponent);
        return ResponseEntity.ok(result);
    }
}
