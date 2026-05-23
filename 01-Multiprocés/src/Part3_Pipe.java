import java.io.*;

public class Part3_Pipe {
    public static void main(String[] args) {
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());

        ProcessBuilder pb1 = new ProcessBuilder(SO.llistarFitxers());
        File srcDir = new File("src");
        if (!srcDir.isDirectory()) {
            srcDir = new File("01-Multiprocés/src");
        }
        if (!srcDir.isDirectory()) {
            srcDir = new File(".");
        }
        System.out.println("Usant directori: " + srcDir.getAbsolutePath());
        pb1.directory(srcDir);
        pb1.redirectErrorStream(true);

        ProcessBuilder pb2 = new ProcessBuilder(SO.filtrar(".java"));
        pb2.redirectErrorStream(true);

        try {
            Process p1 = pb1.start();
            Process p2 = pb2.start();

            Thread pipeThread = new Thread(() -> {
                try (InputStream in = p1.getInputStream(); OutputStream out = p2.getOutputStream()) {
                    byte[] buf = new byte[8192];
                    int r;
                    while ((r = in.read(buf)) != -1) {
                        out.write(buf, 0, r);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            pipeThread.start();

            try (BufferedReader r = new BufferedReader(new InputStreamReader(p2.getInputStream()))) {
                String line;
                while ((line = r.readLine()) != null) {
                    System.out.println(line);
                }
            }

            pipeThread.join();
            System.out.println();
            System.out.println("Pipeline completat.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
