public class LibraryRoyaltyCalculator {
    public static void main(String[] args){
        Author olga = new Author("Olga Ravn");

        Title printed = new PrintedBook("Celestine", "SKØN", 140, 166);
        Title audio = new AudioBook("Celestine", "SKØN",140,192);

        olga.addTitle(printed);
        olga.addTitle(audio);

        double result = olga.calculateRoyalties();

        System.out.println(olga.getName()+": "+result+" kr");
    }
}
