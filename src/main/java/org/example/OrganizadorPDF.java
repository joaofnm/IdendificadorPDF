import java.io.File;
import java.io.FilenameFilter;
import java.util.Calendar;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;

public class OrganizadorPDF {
    public static void main(String[] args) {
        // Pasta de origem
        String home = System.getProperty("user.home");
        File pastaOrigem = new File(home + "/Downloads");

        // Filtro para pegar só .pdf
        File[] arquivosPDF = pastaOrigem.listFiles((dir, nome) -> nome.toLowerCase().endsWith(".pdf"));
        // se o vetor arquivosPDF for vasiu ou o tamanho do vetor arquivosPDF for 0 não tem nehum arquivo em pdf
        if (arquivosPDF == null || arquivosPDF.length == 0) {
            System.out.println("Nenhum PDF encontrado.");
            return;
        }

        System.out.println("Encontrados " + arquivosPDF.length + " PDFs:");

        for (File pdf : arquivosPDF) {
            try {
                // Carrega o PDF usando Loader (PDFBox 3.x)
                PDDocument doc = Loader.loadPDF(pdf);

                // Pega informações do documento
                PDDocumentInformation info = doc.getDocumentInformation();
                // pega o titulo do pdf o nome do arquivo
                String titulo = info.getTitle();
                if (titulo == null || titulo.isEmpty()) {
                    titulo = "Sem título";
                }
                // pega a quantidade de pagias que o arquivo possui
                int paginas = doc.getNumberOfPages();

                // Data de criação
                Calendar dataCriacao = info.getCreationDate();
                String dataStr = "Data não disponível";
                if (dataCriacao != null) {
                    dataStr = dataCriacao.get(Calendar.DAY_OF_MONTH) + "/" +
                            (dataCriacao.get(Calendar.MONTH) + 1) + "/" +
                            dataCriacao.get(Calendar.YEAR);
                }

                System.out.println("📄 " + pdf.getName() +
                        " | Título: " + titulo +
                        " | Páginas: " + paginas +
                        " | Data: " + dataStr);

                doc.close();

            } catch (Exception e) {
                System.out.println("❌ Erro ao ler " + pdf.getName() + ": " + e.getMessage());
            }
        }
    }
}