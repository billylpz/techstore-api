package com.billy.techstore.order.service.impl;

import com.billy.techstore.order.dto.OrderDto;
import com.billy.techstore.order.dto.OrderItemDto;
import com.billy.techstore.order.service.PdfOrderService;
import com.lowagie.text.*; 
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.stream.Stream;

@Service
public class PdfOrderServiceImpl implements PdfOrderService {

    @Override
    public byte[] generateOrderPdf(OrderDto order) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Fuente para el título
            Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
            fontTitle.setSize(18);

            Paragraph title = new Paragraph("Comprobante de Pedido - TechStore", fontTitle);
            title.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph(" ")); // Espacio en blanco

            // Información del Cliente
            document.add(new Paragraph("Cliente: " + order.getName() + " " + order.getLastname()));
            document.add(new Paragraph("Documento: " + order.getDocument()));
            document.add(new Paragraph("Teléfono: " + order.getPhoneNumber()));
            document.add(new Paragraph("Email: " + order.getEmail()));
            document.add(new Paragraph("Dirección: " + order.getShippingAddress() + ", " + order.getShippingDistrict()));
            document.add(new Paragraph("Referencia: " + order.getShippingAditionalInfo()));
            document.add(new Paragraph("Fecha: " + order.getCreatedAt()));
            document.add(new Paragraph(" "));

            // Crear Tabla para productos
            PdfPTable table = new PdfPTable(4); // 4 columnas
            table.setWidthPercentage(100);

            // Cabeceras de la tabla
            Stream.of("Producto", "Cantidad", "Precio Unit.", "Subtotal")
                    .forEach(columnTitle -> {
                        PdfPCell header = new PdfPCell();
                        header.setBackgroundColor(java.awt.Color.LIGHT_GRAY);
                        header.setBorderWidth(2);
                        header.setPhrase(new Phrase(columnTitle));
                        table.addCell(header);
                    });

            // Filas de productos
            for (OrderItemDto item : order.getOrderItems()) {
                table.addCell(item.getProduct().getName());
                table.addCell(String.valueOf(item.getQuantity()));
                table.addCell("S/. " + String.format("%.2f", item.getPrice()));
                table.addCell("S/. " + String.format("%.2f", item.getSubTotalAmount()));
            }

            document.add(table);

            // Total final
            Paragraph total = new Paragraph("\nTotal a Pagar: S/. " + String.format("%.2f", order.getTotalAmount()), fontTitle);
            total.setAlignment(Paragraph.ALIGN_RIGHT);
            document.add(total);

            document.close();
        } catch (DocumentException e) {
            e.printStackTrace();
        }

        return out.toByteArray();
    }
}
