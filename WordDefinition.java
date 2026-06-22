public class WordDefinition {

    public String word;
    public String partOfSpeech;
    public String definition;

    public WordDefinition(String word,
                          String partOfSpeech,
                          String definition) {

        this.word = word;
        this.partOfSpeech = partOfSpeech;
        this.definition = definition;
    }

    @Override
    public String toString() {
        return word + " (" + partOfSpeech + "): " + definition;
    }
}