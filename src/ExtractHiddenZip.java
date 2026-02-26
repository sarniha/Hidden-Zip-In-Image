import java.io.*;

public class ExtractHiddenZip{

    public static void main(String[] args) throws IOException {

        File inputFile = new File("hidden_image.jpg");
        File outputFile = new File("extracted.zip");

        FileInputStream fis = new FileInputStream(inputFile);
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        int b;
        while ((b = fis.read()) != -1) {
            buffer.write(b);
        }
        fis.close();

        byte[] fileBytes = buffer.toByteArray();

        
        byte[] zipHeader = {0x50, 0x4B, 0x03, 0x04};

        int startIndex = -1;

        
        for (int i = 0; i < fileBytes.length - 3; i++) {
            if (fileBytes[i] == zipHeader[0] &&
                fileBytes[i+1] == zipHeader[1] &&
                fileBytes[i+2] == zipHeader[2] &&
                fileBytes[i+3] == zipHeader[3]) {

                startIndex = i;
                break;
            }
        }

        if (startIndex == -1) {
            System.out.println("No hidden ZIP found.");
            return;
        }

        
        FileOutputStream fos = new FileOutputStream(outputFile);
        fos.write(fileBytes, startIndex, fileBytes.length - startIndex);
        fos.close();

        System.out.println("ZIP extracted successfully!");
    }
}