package ge.paso22.controller;

import ge.paso22.container.Injectable;
import ge.paso22.container.Service;
import ge.paso22.domain.Student;
import ge.paso22.service.StudentService;
import java.util.List;

@Service
public class StudentController {

  @Injectable private StudentService studentService;

  //  public StudentController(StudentService studentService) {
  //    this.studentService = studentService;
  //  }

  public void setStudentService(StudentService studentService) {
    this.studentService = studentService;
  }

  public List<Student> getAllStudents() {
    return studentService.getAllStudents();
  }
}
