package springboot.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class StudentService {
	@Autowired
	StudentRepo repo;
	public List<Student> showData(){
		return repo.findAll();
	}
	public Student saveMyData(Student s){
		return repo.save(s);
	}
	public Student getById(int id) {
		return repo.findById(id).get();
	}
	public void deleteData(int id) {
		repo.deleteById(id);
	}
}
