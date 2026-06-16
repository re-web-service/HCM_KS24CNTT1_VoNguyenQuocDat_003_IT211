package com.rikkei.watchstore.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class WatchDTORequest {
    @NotNull(message = "Ten san pham khong duoc de trong");
    private String model_name;

    @NotNull(message = "Ten hang khong duoc de trong");
    private String brand;

    @NotNull
    @Min(value = 1, message = "Gia khong duoc de trong va it nhat tu 1");
    private Double price;

    private enum movement_type {MECHANICAL, AUTOMATIC, QUARTZ};
    private enum status {IN_STOCK, SOLD, REPAIRING};

    private boolean isdeleted;
}
