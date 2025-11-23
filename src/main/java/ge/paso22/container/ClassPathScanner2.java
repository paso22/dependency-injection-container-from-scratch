//package ge.paso22;
//
//import java.io.File;
//import java.io.IOException;
//import java.net.URI;
//import java.net.URL;
//import java.util.ArrayList;
//
//public class ClassPathScanner2 {
//
//  public static ArrayList<String> getClassNamesFromPackage(String packageName) throws IOException {
//    ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
//    URL packageURL;
//    ArrayList<String> names = new ArrayList<>();
//
//    packageName = packageName.replace(".", "/");
//    packageURL = classLoader.getResource(packageName);
//
//    URI uri = new URI(packageURL.toString());
//    File folder = new File(uri.getPath());
//    // won't work with path which contains blank (%20)
//    // File folder = new File(packageURL.getFile());
//    File[] contenuti = folder.listFiles();
//    String entryName;
//    for (File actual : contenuti) {
//      entryName = actual.getName();
//      entryName = entryName.substring(0, entryName.lastIndexOf('.'));
//      names.add(entryName);
//    }
//
//    return names;
//  }
//}
