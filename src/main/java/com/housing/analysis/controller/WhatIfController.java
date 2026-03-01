package com.housing.analysis.controller;

import com.housing.analysis.model.dto.WhatIfRequest;
import com.housing.analysis.model.dto.WhatIfResponse;
import com.housing.analysis.service.WhatIfService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/market")
@Tag(name = "What-If Analysis")
public class WhatIfController {

    private final WhatIfService whatIfService;

    public WhatIfController(WhatIfService whatIfService) {
        this.whatIfService = whatIfService;
    }

    @PostMapping("/what-if")
    @Operation(summary = "Run a what-if analysis varying one feature across a range")
    public WhatIfResponse whatIf(@Valid @RequestBody WhatIfRequest request) {
        return whatIfService.analyze(request);
    }
}
