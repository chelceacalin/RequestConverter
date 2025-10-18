package com.requestConverter.RequestConverter.controller;

import com.requestConverter.RequestConverter.model.TestBase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController extends BaseController {

    @GetMapping("/test")

    public ResponseEntity<Object> init() {
        return success();
    }

    @GetMapping("/testBase")
    public ResponseEntity<Object> init(@RequestBody TestBase testBase) {
        return success(testBase);
    }
}
