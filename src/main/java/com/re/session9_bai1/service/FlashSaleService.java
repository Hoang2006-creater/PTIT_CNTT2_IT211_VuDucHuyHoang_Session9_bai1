package com.re.session9_bai1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {

    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {

        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {
            // ... logic áp dụng mã giảm giá

            logger.info("Thành công! Mã: {} cho user: {}", code, userId);

        } catch (Exception e) {
            logger.error("Lỗi khi áp dụng mã: {} cho user: {}", code, userId, e);
        }
    }
}
