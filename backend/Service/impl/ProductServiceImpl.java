package e_commerce.Service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import e_commerce.DTOrequest.ProductRequestDTO;
import e_commerce.DTOrequest.ProductUpdateDTO;
import e_commerce.DTOresponse.PageResponseDTO;
import e_commerce.DTOresponse.ProductResponseDTO;
import e_commerce.Entity.Product;
import e_commerce.Exceptions.DuplicateResourceException;
import e_commerce.Exceptions.ResourceNotFoundException;
import e_commerce.Repository.ProductRepository;
import e_commerce.Service.ProductService;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService{
   
	 private  ProductRepository repo;
	 
	 
		public ProductServiceImpl(ProductRepository repo) {
			super();
			this.repo = repo;
		}
	 

	@Override
	public ProductResponseDTO getproductbySku(String sku) {
		// TODO Auto-generated method stub
		Optional<Product>opt=repo.findBySku(sku);
		if(opt.isPresent()) {
			return mapToProductResponseDTO(opt.get());
		}
		throw new ResourceNotFoundException("Product","sku",sku);
	}

	@Override
	public List<ProductResponseDTO> getAllproduct() {
		List<Product>products=repo.findAll();
		List<ProductResponseDTO> responseList=new ArrayList<>();
		for(Product product:products) {
			responseList.add(mapToProductResponseDTO(product));
		}
		return responseList;
	}

	@Override
	public PageResponseDTO<ProductResponseDTO> getAllproductPaginated(int page, int size, String sortby,
			String sortDir) {
		// TODO Auto-generated method stub
		Pageable pageable=createPageable(page, size, sortby, sortDir);
		Page<Product>productPage= repo.findAll(pageable);
		return mapToPageResponse(productPage);
	}

	@Override
	public List<ProductResponseDTO> getAvailableproducts() {
		List<Product>productList=repo.findByAvailableTrue();
		List<ProductResponseDTO> responseList=new ArrayList<>();
		for(Product product:productList) {
			responseList.add(mapToProductResponseDTO(product));
		}
		return responseList;	

	}

	@Override
	public List<ProductResponseDTO> getproductByPriceRange(double minPrice, double maxPrice) {
		// TODO Auto-generated method stub
		List<Product>productList=repo.findByPriceBetween(minPrice, maxPrice);
		List<ProductResponseDTO> responseList=new ArrayList<>();
		for(Product product:productList) {
			responseList.add(mapToProductResponseDTO(product));
		}
		return responseList;
	
	}

	@Override
	public PageResponseDTO<ProductResponseDTO> Serachproducts(int page, int size, String Keywords) {
		// TODO Auto-generated method stub
		 Pageable pageable=PageRequest.of(page, size);
		    Page<Product>productPage=repo.searchProducts(Keywords, pageable);
			return mapToPageResponse(productPage);

	}

	@Override
	public void updateStock(Long productid, Integer quantity) {
		Product product=findProductById(productid);
		int newQty=product.getStockQuantity()+quantity;
		if(newQty<0) {
			throw new IllegalArgumentException("Stock quantity cannot be negative, Current Stock:"+product.getStockQuantity());
		}
		product.setStockQuantity(newQty);
		repo.save(product);
	}

	@Override
	public List<ProductResponseDTO> getlowStockProduct(Integer threshold) {
		if(threshold<0) {
			throw new IllegalArgumentException("Threshold cannot be negative:"+threshold);
		}
		List<Product>productList=repo.findLowStockProducts(threshold);
		List<ProductResponseDTO> responseList=new ArrayList<>();
		for(Product product:productList) {
			responseList.add(mapToProductResponseDTO(product));
		}
		return responseList;
	}

	@Override
	public Boolean existsBySku(String sku) {
	    return repo.existsBysku(sku);
	}
	
	private Pageable createPageable(int page,int size,String sortBy,String sortDir) {
		Sort sort;
		if(sortDir.equalsIgnoreCase("desc"))
			sort=Sort.by(sortBy).descending();
		else
			sort=Sort.by(sortBy).ascending();
		
		return PageRequest.of(page, size,sort);
	}
	
	private ProductResponseDTO mapToProductResponseDTO(Product product) {
		return ProductResponseDTO.builder()
				.id(product.getId())
				.name(product.getName())
				.description(product.getDescription())
				.price(product.getPrice())
				.stockQuantity(product.getStockQuantity())
				.category(product.getCategory())
				.brand(product.getBrand())
				.imageUrl(product.getImageUrl())
				.sku(product.getSku())
				.available(product.getAvailable())
				.inStock(product.getStockQuantity()>0)
				.build();
				
	}
	
	private PageResponseDTO<ProductResponseDTO> mapToPageResponse(Page<Product>productPage) {
		List<ProductResponseDTO> products=new ArrayList<>();
		for(Product product:productPage.getContent()) {
			products.add(mapToProductResponseDTO(product));
		}
		
		return PageResponseDTO.<ProductResponseDTO>builder()
				.content(products)
				.pageNumber(productPage.getNumber())
				.pageSize(productPage.getSize())
				.totalElements(productPage.getTotalElements())
				.totalPages(productPage.getTotalPages())
				.first(productPage.isFirst())
				.last(productPage.isLast())
				.hasNext(productPage.hasNext())
				.hasPrevious(productPage.hasPrevious())
				.build();	
				
	}
	private Product findProductById(Long id) {
		Optional<Product>opt =repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		throw new ResourceNotFoundException("Product","id",id);
	}

	@Override
	public ProductResponseDTO updateProduct(Long id, ProductUpdateDTO productRequestDTO) {
		Product product=findProductById(id);
		if(productRequestDTO.getName()==null 
				&& productRequestDTO.getDescription()==null 
				&& productRequestDTO.getPrice()==null 
				&& productRequestDTO.getStockQuantity()==null
				&&productRequestDTO.getCategory()==null
				&&productRequestDTO.getBrand()==null
				&&productRequestDTO.getImageUrl()==null
				&&productRequestDTO.getSku()==null 
				&& productRequestDTO.getAvailable()==null) {
			throw new IllegalArgumentException("At least one field should be present for updation");
		}
		if(productRequestDTO.getName()!=null) {
			if(productRequestDTO.getName().isBlank()) {
				throw new IllegalArgumentException("Product name cannot be left blank");
			}
			product.setName(productRequestDTO.getName().trim());
		}
		if(productRequestDTO.getDescription()!=null) {
			if(productRequestDTO.getDescription().isBlank()) {
				throw new IllegalArgumentException("Product description cannot be left blank");
			}
			product.setDescription(productRequestDTO.getDescription().trim());
		}
		if(productRequestDTO.getPrice()!=null) {
			product.setPrice(productRequestDTO.getPrice());
		}
		if(productRequestDTO.getStockQuantity()!=null) {
			product.setStockQuantity(productRequestDTO.getStockQuantity());
		}
		if(productRequestDTO.getCategory()!=null) {
			if(productRequestDTO.getCategory().isBlank()) {
				throw new IllegalArgumentException("Product catgory cannot be left blank");
			}
			product.setCategory(productRequestDTO.getCategory().trim());
		}
		if(productRequestDTO.getBrand()!=null) {
			if(productRequestDTO.getBrand().isBlank()) {
				throw new IllegalArgumentException("Product brand cannot be left blank");
			}
			product.setBrand(productRequestDTO.getBrand().trim());
		}
		if(productRequestDTO.getImageUrl()!=null) {
			if(productRequestDTO.getImageUrl().isBlank()) {
				throw new IllegalArgumentException("Product ImageURL cannot be left blank");
			}
			product.setImageUrl(productRequestDTO.getImageUrl().trim());
		}
		if(productRequestDTO.getSku()!=null) {
			if(productRequestDTO.getSku().isBlank()) {
				throw new IllegalArgumentException("Product Sku cannot be left blank");
			}
			String sku=productRequestDTO.getSku();
			
			if(!sku.equals(product.getSku())&& repo.existsBysku(sku)) {
				throw new DuplicateResourceException("Product","sku",sku);
			}
			product.setSku(sku);
		}
		if(productRequestDTO.getAvailable()!=null) {
			product.setAvailable(productRequestDTO.getAvailable());
		}
		Product updatedProduct=repo.save(product);
		return mapToProductResponseDTO(updatedProduct);
	}


	@Override
	public ProductResponseDTO getproductbyId(Long id) {
		Product product=findProductById(id);
		return mapToProductResponseDTO(product);
	}


	@Override
	public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
		// TODO Auto-generated method stub
		if(productRequestDTO.getSku()!=null && repo.existsBysku(productRequestDTO.getSku())) {
			throw new DuplicateResourceException("Product", "sku",productRequestDTO.getSku());
		}
		Product product=Product.builder()
				.name(productRequestDTO.getName())
				.description(productRequestDTO.getDescription())
				.price(productRequestDTO.getPrice())
				.stockQuantity(productRequestDTO.getStockQuantity())
				.category(productRequestDTO.getCategory())
				.brand(productRequestDTO.getBrand())
				.imageUrl(productRequestDTO.getImageUrl())
				.sku(productRequestDTO.getSku())
				.available(productRequestDTO.getAvailable()!=null?productRequestDTO.getAvailable():true)
		        .build(); 
		Product savedProduct=repo.save(product);
		return mapToProductResponseDTO(savedProduct);

	}


	@Override
	public List<ProductResponseDTO> getProductsByCategory(String category) {
		// TODO Auto-generated method stub
		List<Product>productList=repo.findByCategoryIgnoreCase(category);
		List<ProductResponseDTO> responseList=new ArrayList<>();
		for(Product product:productList) {
			responseList.add(mapToProductResponseDTO(product));
		}
		return responseList;
	}


	
}
