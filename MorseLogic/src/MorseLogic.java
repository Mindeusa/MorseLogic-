import java.util.HashMap;
import java.util.Map;

public class MorseLogic {

    private final Map<String, String> englishToMorse = new HashMap<>();
    private final Map<String, String> morseToEnglish = new HashMap<>();

    public MorseLogic() {
        englishToMorse.put("A", ".-");
        englishToMorse.put("B", "-...");
        englishToMorse.put("C", "-.-.");
        englishToMorse.put("D", "-..");
        englishToMorse.put("E", ".");
        englishToMorse.put("F", "..-.");
        englishToMorse.put("G", "--.");
        englishToMorse.put("H", "....");
        englishToMorse.put("I", "..");
        englishToMorse.put("J", ".---");
        englishToMorse.put("K", "-.-");
        englishToMorse.put("L", ".-..");
        englishToMorse.put("M", "--");
        englishToMorse.put("N", "-.");
        englishToMorse.put("O", "---");
        englishToMorse.put("P", ".--.");
        englishToMorse.put("Q", "--.-");
        englishToMorse.put("R", ".-.");
        englishToMorse.put("S", "...");
        englishToMorse.put("T", "-");
        englishToMorse.put("U", "..-");
        englishToMorse.put("V", "...-");
        englishToMorse.put("W", ".--");
        englishToMorse.put("X", "-..-");
        englishToMorse.put("Y", "-.--");
        englishToMorse.put("Z", "--..");

        //reverse map
        for(Map.Entry<String, String> entry : englishToMorse.entrySet()){
            morseToEnglish.put(entry.getValue(), entry.getKey());
        }
    }

    public String toMorse(String text){
        if(text == null || text.isEmpty()){
            throw new IllegalArgumentException("Text cannot be null or empty");
        }

        text = text.toUpperCase();
        StringBuilder result = new StringBuilder();

        for(char c : text.toCharArray()){
            String letter = String.valueOf(c);

            if(!englishToMorse.containsKey(letter)){
                throw new IllegalArgumentException("Letter " + letter + " not found");
            }

            result.append(englishToMorse.get(letter)).append(" ");

        }

        return result.toString().trim();
    }

    public String toEnglish(String morse){
        if(morse == null || morse.isEmpty()){
            throw new IllegalArgumentException("Morse cannot be null or empty");
        }

        StringBuilder result = new StringBuilder();
        String[] letters = morse.split(" ");

        for(String code : letters){
            if(!morseToEnglish.containsKey(code)){
                throw new IllegalArgumentException("Code " + code + " not found");
            }

            result.append(morseToEnglish.get(code));
        }

        return result.toString();
    }




}
