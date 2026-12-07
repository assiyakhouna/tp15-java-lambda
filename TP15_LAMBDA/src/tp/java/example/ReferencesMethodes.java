package tp.java.example;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
public class ReferencesMethodes {
	public static void main(String[] args) {
        List<String> noms = Arrays.asList("Alice", "Bob", "Charlie");
        
        
        Function<String, Integer> longueur = String::length;
        System.out.println("Longueur de 'Alice' : " + longueur.apply("Alice"));
        
        
        String exemple = "Bonjour";
        Function<String, String> upper = String::toUpperCase;
        System.out.println("Uppercase : " + upper.apply("monde"));
        
       
        Function<String, String> stringBuilder = String::new;
        System.out.println("SB : " + stringBuilder.apply("Test"));
    }
}

}
