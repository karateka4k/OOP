public class Main {
    public static void main(String[] args) {
        Sauce souce1 = new Sauce("Майонез", Sauce.Spacy.не_острый);
        Sauce souce2 = new Sauce("Чили", Sauce.Spacy.острый);
        Sauce souce3 = new Sauce("Табаско", Sauce.Spacy.очень_острый);
        //Sauce souce4 = new Sauce("Барбекю", Sauce.Spacy.легкий);

        System.out.println(souce1);
        System.out.println(souce2);
        System.out.println(souce3);
    }
}

