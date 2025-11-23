package ge.paso22.service;

import ge.paso22.container.Service;
import ge.paso22.domain.Student;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceBean implements StudentService {

  private static final List<Student> students = new ArrayList<>();

  static {
    Student student1 = new Student(1L, "John", "Doe", 3.3, 3, "ESM");
    Student student2 = new Student(2L, "Ann", "Arnold", 3.8, 2, "MACS");

    students.add(student1);
    students.add(student2);
  }

  @Override
  public List<Student> getAllStudents() {
    return students;
  }
}
