package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Product;
import com.binhai.zhanhui.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 展品服务
 */
@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    public Product getProductById(Long id) {
        return productMapper.selectById(id);
    }

    public List<Product> getProductsByExhibitorId(Long exhibitorId) {
        return productMapper.selectByExhibitorId(exhibitorId);
    }

    public List<Product> getProductsByExhibitionId(Long exhibitionId) {
        return productMapper.selectByExhibitionId(exhibitionId);
    }

    public List<Product> searchProducts(Long exhibitorId, Long exhibitionId, String category) {
        return productMapper.selectByCondition(exhibitorId, exhibitionId, category);
    }

    @Transactional
    public Product createProduct(Product product) {
        productMapper.insert(product);
        return product;
    }

    @Transactional
    public Product updateProduct(Long id, Product product) {
        Product existing = productMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("展品不存在");
        }
        product.setId(id);
        productMapper.update(product);
        return product;
    }

    @Transactional
    public void deleteProduct(Long id) {
        productMapper.delete(id);
    }
}
