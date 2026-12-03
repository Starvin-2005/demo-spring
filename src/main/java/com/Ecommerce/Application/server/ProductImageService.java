package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.ProductImage;

public interface ProductImageService {

	ProductImage saveProductImage(ProductImage image);

	List<ProductImage> getAllProductImages();

	ProductImage getProductImageById(Long id);

	ProductImage updateProductImage(Long id, ProductImage image);

	void deleteProductImage(Long id);
}
