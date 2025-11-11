package main.chart;

import main.model.HealthData;
import org.jfree.chart.*;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

public class HealthChart {

    public static ChartPanel createChart(HealthData data, String metric) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (HealthData.Entry e : data.getEntries()) {
            double value = switch (metric) {
                case "Weight" -> e.weight;
                case "Steps" -> e.steps;
                case "Sleep" -> e.sleep;
                default -> 0;
            };
            dataset.addValue(value, metric, e.date);
        }

        JFreeChart chart = ChartFactory.createLineChart(
                metric + " Over Time",
                "Date",
                metric,
                dataset,
                PlotOrientation.VERTICAL,
                false, true, false
        );

        return new ChartPanel(chart);
    }
}
