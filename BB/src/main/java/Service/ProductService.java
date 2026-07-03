package Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import Entity.ProductEntity;
@Service
public class ProductService {
	public List<ProductEntity> products=new ArrayList<>(Arrays.asList(new ProductEntity(1,100,"jhat"),new ProductEntity(2,200,"Aand")));
	
	public List<ProductEntity>getProd(){
		return products;
	}
}
