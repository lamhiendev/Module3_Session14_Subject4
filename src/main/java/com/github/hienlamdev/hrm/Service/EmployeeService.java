package com.github.hienlamdev.hrm.Service;

import com.github.hienlamdev.hrm.Entity.EmployeeCreateDTO;
import com.github.hienlamdev.hrm.Entity.Employee;
import com.github.hienlamdev.hrm.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final CloudinaryService cloudinaryService;

    public Employee createEmployee(EmployeeCreateDTO dto) {
        // 1. Upload ảnh lên Cloudinary nếu có
        String avatarUrl = null;
        if (dto.getAvatarFile() != null && !dto.getAvatarFile().isEmpty()) {
            avatarUrl = cloudinaryService.uploadImage(dto.getAvatarFile());
        }

        // 2. Chuyển DTO sang Entity
        Employee employee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .avatarUrl(avatarUrl)
                .build();

        // 3. Lưu vào Cơ sở dữ liệu
        return employeeRepository.save(employee);
    }
}
