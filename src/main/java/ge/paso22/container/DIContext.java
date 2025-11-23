package ge.paso22.container;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public final class DIContext {

  private final Set<Object> instances = new HashSet<>();

  private DIContext(Collection<Class<?>> classes) throws Exception {
    createInstances(classes);
    wireDependencies();
  }

  public static DIContext createContextForPackage(Class<?> rootClazz) throws Exception {
    String packageName = rootClazz.getPackage().getName();
    Set<Class<?>> classes = ClassPathScanner.getEveryClassForGivenPackage(packageName);
    Set<Class<?>> serviceClasses = getAllMarkedClasses(classes);

    return new DIContext(serviceClasses);
  }

  @SuppressWarnings("unchecked")
  public <T> T getInstance(Class<T> type) {
    for (Object instance : instances) {
      if (type.isInstance(instance)) {
        return (T) instance;
      }
    }

    return null;
  }

  private void createInstances(Collection<Class<?>> classes) throws Exception {
    System.out.println("Creating instances for given classes");
    for (Class<?> clazz : classes) {
      Constructor<?> constructor = clazz.getConstructor();
      constructor.setAccessible(true);
      Object instance = constructor.newInstance();

      instances.add(instance);
    }
  }

  private void wireDependencies() throws Exception {
    System.out.println("Wiring dependencies for created instances");
    for (Object instance : instances) {
      for (Field field : instance.getClass().getDeclaredFields()) {
        if (!isInjectable(field)) {
          continue;
        }

        for (Object dependency : instances) {
          if (field.getType().isInstance(dependency)) {
            field.setAccessible(true);
            field.set(instance, dependency);
          }
        }
      }
    }
  }

  private static Set<Class<?>> getAllMarkedClasses(Set<Class<?>> classes) {
    Set<Class<?>> serviceClasses = new HashSet<>();

    for (Class<?> clazz : classes) {
      if (clazz.isAnnotationPresent(Service.class)) {
        serviceClasses.add(clazz);
      }
    }

    return serviceClasses;
  }

  private boolean isInjectable(Field field) {
    return field.isAnnotationPresent(Injectable.class);
  }
}
