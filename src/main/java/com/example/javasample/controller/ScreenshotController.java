package com.example.javasample.controller;

import com.example.javasample.utils.ScreenshotUtils;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;

/**
 * ScreenshotController
 *
 * @author Kylin
 */
@Tag(name = "网页截图")
@RestController
@RequestMapping("/screenshot")
public class ScreenshotController {

    @ApiOperationSupport(order = 1)
    @Operation(summary = "网页截图", description = "")
    @PostMapping("")
    public File screenshot(@RequestParam String url) throws IOException {
        return ScreenshotUtils.captureScreenshotToFile(url, "/aaa/screenshot.png");
    }

}
