package io.github.SousaLJ.component;

import io.github.SousaLJ.annotation.Loga;

import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class CsvWriterComponent {

    @Loga
    public void escrever(
            String csv)
            throws Exception {

        Files.writeString(
                Path.of(
                        "saida.csv"
                ),
                csv
        );

        System.out.println(csv);
    }
}