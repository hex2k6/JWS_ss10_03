package re.bai3_ss10.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import re.bai3_ss10.dto.InventoryRequest;
import re.bai3_ss10.entity.Product;
import re.bai3_ss10.service.InventoryService;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public String importProduct(
            @Valid @RequestBody InventoryRequest request
    ) {

        return inventoryService.importProduct(request);
    }

    @PostMapping("/export")
    public String exportProduct(
            @Valid @RequestBody InventoryRequest request
    ) {

        return inventoryService.exportProduct(request);
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {

        return inventoryService.lowStockProducts();
    }
}