package cp2Project;
import java.util.ArrayList;
import java.util.List;
public class KNNClassifier implements Classifier{
	private ArrayList<FlowerObservation> dataset;
	public KNNClassifier(List<FlowerObservation> records) {
        if (records == null || records.size() < 9) {
            throw new IllegalArgumentException("Reference dataset must contain at least 9 records.");
        }
        dataset = new ArrayList<FlowerObservation>();
        for (int i = 0; i < records.size(); i++) {
            FlowerObservation obs = records.get(i);
            if (obs == null) {
                throw new IllegalArgumentException("Dataset cannot contain null observations.");
            }
            dataset.add(obs);
        }
    }
	public double computeDistance(FlowerObservation a, FlowerObservation b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Observations cannot be null.");
        }
        double diffLength = a.getPetalLength() - b.getPetalLength();
        double diffWidth = a.getPetalWidth() - b.getPetalWidth();
        return Math.sqrt((diffLength * diffLength) + (diffWidth * diffWidth));
    }
	public String classify(FlowerObservation newFlower) {
        if (newFlower == null) {
            throw new IllegalArgumentException("Cannot classify a null observation.");
        }
        ArrayList<Double> distances = new ArrayList<Double>();
        for (int i = 0; i < dataset.size(); i++) {
            double d = computeDistance(newFlower, dataset.get(i));
            distances.add(d);
        }
        int idx1 = -1;
        double min1 = Double.MAX_VALUE;
        for (int i = 0; i < distances.size(); i++) {
            if (distances.get(i) < min1) {
                min1 = distances.get(i);
                idx1 = i;
            }
        }

        int idx2 = -1;
        double min2 = Double.MAX_VALUE;
        for (int i = 0; i < distances.size(); i++) {
            if (i != idx1 && distances.get(i) < min2) {
                min2 = distances.get(i);
                idx2 = i;
            }
        }

        int idx3 = -1;
        double min3 = Double.MAX_VALUE;
        for (int i = 0; i < distances.size(); i++) {
            if (i != idx1 && i != idx2 && distances.get(i) < min3) {
                min3 = distances.get(i);
                idx3 = i;
            }
        }
        String sp1 = dataset.get(idx1).getSpecies();
        String sp2 = dataset.get(idx2).getSpecies();
        String sp3 = dataset.get(idx3).getSpecies();

        int votes1 = 1;
        if (sp1.equals(sp2)) {
            votes1++;
        }
        if (sp1.equals(sp3)) {
            votes1++;
        }

        int votes2 = 1;
        if (sp2.equals(sp1)) {
            votes2++;
        }
        if (sp2.equals(sp3)) {
            votes2++;
        }
        if (votes1 >= 2) {
            return sp1;
        }
        if (votes2 >= 2) {
            return sp2;
        }
        return sp1;
	}
}
