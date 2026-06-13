package re.edu.inventoryservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.edu.inventoryservice.dto.response.ProductResponseDTO;
import re.edu.inventoryservice.repository.ProductRepository;
import re.edu.inventoryservice.service.IInventoryService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements IInventoryService {

    private final ProductRepository productRepository;

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(product -> ProductResponseDTO.builder()
                        .id(product.getId())
                        .productName(product.getProductName())
                        .stock(product.getStock())
                        .build())
                .collect(Collectors.toList());
    }
}
