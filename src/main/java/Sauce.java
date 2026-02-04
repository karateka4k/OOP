public class Sauce {
    String name;
    Spacy spacy;

    enum Spacy{
        очень_острый, острый, не_острый;
    }

    public Sauce (String name, Spacy spacy){
        this.name = name;
        this.spacy = spacy;
    }

    public String toString(){
        return "Соус " + name + ": " + spacy;
    }
}
