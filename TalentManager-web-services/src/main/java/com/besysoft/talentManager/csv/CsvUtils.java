package com.besysoft.talentManager.csv;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

final class CsvUtils {

    private CsvUtils() {}

    static void validateHeader(File csvFile, List<String> expected) throws IOException {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(csvFile), StandardCharsets.UTF_8))) {

            String header = br.readLine();
            if (header == null) {
                throw new IllegalArgumentException("El CSV está vacío: " + csvFile.getName());
            }

            String[] cols = header.split(",", -1);

            if (cols.length != expected.size()) {
                throw new IllegalArgumentException("Cabecera inválida. Esperado " + expected + " pero llegó " + Arrays.toString(cols));
            }
            for (int i = 0; i < cols.length; i++) {
                if (!expected.get(i).equals(cols[i])) {
                    throw new IllegalArgumentException("Cabecera inválida en columna " + (i+1) +
                            ". Esperado '" + expected.get(i) + "' y llegó '" + cols[i] + "'");
                }
            }
        }
    }
}
