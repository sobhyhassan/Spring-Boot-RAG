package com.sobhy.rag_assignment.service;

import com.sobhy.rag_assignment.exception.DocumentParsingException;
import com.sobhy.rag_assignment.exception.UnsupportedFileTypeException;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class DocumentParserService {

    public String parse(MultipartFile file) {

        String fileName = file.getOriginalFilename();

        if (fileName == null) {
            throw new UnsupportedFileTypeException("Invalid file name");
        }

        if (fileName.toLowerCase().endsWith(".txt")) {
            return parseTxt(file);
        }

        if (fileName.toLowerCase().endsWith(".pdf")) {
            return parsePdf(file);
        }

        throw new UnsupportedFileTypeException(
                "Only PDF and TXT files are supported"
        );
    }

    private String parseTxt(MultipartFile file) {

        try {
            return new String(
                    file.getBytes(),
                    StandardCharsets.UTF_8
            );

        } catch (IOException e) {

            throw new DocumentParsingException(
                    "Failed to parse TXT file",
                    e
            );
        }
    }

    private String parsePdf(MultipartFile file) {

        try (var document =
                     Loader.loadPDF(file.getBytes())) {

            PDFTextStripper stripper =
                    new PDFTextStripper();

            return stripper.getText(document);

        } catch (IOException e) {

            throw new DocumentParsingException(
                    "Failed to parse PDF file",
                    e
            );
        }
    }
}