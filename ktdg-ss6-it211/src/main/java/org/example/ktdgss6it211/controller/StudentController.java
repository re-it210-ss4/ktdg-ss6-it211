package org.example.ktdgss6it211.controller;

import jakarta.validation.Valid;
import org.example.ktdgss6it211.entity.User;
import org.example.ktdgss6it211.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;


    // 1. GET: Lấy tất cả
    @GetMapping
    public ResponseEntity<List<User>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // 2. GET: Lấy theo ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 3. POST: Thêm mới
    @PostMapping
    public ResponseEntity<User> createProduct(@Valid @RequestBody User student) {
        User savedStudent = studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }


    // 4. PUT: Cập nhật toàn bộ sản phẩm
    @PutMapping("/{id}")
    public ResponseEntity<User> updateFullStudent(
            @PathVariable Long id,
            @Valid @RequestBody User studentDetails) {

        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        studentDetails.setId(id);
        User updatedStudent = studentRepository.save(studentDetails);
        return ResponseEntity.ok(updatedStudent);
    }

    // 5. PATCH: Cập nhật một phần
    @PatchMapping("/{id}")
    public ResponseEntity<User> updatePartialStudent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {

        Optional<User> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404
        }

        User student = optionalStudent.get();

        if (updates.containsKey("name")) {
            student.setFullName((String) updates.get("name"));
        }
        if (updates.containsKey("email")) {
            student.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("price")) {
            Object gpaObj = updates.get("price");
            double gpa = (gpaObj instanceof Integer) ? ((Integer) gpaObj).doubleValue() : (Double) gpaObj;
            student.setGpa(gpa);
        }

        User savedStudent = studentRepository.save(student);
        return ResponseEntity.ok(savedStudent);
    }

    // 6. DELETE: Xóa sản phẩm
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}