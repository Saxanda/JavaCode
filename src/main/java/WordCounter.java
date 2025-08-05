public class WordCounter {

    public static int countWords(String sentence){

        if (sentence == null|| sentence.isEmpty()){
            return 0;
        }
        String[] words = sentence.split("\\s");
        return words.length;
    }

    public static void main(String[] args) {
        String sentence = "Count how many words in one row";
        System.out.println(countWords(sentence));
    }
}
