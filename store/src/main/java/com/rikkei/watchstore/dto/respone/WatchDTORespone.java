package com.rikkei.watchstore.dto.respone;

public class WatchDTORespone {
    private String id;
    private String model_name;
    private String brand;
    private Double price;
    private enum movement_type {MECHANICAL, AUTOMATIC, QUARTZ};
    private enum status {IN_STOCK, SOLD, REPAIRING};
    private boolean is_deleted;
}
