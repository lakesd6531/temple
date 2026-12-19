package com.temple.model.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DeleteReceiptByDateDto {

    @NotNull(message = "開始日期不能為空")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate startDate;

    @NotNull(message = "結束日期不能為空")
    @JsonFormat(pattern = "yyyy/MM/dd")
    private LocalDate endDate;
}
