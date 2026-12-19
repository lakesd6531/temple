package com.temple.service;

import com.temple.model.dto.request.CreateReceiptDto;
import com.temple.model.dto.request.DeleteReceiptByDateDto;
import com.temple.model.dto.response.ReceiptDto;
import com.temple.model.entity.Receipt;
import com.temple.model.mapper.ReceiptMapper;
import com.temple.repository.ReceiptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReceiptService {

    private final ReceiptMapper receiptMapper;
    private final ReceiptRepository receiptRepository;

    @Transactional
    public Integer createReceipt(CreateReceiptDto createReceiptDto) {
        Receipt receipt = receiptMapper.toEntity(createReceiptDto);
        receipt.setDate(LocalDate.now());

        return receiptRepository.save(receipt).getOid();
    }

    public List<ReceiptDto> findAllReceipt() {
        List<Receipt> receiptList = receiptRepository.findAllByOrderByDateDescOidDesc();

        return receiptList.stream()
                .map(receiptMapper::toDto)
                .toList();
    }

    @Transactional
    public Integer deleteReceipt(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("收據 ID 不能為空");
        }

        Receipt receipt = receiptRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("找不到收據 ID: " + id));

        receiptRepository.delete(receipt);
        return id;
    }

    @Transactional
    public long deleteReceiptByDate(DeleteReceiptByDateDto dto) {
        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            throw new IllegalArgumentException("開始日期不能晚於結束日期");
        }
        return receiptRepository.deleteByDateBetween(dto.getStartDate(), dto.getEndDate());
    }
}
