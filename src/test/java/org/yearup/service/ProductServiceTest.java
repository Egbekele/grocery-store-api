package org.yearup.service;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;


@DataJpaTest
@Import(ProductService.class)
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)

public class ProductServiceTest

{
    @Autowired
    private ProductService productService;

    // Bug 1: search should return every product
    @Test
    public void search_withNoFilters_returnsEveryProduct()
    {
        List<Product> products = productService.search(null, null, null, null);

        assertEquals(12, products.size());
    }


    // Bug 2: changing the stock should save
    @Test
    public void update_savesTheNewStock()
    {
        Product original = productService.search(null, null, null, null).get(0);
        int id = original.getProductId();

        Product changes = new Product();
        changes.setName(original.getName());
        changes.setPrice(original.getPrice());
        changes.setCategoryId(original.getCategoryId());
        changes.setDescription(original.getDescription());
        changes.setSubCategory(original.getSubCategory());
        changes.setImageUrl(original.getImageUrl());
        changes.setFeatured(original.isFeatured());
        changes.setStock(7);
        productService.update(id, changes);

        assertEquals(7, productService.getById(id).getStock());

    }

}
