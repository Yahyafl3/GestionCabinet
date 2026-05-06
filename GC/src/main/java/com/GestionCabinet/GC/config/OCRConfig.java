package com.GestionCabinet.GC.config;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OCRConfig {

    @Bean
    public Tesseract tesseract() {

        Tesseract tesseract = new Tesseract();

        // chemin vers tessdata
        tesseract.setDatapath("src/main/resources/tessdata");

        // langue
        tesseract.setLanguage("fra");

        return tesseract;
    }
}