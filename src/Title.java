public abstract class Title {
    protected String title;
    protected String literatureType;
    protected static final double RATE = 0.067574;

    public Title(String title, String literatureType) {
        this.title = title;
        this.literatureType = literatureType;
    }

    public double calculateRoyalty() {
        return calculatePoints() * RATE;
    }

    protected double convertLiteratureType() {
        return switch (literatureType) {
            case "BI", "TE" -> 3.0;
            case "LYRIK" -> 6.0;
            case "SKØN" -> 1.7;
            case "FAG" -> 1.0;
            default -> 1.0;
        };
    }

    public abstract double calculatePoints();
}
