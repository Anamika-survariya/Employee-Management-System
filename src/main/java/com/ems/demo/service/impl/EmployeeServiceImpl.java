package com.ems.demo.service.impl;

import com.ems.demo.dto.EmployeeDto;
import com.ems.demo.entity.Employee;
import com.ems.demo.mapper.EmployeeMapper;
import com.ems.demo.repository.EmployeeRepository;
import com.ems.demo.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.hibernate.internal.build.AllowNonPortable;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);

        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }
}
