package com.employee.controller;


	
	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

	import com.employee.entity.Employee;
	import com.employee.service.EmployeeService; 

	@RestController
	@RequestMapping("/api/employees")
	@CrossOrigin("*")
	public class EmployeeController {

	    @Autowired
	    private EmployeeService service;

	    
	    @PostMapping
	    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee e) {
	        Employee savedEmployee = service.saveEmployee(e);
	        return ResponseEntity.ok(savedEmployee);
	    }
	        

	    
	    @GetMapping
	    public ResponseEntity<List<Employee>> getAllEmployees() {
	        return ResponseEntity.ok(service.getAllEmployees());
	    }

	    
	    @GetMapping("/{id}")
	    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
	        return ResponseEntity.ok(service.getEmployeeById(id));
	    }

	    
	    @PutMapping("/{id}")
	    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee emp) {
	        return ResponseEntity.ok(service.updateEmployee(id, emp));
	    }

	    
	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
	        service.deleteEmployee(id);
	        return ResponseEntity.ok("Employee Deleted Successfully");
	    }

}
