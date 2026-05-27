package re.bai3_ss10.service;



import re.bai3_ss10.dto.InventoryRequest;
import re.bai3_ss10.entity.Product;

import java.util.List;

public interface InventoryService {

    String importProduct(InventoryRequest request);

    String exportProduct(InventoryRequest request);

    List<Product> lowStockProducts();
}