package com.temple.controller;

import com.temple.model.dto.request.CreateReceiptDto;
import com.temple.model.dto.request.DeleteReceiptByDateDto;
import com.temple.model.dto.response.ReceiptDto;
import com.temple.service.ReceiptService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequiredArgsConstructor
@RequestMapping("/temple")
public class ReceiptController {

    private final ReceiptService receiptService;

    @PostMapping("/receipt")
    public ResponseEntity<Integer> create(@RequestBody @Valid CreateReceiptDto createReceiptDto) {
        return ResponseEntity.status(HttpStatus.OK).body(receiptService.createReceipt(createReceiptDto));
    }

    @GetMapping("/receipt")
    public ResponseEntity<List<ReceiptDto>> find() {
        return ResponseEntity.status(HttpStatus.OK).body(receiptService.findAllReceipt());
    }

    @DeleteMapping("/receipt/{id}")
    public ResponseEntity<Integer> delete(@PathVariable("id") Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body(receiptService.deleteReceipt(id));
    }

    @DeleteMapping("/receipt/deleteByDate")
    public ResponseEntity<Map<String, Long>> deleteByDate(@RequestBody @Valid DeleteReceiptByDateDto dto) {
        long count = receiptService.deleteReceiptByDate(dto);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of("numOfRemoveItem", count));
    }
}
