package com.re.session12_bai1.test;

import com.re.session12_bai1.model.entity.Product;
import com.re.session12_bai1.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void testService_GetAll_ShouldReturnNotEmptyList() {
        List<Product> list = productService.getAllProducts();
        assertFalse(list.isEmpty());
    }

    @Test
    void testService_GetById_Found() {
        Product product = productService.getProductById(1L);
        assertNotNull(product);
        assertEquals(1L, product.getId());
    }

    @Test
    void testService_GetById_NotFound_ShouldThrowException() {
        assertThrows(RuntimeException.class, () -> productService.getProductById(99L));
    }

    @Test
    void testService_AddProduct_Success() {
        Product newProduct = new Product(null, "Mouse Wireless", 25.0, 50);
        Product saved = productService.addProduct(newProduct);
        assertNotNull(saved.getId());
    }

    @Test
    void testService_DeleteProduct_Success() {
        int initialSize = productService.getAllProducts().size();
        productService.deleteProduct(1L);
        int finalSize = productService.getAllProducts().size();
        assertEquals(initialSize - 1, finalSize);
    }


    @Test
    void testController_GetAll_ShouldReturnJsonArray_Http200() throws Exception {
        mockMvc.perform(get("/api/products").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void testController_GetById_NotFound_Http404() throws Exception {
        mockMvc.perform(get("/api/products/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testController_Post_Http201_WithIdInBody() throws Exception {
        Product p = new Product(null, "Keyboard RGB", 45.0, 20);
        String jsonContent = objectMapper.writeValueAsString(p);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonContent))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void testController_Delete_Http204() throws Exception {
        mockMvc.perform(delete("/api/products/2"))
                .andExpect(status().isNoContent());
    }
}
