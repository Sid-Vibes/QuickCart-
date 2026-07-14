package e_commerce.DTOresponse;

import java.util.List;

import org.springframework.data.domain.Page;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageResponseDTO<T> {
	
	
     private int pageNumber;
     private List<T> content;
     private int pageSize;
     private long totalElements;
     private int totalPages;
     private boolean first;
     private boolean last;
     private boolean hasNext;
     private boolean hasPrevious;
     
     
     public static <T> PageResponseDTO<T> fromPage(Page<T> page){
    	 return PageResponseDTO.<T>builder()
    			 .pageNumber(page.getNumber())
    			 .hasNext(page.hasNext())
    			 .hasPrevious(page.hasPrevious())
    			 .pageSize(page.getSize())
    			 .totalElements(page.getTotalElements())
    			 .last(page.isLast())
    			 .first(page.isFirst())
    			 .content(page.getContent())
    			 .build();
    			 
    			 
     }
}
