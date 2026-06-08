package springboot.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	@Autowired
	ProductRepo repo;
	public List<Product> showData(){
		return repo.findAll();
	}
	public Product saveMyData(Product p){
		return repo.save(p);
	}
	public Product getById(int id)
	{
	    return repo.findById(id).get();
	}

	public void deleteData(int id)
	{
	    repo.deleteById(id);
	}
}
