package e_commerce.Service;

import java.util.List;

import e_commerce.DTOrequest.ProductRequestDTO;
import e_commerce.DTOrequest.ProductUpdateDTO;
import e_commerce.DTOresponse.PageResponseDTO;
import e_commerce.DTOresponse.ProductResponseDTO;

public interface ProductService {
  
	public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);
	
	public ProductResponseDTO getproductbyId(Long id);
	
	
	public ProductResponseDTO getproductbySku(String sku);
	
    public List<ProductResponseDTO>getAllproduct();
    
    public PageResponseDTO<ProductResponseDTO>getAllproductPaginated(int page, int size,String sortby,String sortDir);
    
    public List<ProductResponseDTO>getAvailableproducts();
    
    public List<ProductResponseDTO>getproductByPriceRange(double minPrice, double maxPrice);
    
    public PageResponseDTO<ProductResponseDTO>Serachproducts(int page, int size,String Keywords);
	
    public void updateStock(Long productid,Integer quantity);
    
    public List<ProductResponseDTO>getlowStockProduct(Integer threshold);
    
    public Boolean existsBySku(String sku);
    
    public List<ProductResponseDTO> getProductsByCategory(String category);
    
    public ProductResponseDTO updateProduct(Long id, ProductUpdateDTO productRequestDTO);
}
