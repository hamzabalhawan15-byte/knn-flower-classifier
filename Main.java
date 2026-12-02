package cp2Project;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		ArrayList<FlowerObservation> trainingData = buildTrainingData();
        ArrayList<FlowerObservation> testData = buildTestData();
        Classifier classifier = new KNNClassifier(trainingData);

        System.out.println("--- Testing Supplied Test Dataset ---");
        int correct = 0;

        for (int i = 0; i < testData.size(); i++) {
            FlowerObservation testObs = testData.get(i);
            FlowerObservation unknown = new FlowerObservation(
                    testObs.getPetalLength(), testObs.getPetalWidth());

            String predicted = classifier.classify(unknown);
            String actual = testObs.getSpecies();
            boolean match = predicted.equalsIgnoreCase(actual);

            if (match) {
                correct++;
            }

            System.out.println("T" + (i + 1)
                    + " | Length: " + testObs.getPetalLength()
                    + ", Width: " + testObs.getPetalWidth()
                    + " | Predicted: " + predicted
                    + " | Known: " + actual
                    + " | Match: " + match);
        }

        double accuracy = ((double) correct / testData.size()) * 100.0;
        System.out.println("Correct Predictions: " + correct + " out of " + testData.size());
        System.out.println("Accuracy: " + accuracy + "%");
        System.out.println();

        runValidationTests(classifier, trainingData);

        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.println("--- Classify a New Flower ---");
        try {
            System.out.print("Enter petal length (cm): ");
            double len = input.nextDouble();

            System.out.print("Enter petal width (cm): ");
            double wid = input.nextDouble();

            FlowerObservation userFlower = new FlowerObservation(len, wid);
            String result = classifier.classify(userFlower);

            System.out.println("Entered Measurements: Length = " + len + " cm, Width = " + wid + " cm");
            System.out.println("Predicted Species: " + result);
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
        }
    }

    public static ArrayList<FlowerObservation> buildTrainingData() {
        ArrayList<FlowerObservation> list = new ArrayList<FlowerObservation>();

        list.add(new FlowerObservation(1.4, 0.2, "Setosa"));
        list.add(new FlowerObservation(1.5, 0.2, "Setosa"));
        list.add(new FlowerObservation(1.3, 0.2, "Setosa"));
        list.add(new FlowerObservation(1.6, 0.4, "Setosa"));
        list.add(new FlowerObservation(1.4, 0.3, "Setosa"));
        list.add(new FlowerObservation(1.7, 0.4, "Setosa"));
        list.add(new FlowerObservation(1.5, 0.1, "Setosa"));
        list.add(new FlowerObservation(1.4, 0.1, "Setosa"));
        list.add(new FlowerObservation(1.6, 0.2, "Setosa"));
        list.add(new FlowerObservation(1.3, 0.3, "Setosa"));
        list.add(new FlowerObservation(1.5, 0.3, "Setosa"));

        list.add(new FlowerObservation(4.5, 1.5, "Versicolor"));
        list.add(new FlowerObservation(4.1, 1.3, "Versicolor"));
        list.add(new FlowerObservation(4.7, 1.4, "Versicolor"));
        list.add(new FlowerObservation(4.0, 1.3, "Versicolor"));
        list.add(new FlowerObservation(4.4, 1.4, "Versicolor"));
        list.add(new FlowerObservation(4.6, 1.5, "Versicolor"));
        list.add(new FlowerObservation(4.2, 1.2, "Versicolor"));
        list.add(new FlowerObservation(4.8, 1.8, "Versicolor"));
        list.add(new FlowerObservation(4.3, 1.3, "Versicolor"));
        list.add(new FlowerObservation(4.9, 1.5, "Versicolor"));
        list.add(new FlowerObservation(4.5, 1.6, "Versicolor"));

        list.add(new FlowerObservation(5.3, 1.9, "Virginica"));
        list.add(new FlowerObservation(5.9, 2.1, "Virginica"));
        list.add(new FlowerObservation(5.1, 1.8, "Virginica"));
        list.add(new FlowerObservation(5.5, 2.1, "Virginica"));
        list.add(new FlowerObservation(5.0, 1.9, "Virginica"));
        list.add(new FlowerObservation(5.8, 2.2, "Virginica"));
        list.add(new FlowerObservation(5.2, 2.0, "Virginica"));
        list.add(new FlowerObservation(5.7, 2.0, "Virginica"));
        list.add(new FlowerObservation(5.4, 2.3, "Virginica"));
        list.add(new FlowerObservation(5.6, 2.1, "Virginica"));

        return list;
    }

    public static ArrayList<FlowerObservation> buildTestData() {
        ArrayList<FlowerObservation> list = new ArrayList<FlowerObservation>();
        list.add(new FlowerObservation(1.4, 0.25, "Setosa"));
        list.add(new FlowerObservation(1.6, 0.3, "Setosa"));
        list.add(new FlowerObservation(1.2, 0.2, "Setosa"));
        list.add(new FlowerObservation(4.3, 1.4, "Versicolor"));
        list.add(new FlowerObservation(4.6, 1.6, "Versicolor"));
        list.add(new FlowerObservation(4.8, 1.6, "Versicolor"));
        list.add(new FlowerObservation(5.2, 1.9, "Virginica"));
        list.add(new FlowerObservation(5.6, 2.2, "Virginica"));
        list.add(new FlowerObservation(5.9, 2.3, "Virginica"));
        list.add(new FlowerObservation(5.4, 2.0, "Virginica"));
        return list;
    }

    public static void runValidationTests(Classifier classifier, ArrayList<FlowerObservation> trainingData) {
        System.out.println("--- Verification Tests ---");

        KNNClassifier knn = (KNNClassifier) classifier;
        FlowerObservation a = new FlowerObservation(1.4, 0.2);
        FlowerObservation b = new FlowerObservation(1.5, 0.3);
        System.out.println("Test 1 - Distance between (1.4, 0.2) and (1.5, 0.3): " + knn.computeDistance(a, b));

        try {
            new FlowerObservation(-1.5, 0.3);
        } catch (IllegalArgumentException e) {
            System.out.println("Test 4 - Invalid measurement rejected: " + e.getMessage());
        }

        try {
            ArrayList<FlowerObservation> smallList = new ArrayList<FlowerObservation>();
            for (int i = 0; i < 5; i++) {
                smallList.add(trainingData.get(i));
            }
            new KNNClassifier(smallList);
        } catch (IllegalArgumentException e) {
            System.out.println("Test 5 - Small dataset rejected: " + e.getMessage());
        }

        FlowerObservation repeatTest = new FlowerObservation(4.5, 1.5);
        System.out.println("Test 6 - First prediction: " + classifier.classify(repeatTest)
                + ", Second prediction: " + classifier.classify(repeatTest));
	}

}
