package org.dromara.common.xdocreport.tools;



import com.aspose.words.Document;
import com.aspose.words.FontSettings;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.List;


/**
 * <b>pdf工具</b>
 * @author XSX
 */
@Component
public class PdfTools {

    public void convertDocxToPdf(String inputPath, String outputPath) throws IOException {

        try {
            File outputFile = new File(outputPath);
            // 检查并创建输出路径的目录
            if (!outputFile.getParentFile().exists()) {
                boolean mkdirsSuccess = outputFile.getParentFile().mkdirs();
                if (!mkdirsSuccess) {
                    throw new IOException("Failed to create output directory: " + outputFile.getParentFile().getAbsolutePath());
                }
            }
            //判断是Linux系统过的时候执行这段代码

            if (System.getProperty("os.name").toLowerCase().contains("linux")) {
                FontSettings defaultInstance = FontSettings.getDefaultInstance();
                defaultInstance.setFontsFolders(new String[]{"/usr/share/fonts/song","/usr/share/fonts/arial","/usr/share/fonts/yahei"},true);
            }

            Document document = new Document(inputPath);
            document.save(outputPath,com.aspose.words.SaveFormat.PDF);
            document.cleanup();


            System.out.println("success");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static void getPdfResponse(String inputPath, HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
//        response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        File file = new File(inputPath);
        response.setHeader("Content-Disposition", "inline; filename=" + file.getName());
        if (file.exists()) {
            FileInputStream in = new FileInputStream(file);
            OutputStream out = response.getOutputStream();
            byte[] b = new byte[1024 * 5];
            int n;
            while ((n = in.read(b)) != -1) {
                out.write(b, 0, n);
            }
            out.flush();
            in.close();
            out.close();
        }

    }

    /**
     * 合并pdf文件并输出
     * @param inputFiles
     * @param outputPath
     * @throws FileNotFoundException
     */
    public void mergePdfFiles(List<String> inputFiles, String outputPath) throws IOException {
        File outputFile = new File(outputPath);
        // 检查并创建输出路径的目录
        if (!outputFile.getParentFile().exists()) {
            boolean mkdirsSuccess = outputFile.getParentFile().mkdirs();
            if (!mkdirsSuccess) {
                throw new IOException("Failed to create output directory: " + outputFile.getParentFile().getAbsolutePath());
            }
        }

        PDFMergerUtility merger = new PDFMergerUtility();
        for (String filePath : inputFiles) {
            merger.addSource(new File(filePath));
        }
        // 设置输出路径
        merger.setDestinationFileName(outputPath);

        // 使用临时文件存储策略（减少内存占用）
        merger.mergeDocuments(MemoryUsageSetting.setupTempFileOnly());

        System.out.println("PDF合并成功！输出路径: " + outputPath);

    }


}
