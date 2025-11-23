package ge.paso22.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import ge.paso22.domain.Student;
import ge.paso22.service.StudentService;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

  private StudentController studentController;

  @Mock private StudentService studentService;

  @BeforeEach
  void setUp() {
    studentController = new StudentController();
    studentController.setStudentService(studentService);
  }

  @Test
  void getAllStudents() {
    when(studentService.getAllStudents())
        .thenReturn(List.of(new Student(1L, "Name", "lastName", 3.7, 2, "MACS")));

    List<Student> students = studentController.getAllStudents();

    assertEquals(1, students.size());
  }
}
