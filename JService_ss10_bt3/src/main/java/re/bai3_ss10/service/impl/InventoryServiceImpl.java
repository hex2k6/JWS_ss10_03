package re.bai3_ss10.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.bai3_ss10.dto.InventoryRequest;
import re.bai3_ss10.entity.Product;
import re.bai3_ss10.repository.ProductRepository;
import re.bai3_ss10.repository.WarehouseKeeperRepository;
import re.bai3_ss10.service.InventoryService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;

    private final WarehouseKeeperRepository keeperRepository;

    @Override
    @Transactional
    public String importProduct(InventoryRequest request) {

        try {

            keeperRepository.findById(request.getKeeperId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy keeperId={}",
                                request.getKeeperId()
                        );

                        return new RuntimeException("Keeper không tồn tại");
                    });

            Product product = productRepository.findBySku(request.getSku())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy sku={}",
                                request.getSku()
                        );

                        return new RuntimeException("SKU không tồn tại");
                    });

            productRepository.importProduct(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info(
                    "Nhập kho thành công sku={}, quantity={}",
                    product.getSku(),
                    request.getQuantity()
            );

            return "Import thành công";

        } catch (DataAccessException e) {

            log.error("Lỗi DB khi import kho", e);

            throw e;
        }
    }

    @Override
    @Transactional
    public String exportProduct(InventoryRequest request) {

        try {

            keeperRepository.findById(request.getKeeperId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy keeperId={}",
                                request.getKeeperId()
                        );

                        return new RuntimeException("Keeper không tồn tại");
                    });

            Product product = productRepository.findBySku(request.getSku())
                    .orElseThrow(() -> {
                        log.warn(
                                "Không tìm thấy sku={}",
                                request.getSku()
                        );

                        return new RuntimeException("SKU không tồn tại");
                    });

            if (request.getQuantity() > product.getQuantity()) {

                log.warn(
                        "Xuất kho vượt tồn: sku={}, current={}, request={}",
                        product.getSku(),
                        product.getQuantity(),
                        request.getQuantity()
                );

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            productRepository.exportProduct(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info(
                    "Xuất kho thành công sku={}, quantity={}",
                    product.getSku(),
                    request.getQuantity()
            );

            return "Export thành công";

        } catch (DataAccessException e) {

            log.error("Lỗi DB khi export kho", e);

            throw e;
        }
    }

    @Override
    public List<Product> lowStockProducts() {

        return productRepository.findByQuantityLessThan(5L);
    }
}
