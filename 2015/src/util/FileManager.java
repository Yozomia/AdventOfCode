package util;

import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;

public class FileManager {
    private final String path;
    private final String filename;
    private BufferedReader br;
    private URL resourceUrl;

    public FileManager(Day day, Filename filename){
        this.path = day.getName();
        this.filename = filename.getName();
        this.resourceUrl = getClass().getClassLoader().getResource(this.getResourcePath());
        if (resourceUrl == null){
            throw new RuntimeException("Impossible to find file " + this.getResourcePath());
        }
    }

    public String getResourcePath(){
        return path + "/" + filename;
    }

    public BufferedReader getBufferedReader() {
        try {
            File currentFile = Paths.get(resourceUrl.toURI()).toFile();
            return new BufferedReader(new FileReader(currentFile));
        } catch (URISyntaxException | FileNotFoundException e) {
            throw new RuntimeException("Impossible to create BufferedReader : ", e);
        }
    }
}
