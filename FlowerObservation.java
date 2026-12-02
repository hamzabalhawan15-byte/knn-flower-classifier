package cp2Project;

public class FlowerObservation {
	private double petalLength;
	private double petalWidth;
	private String species;
	public FlowerObservation(double petalLength, double petalWidth, String species) {
		if (petalLength <= 0 || petalWidth <= 0) {
            throw new IllegalArgumentException("Petal length and width must be positive.");
        }
        if (species == null || species.trim().isEmpty()) {
            throw new IllegalArgumentException("Species cannot be empty.");
        }
        this.petalLength = petalLength;
        this.petalWidth = petalWidth;
        this.species = species;
	}
	public FlowerObservation(double petalLength, double petalWidth) {
        this(petalLength, petalWidth, "Unknown");
    }
	public double getPetalLength() {
        return petalLength;
    }

    public double getPetalWidth() {
        return petalWidth;
    }

    public String getSpecies() {
        return species;
    }
    @Override
    public String toString() {
        return "Length: " + petalLength + " cm, Width: " + petalWidth + " cm, Species: " + species;
    }
}
