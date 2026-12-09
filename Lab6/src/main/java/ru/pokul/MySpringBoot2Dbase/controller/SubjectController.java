package ru.pokul.MySpringBoot2Dbase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.pokul.MySpringBoot2Dbase.entity.Subject;
import ru.pokul.MySpringBoot2Dbase.model.ApiResponse;
import ru.pokul.MySpringBoot2Dbase.service.SubjectService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping("/subjects")
    public ResponseEntity<ApiResponse<List<Subject>>> allSubjects() {
        List<Subject> allSubjects = subjectService.getAllSubjects();
        return ResponseEntity.ok(ApiResponse.ok("Найдено записей: " + allSubjects.size(), allSubjects));
    }

    @GetMapping("/subjects/{id}")
    public ResponseEntity<ApiResponse<Subject>> getSubject(@PathVariable("id") int id) {
        Subject subject = subjectService.getSubject(id);
        if (subject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail("Дисциплина с id = " + id + " не найдена"));
        }
        return ResponseEntity.ok(ApiResponse.ok("Дисциплина найдена", subject));
    }

    @PostMapping("/subjects")
    public ResponseEntity<ApiResponse<Subject>> saveSubject(@RequestBody Subject subject) {
        subject.setId(0);
        Subject saved = subjectService.saveSubject(subject);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Дисциплина добавлена, id = " + saved.getId(), saved));
    }

    @PutMapping("/subjects")
    public ResponseEntity<ApiResponse<Subject>> updateSubject(@RequestBody Subject subject) {
        if (subjectService.getSubject(subject.getId()) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail("Дисциплина с id = " + subject.getId() + " не найдена, изменение невозможно"));
        }
        Subject updated = subjectService.saveSubject(subject);
        return ResponseEntity.ok(ApiResponse.ok("Дисциплина изменена", updated));
    }

    @DeleteMapping("/subjects/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSubject(@PathVariable("id") int id) {
        if (subjectService.getSubject(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.fail("Дисциплина с id = " + id + " не найдена, удаление невозможно"));
        }
        subjectService.deleteSubject(id);
        return ResponseEntity.ok(ApiResponse.ok("Дисциплина с id = " + id + " удалена", null));
    }

}
