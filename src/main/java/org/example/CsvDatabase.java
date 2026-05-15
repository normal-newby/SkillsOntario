package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvDatabase {
    private final String dataDir = "D:\\Projects\\SkillsOntario\\csvFiles\\";

    private String name;
    private String header;

    public CsvDatabase(String name, String header){
        this.name = dataDir + name + ".csv";
        this.header = header;
    }

    public List<String[]> readAll() throws IOException {
        List<String[]> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(name));
        br.readLine();

        String line;
        while((line = br.readLine()) != null){
            list.add(line.split(","));
        }

        return list;
    }

    public void writeAll(List<String> items) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(name));
        bw.write(header);
        bw.newLine();

        for (String item : items){
            bw.write(item);
            bw.newLine();
        }

        bw.close();
    }
}
