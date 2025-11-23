package ge.paso22;

import ge.paso22.container.DIContext;
import ge.paso22.controller.StudentController;
import ge.paso22.domain.Student;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
  static void main() throws Exception {
    DIContext container = DIContext.createContextForPackage(Main.class);

    listAllStudents(container);
  }

  private static void listAllStudents(DIContext container) {
    StudentController studentController = container.getInstance(StudentController.class);

    if (studentController != null) {
      List<Student> students = studentController.getAllStudents();
      System.out.println(students);
    }
  }

  private static StudentController createStudentController(Set<Class<?>> serviceClasses)
      throws Exception {
    Set<Object> serviceInstances = new HashSet<>();
    for (Class<?> serviceClass : serviceClasses) {
      Constructor<?> constructor = serviceClass.getConstructor();
      constructor.setAccessible(true);
      Object serviceInstance = constructor.newInstance();
      serviceInstances.add(serviceInstance);
    }

    for (Object obj : serviceInstances) {
      for (Field field : obj.getClass().getDeclaredFields()) {
        Class<?> fieldType = field.getType();
        field.setAccessible(true);
        for (Object serviceInstanceToMatch : serviceInstances) {
          if (fieldType.isInstance(serviceInstanceToMatch)) {
            field.set(obj, serviceInstanceToMatch);
          }
        }
      }
    }

    for (Object serviceInstance : serviceInstances) {
      if (serviceInstance instanceof StudentController) {
        return (StudentController) serviceInstance;
      }
    }

    return null;
  }
}
