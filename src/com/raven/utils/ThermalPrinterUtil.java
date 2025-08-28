/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.raven.utils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class ThermalPrinterUtil {

    public static void printToThermalPrinter(File file, String printerName) {
        try {
            if (!file.exists()) {
                System.err.println("File tidak ditemukan: " + file.getAbsolutePath());
                return;
            }

            // Load dan render halaman pertama PDF menjadi gambar
            PDDocument document = PDDocument.load(file);
            PDFRenderer pdfRenderer = new PDFRenderer(document);
            BufferedImage image = pdfRenderer.renderImageWithDPI(0, 203); // DPI 203 = 8 dot/mm
            document.close();

            // Cari printer
            PrintService selectedPrinter = null;

            if (printerName != null) {
                for (PrintService service : PrintServiceLookup.lookupPrintServices(null, null)) {
                    if (service.getName().toLowerCase().contains(printerName.toLowerCase())) {
                        selectedPrinter = service;
                        break;
                    }
                }
            } else {
                selectedPrinter = PrintServiceLookup.lookupDefaultPrintService();
            }

            if (selectedPrinter == null) {
                System.err.println("Printer tidak ditemukan: " + (printerName != null ? printerName : "default"));
                return;
            }

            // Atur ukuran kertas thermal (80mm = 3.15 inch = 226.8 pt)
            double paperWidth = 72 * 3.15; // 1 inch = 72 pt
            double paperHeight = image.getHeight() * (paperWidth / image.getWidth()); // agar tinggi menyesuaikan proporsi gambar

            Paper paper = new Paper();
            paper.setSize(paperWidth, paperHeight);
            paper.setImageableArea(0, 0, paperWidth, paperHeight);

            PageFormat pageFormat = new PageFormat();
            pageFormat.setOrientation(PageFormat.PORTRAIT);
            pageFormat.setPaper(paper);

            // Siapkan job printer
            PrinterJob job = PrinterJob.getPrinterJob();
            job.setPrintService(selectedPrinter);
            job.setPrintable(new Printable() {
                @Override
                public int print(Graphics graphics, PageFormat pf, int pageIndex) {
                    if (pageIndex > 0) return NO_SUCH_PAGE;

                    Graphics2D g2d = (Graphics2D) graphics;
                    g2d.translate(pf.getImageableX(), pf.getImageableY());

                    // Skala agar gambar pas ke lebar kertas
                    double scaleX = pf.getImageableWidth() / image.getWidth();
                    double scaleY = pf.getImageableHeight() / image.getHeight();
                    double scale = Math.min(scaleX, scaleY); // proporsional
                    g2d.scale(scale, scale);

                    g2d.drawImage(image, 0, 0, null);
                    return PAGE_EXISTS;
                }
            }, pageFormat);

            // Print!
            job.print();
            System.out.println("Struk berhasil dikirim ke printer: " + selectedPrinter.getName());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}