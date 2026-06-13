package re.edu.inventoryservice.service;

import re.edu.inventoryservice.dto.response.ProductResponseDTO;

import java.util.List;

public interface IInventoryService {
    List<ProductResponseDTO> getAllProducts();
}
