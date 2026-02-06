package com.example.project.baitap8;


import com.example.project.baitap3.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repo;

    public List<Employee> getAll() { return repo.findAll(); }
    public void save(Employee emp) { repo.save(emp); }
    public void delete(int id) { repo.deleteById(id); }
    public Employee getById(int id) { return repo.findById(id).orElse(null); }
}