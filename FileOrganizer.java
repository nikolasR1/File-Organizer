import java.io.File;

public class FileOrganizer {
    public static void main(String[] args) {
        String folderPath = "test_files";
            if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("Invalid folder path.");
            return;
        }

        File[] files = folder.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isFile()) {
                String fileName = file.getName();
                int dotIndex = fileName.lastIndexOf('.');
                if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
                    String extension = fileName.substring(dotIndex + 1);
                    File extFolder = new File(folderPath + "\\" + extension.toUpperCase());
                    if (!extFolder.exists()) extFolder.mkdir();
                    file.renameTo(new File(extFolder, fileName));
                }
            }
        }

        System.out.println("Files have been organized by type.");
    }
}
