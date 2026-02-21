package com.example.system.controller;

import com.example.framework.exception.BusinessException;
import com.example.framework.result.ErrorCode;
import com.example.framework.result.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hello")
public class HelloController {

    @GetMapping
    public R<String> hello() {
        return R.ok("脚手架运行正常");
    }

    @GetMapping("/error")
    public R<Void> error() {
        throw new BusinessException(ErrorCode.BUSINESS_ERROR);
    }
}

