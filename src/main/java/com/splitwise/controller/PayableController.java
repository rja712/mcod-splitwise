package com.splitwise.controller;

import com.splitwise.model.request.SettlePayableRequest;
import com.splitwise.model.response.PayableResponse;
import com.splitwise.service.payable.PayableReadService;
import com.splitwise.service.payable.PayableWriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/payables")
@RequiredArgsConstructor
public class PayableController {

    private final PayableWriteService payableWriteService;
    private final PayableReadService payableReadService;

    @GetMapping
    public List<PayableResponse> getMyPayables(@RequestHeader("X-User-Id") Long userId) {
        return payableReadService.getMyPayables(userId);
    }

    @PostMapping("/settle")
    @ResponseStatus(HttpStatus.CREATED)
    public void settle(@RequestBody SettlePayableRequest request) {
        payableWriteService.settle(request);
    }
}
