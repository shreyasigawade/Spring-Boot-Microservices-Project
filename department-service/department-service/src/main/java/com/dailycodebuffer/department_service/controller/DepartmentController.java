package com.dailycodebuffer.department_service.controller;

import com.dailycodebuffer.department_service.client.EmployeeClient;
import com.dailycodebuffer.department_service.model.Department;
import com.dailycodebuffer.department_service.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentRepository departmentRepository;
    private Logger Logger = java.util.logging.Logger.getLogger(DepartmentController.class.getName());

    @Autowired
    private EmployeeClient employeeClient;

    @PostMapping()
    public Department addDepartment(@RequestBody Department department) {
        Logger.info("Inside addDepartment of DepartmentController");
        return departmentRepository.addDepartment(department);
    }

    @GetMapping
    public List<Department> findAll() {
        Logger.info("Department find");
        return departmentRepository.findAll();
    }


    @GetMapping("/{id}")
    public Department findById(@PathVariable Long id) {
        Logger.info("Department find: id={}");
        return departmentRepository.findById(id);
    }


    @GetMapping("/with-employees")
    public List<Department> findAllWithEmployees() {
        Logger.info("Department find");
        List<Department> departments
                = departmentRepository.findAll();
        departments.forEach(department ->
                department.setEmployees(
                        employeeClient.findByDepartment(department.getId())));
        return  departments;
    }


}
