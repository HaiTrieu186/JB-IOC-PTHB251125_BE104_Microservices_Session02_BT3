package re.edu.inventoryservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.edu.inventoryservice.dto.response.ApiResponse;
import re.edu.inventoryservice.dto.response.ProductResponseDTO;
import re.edu.inventoryservice.service.IInventoryService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class InventoryController {

    private final IInventoryService inventoryService;

    @GetMapping
    public ApiResponse<List<ProductResponseDTO>> getProducts() {
        return ApiResponse.success("Lấy danh sách Product thành công từ inventory_db", inventoryService.getAllProducts());
    }
}
