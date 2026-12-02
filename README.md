# knn-flower-classifier
Main Class to Execute:
Main (Main.java)
How to Compile and Run:
 1. Place all four .java files inside the same folder or Eclipse project package.
 2. Open a terminal in that folder and compile all files using:
 javac *.java
 3. Run the program using:
 java Main
 4. View the test dataset predictions, accuracy result, and verification tests in the console, then enter petal length and petal width
values when prompted.
Submitted Files:
- FlowerObservation.java : Stores the petal length, petal width, and species for one flower.
- Classifier.java : Interface with the classify() method.
- KNNClassifier.java : Does the k-NN math (k = 3) to find the closest flowers and pick the species.
- Main.java : Runs the program, tests the dataset, and asks the user to enter a new flower.
- knn-flower-classifier-report.pdf : Project report with the UML diagram, test screenshots, and complexity analysis.
