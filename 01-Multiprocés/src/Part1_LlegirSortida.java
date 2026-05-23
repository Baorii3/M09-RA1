import java.io.*;

public class Part1_LlegirSortida {
    public static void main(String[] args) {
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());
        System.out.println("=== Contingut del directori ===");

        ProcessBuilder pb = new ProcessBuilder(SO.llistarFitxers());
        pb.directory(new java.io.File("."));
        pb.redirectErrorStream(true);

        try {
            Process p = pb.start();
            try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String line;
                while ((line = r.readLine()) != null) {
                    System.out.println(line);
                }
            }
            int code = p.waitFor();
            System.out.println();
            System.out.println("El procés ha acabat amb codi: " + code);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
