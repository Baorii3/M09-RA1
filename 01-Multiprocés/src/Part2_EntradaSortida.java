import java.io.*;

public class Part2_EntradaSortida {
    public static void main(String[] args) {
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());
        System.out.println("Enviem al procés 'sort':");

        ProcessBuilder pb = new ProcessBuilder(SO.ordenar());
        pb.redirectErrorStream(true);

        String[] fruites = {"plàtan", "poma", "albergínia", "cireres", "maduixa"};

        try {
            Process p = pb.start();

            try (PrintWriter pw = new PrintWriter(new OutputStreamWriter(p.getOutputStream()), true)) {
                for (String f : fruites) {
                    pw.println(f);
                }
            }

            System.out.println();
            try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String line;
                while ((line = r.readLine()) != null) {
                    System.out.println("-> " + line);
                }
            }

            int code = p.waitFor();
            System.out.println();
            System.out.println("Resposta del procés 'sort' (ordenat):");
            System.out.println();
            System.out.println("Codi de retorn: " + code);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
