package springboot.demo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
@Controller
@RequestMapping("/api")
public class MyController {
	@Autowired
	ProductService service;
	@Autowired
	StudentService service2;
    @GetMapping("/display")
    public String displayProducts(Model model) {
        List<Product> products = service.showData();
        List<Student> students=service2.showData();
        model.addAttribute("students",students);
        model.addAttribute("products", products);
        return "index";   
    }
    @GetMapping("/new")
    public String newProduct(Model model)
    {
        model.addAttribute("product", new Product());
        return "new_Product";
    }

	@RequestMapping(value="/add", method=RequestMethod.POST)
	public String addData(@ModelAttribute("product") Product product) {
		service.saveMyData(product);
		return "redirect:/api/display";
	}
	
	
	@PostMapping("/save")
	public String save(@ModelAttribute("product") Product product)
	{
	    service.saveMyData(product);

	    return "redirect:/api/display";
	}
	
	
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable int id)
	{
	    service.deleteData(id);
	    return "redirect:/api/display";
	}
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable int id, Model model)
	{
	    Product p = service.getById(id);
	    model.addAttribute("product", p);
	    return "new_Product";
	}
	@GetMapping("/student/delete/{id}")
	public String deleteStudent(@PathVariable int id) {
		service2.deleteData(id);
		return "redirect:/api/display";
	}
	@GetMapping("/student/edit/{id}")
	public String editStudent(@PathVariable int id,
	                          Model model)
	{
	    Student s = service2.getById(id);

	    model.addAttribute("student", s);

	    return "student_form";
	}
	@PostMapping("/student/save")
	public String saveStudent(
	        @ModelAttribute("student")
	        Student student)
	{
	    service2.saveMyData(student);

	    return "redirect:/api/display";
	}

}
