package main.model;

import java.io.*;
import java.util.*;

public class HealthData {
    private static final String DATA_FILE = "src/data/health_data.csv";

    public static class Entry {
        public String date;
        public double weight;
        public int steps;
        public double sleep;

        public Entry(String date, double weight, int steps, double sleep) {
            this.date = date;
            this.weight = weight;
            this.steps = steps;
            this.sleep = sleep;
        }
    }

    private final List<Entry> entries = new ArrayList<>();

    public HealthData() {
        loadData();
    }

    public void addEntry(String date, double weight, int steps, double sleep) {
        entries.add(new Entry(date, weight, steps, sleep));
        saveData();
    }

    public List<Entry> getEntries() {
        return entries;
    }

    private void loadData() {
        entries.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty() || line.startsWith("Date")) continue;
                String[] p = line.split(",");
                entries.add(new Entry(p[0], Double.parseDouble(p[1]),
                        Integer.parseInt(p[2]), Double.parseDouble(p[3])));
            }
        } catch (IOException e) {
            System.out.println("No data file found, creating a new one.");
        }
    }

    private void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(DATA_FILE))) {
            pw.println("Date,Weight,Steps,Sleep");
            for (Entry e : entries) {
                pw.printf("%s,%.1f,%d,%.1f%n", e.date, e.weight, e.steps, e.sleep);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
