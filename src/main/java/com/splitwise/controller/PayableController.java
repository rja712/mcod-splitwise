package com.splitwise.controller;

import com.splitwise.model.request.SettlePayableRequest;
import com.splitwise.model.response.PayableResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/payables")
public class PayableController {

    @GetMapping
    public List<PayableResponse> getMyPayables(@RequestHeader("X-User-Id") Long userId) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @PostMapping("/{payableId}/settle")
    public PayableResponse settlePayable(@PathVariable Long payableId,
                                         @RequestBody SettlePayableRequest request) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
