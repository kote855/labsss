package ru.pokul.MySpringBoot2Dbase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.pokul.MySpringBoot2Dbase.entity.Student;
import ru.pokul.MySpringBoot2Dbase.model.ApiResponse;
import ru.pokul.MySpringBoot2Dbase.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MyController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<List<Student>>> allStudents() {
        List<Student> allStudents = studentService.getAllStudents();
        return ResponseEntity.ok(ApiResponse.ok("Найдено записей: " + allStudents.size(), allStudents));
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<ApiResponse<Student>> getStudent(@PathVariable("id") int id) {
        Student student = studentService.getStudent(id);
        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail("Студент с id = " + id + " не найден"));
        }
        return ResponseEntity.ok(ApiResponse.ok("Студент найден", student));
    }

    @PostMapping("/students")
    public ResponseEntity<ApiResponse<Student>> saveStudent(@RequestBody Student student) {
        student.setId(0);
        Student saved = studentService.saveStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Студент добавлен, id = " + saved.getId(), saved));
    }

    @PutMapping("/students")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@RequestBody Student student) {
        if (studentService.getStudent(student.getId()) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail("Студент с id = " + student.getId() + " не найден, изменение невозможно"));
        }
        Student updated = studentService.saveStudent(student);
        return ResponseEntity.ok(ApiResponse.ok("Студент изменен", updated));
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable("id") int id) {
        if (studentService.getStudent(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail("Студент с id = " + id + " не найден, удаление невозможно"));
        }
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.ok("Студент с id = " + id + " удален", null));
    }

}
