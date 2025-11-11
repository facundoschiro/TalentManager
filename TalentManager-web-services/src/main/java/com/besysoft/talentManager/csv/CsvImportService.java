package com.besysoft.talentManager.csv;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;
import java.io.File;

@Service
@RequiredArgsConstructor
@Slf4j
public class CsvImportService {

    @PersistenceContext
    private final EntityManager em;

    private static final java.util.List<String> EXPECTED_HEADER = java.util.Arrays.asList(
            "tiempo","idUsuario","nombre","apellido","numeroDeTarjeta",
            "dispositivo","puntoDelEvento","verificacion","estado","evento","notas"
    );

    @Transactional(rollbackFor = Exception.class)
    public long importEventAccesFromCsv(File csvFile) throws Exception {
        if (!csvFile.exists()) {
            throw new IllegalArgumentException("No existe el archivo: " + csvFile.getAbsolutePath());
        }

        CsvUtils.validateHeader(csvFile, EXPECTED_HEADER);

        javax.persistence.FlushModeType prev = em.getFlushMode();
        em.setFlushMode(javax.persistence.FlushModeType.COMMIT);
        try {
            File baseDir = csvFile.getParentFile();
            besy.commons.jpa.util.csvloader.CSVLoaderUtil.loadFromCSV(
                    com.besysoft.talentManager.entity.EventAcces.class,
                    baseDir.getAbsolutePath(),
                    em
            );
            em.flush();
        } finally {
            em.setFlushMode(prev);
        }

        Long count = em.createQuery("SELECT COUNT(e) FROM EventAcces e", Long.class).getSingleResult();
        return count;
    }

}
