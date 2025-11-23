package ge.paso22.container;

import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ClassPathScanner {

  private static final String CLASS_FILE_SUFFIX = ".class";

  public static Set<Class<?>> getEveryClassForGivenPackage(String packageName) throws Exception {
    ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
    String path = packageName.replace('.', '/');
    Enumeration<URL> resources = classLoader.getResources(path);
    List<File> dirs = new ArrayList<>();
    while (resources.hasMoreElements()) {
      URL resource = resources.nextElement();

      URI uri = new URI(resource.toString());
      File file = new File(uri);

      if (!file.isDirectory()) {
        continue;
      }

      File[] files = file.listFiles();
      if (files == null) {
        continue;
      }

      dirs.addAll(List.of(files));
    }

    Set<Class<?>> classes = new HashSet<>();
    for (File directory : dirs) {
      classes.addAll(findClasses(directory, packageName));
    }

    return classes;
  }

  private static List<Class<?>> findClasses(File directory, String packageName) throws Exception {
    List<Class<?>> classes = new ArrayList<>();
    if (!directory.exists()) {
      return classes;
    }

    if (!directory.isDirectory()) {
      classes.add(createClassWithGivenPackageAndDirectory(packageName, directory, null, true));
      return classes;
    }

    File[] files = directory.listFiles();
    if (files == null) {
      return classes;
    }

    for (File file : files) {
      if (file.isDirectory()) {
        classes.addAll(findClasses(file, packageName + "." + file.getName()));
      } else if (file.getName().endsWith(CLASS_FILE_SUFFIX)) {
        classes.add(createClassWithGivenPackageAndDirectory(packageName, directory, file, false));
      }
    }

    return classes;
  }

  private static Class<?> createClassWithGivenPackageAndDirectory(
      String packageName, File directory, File file, boolean isDirectory)
      throws ClassNotFoundException {
    String className;

    if (isDirectory) {
      className =
          packageName + '.' + directory.getName().substring(0, directory.getName().length() - 6);
    } else {
      className =
          packageName
              + '.'
              + directory.getName()
              + "."
              + file.getName().substring(0, file.getName().length() - 6);
    }

    return Class.forName(className);
  }
}
