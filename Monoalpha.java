import java.util.*;

public class Monoalpha {
    // 26-letter key: permutation of A..Z (unique letters only)
    // Example key below maps A->Q, B->W, C->E, ... (change as you like)
    private static final String KEY = "QWERTYUIOPASDFGHJKLZXCVBNM";

    // Lookup tables
    private final Map<Character, Character> encMap = new HashMap<>();
    private final Map<Character, Character> decMap = new HashMap<>();

    public Monoalpha(String key) {
        if (key == null || key.length() != 26) {
            throw new IllegalArgumentException("Key must be 26 letters.");
        }
        String upperKey = key.toUpperCase(Locale.ROOT);

        // Validate: all A..Z exactly once
        boolean[] seen = new boolean[26];
        for (int i = 0; i < 26; i++) {
            char c = upperKey.charAt(i);
            if (c < 'A' || c > 'Z' || seen[c - 'A']) {
                throw new IllegalArgumentException("Key must contain each A-Z exactly once.");
            }
            seen[c - 'A'] = true;

            char plainUpper = (char) ('A' + i);
            char cipherUpper = c;

            // Uppercase mapping
            encMap.put(plainUpper, cipherUpper);
            decMap.put(cipherUpper, plainUpper);

            // Lowercase mapping (preserve case)
            encMap.put(Character.toLowerCase(plainUpper), Character.toLowerCase(cipherUpper));
            decMap.put(Character.toLowerCase(cipherUpper), Character.toLowerCase(plainUpper));
        }
    }

    public String encrypt(String plaintext) {
        StringBuilder sb = new StringBuilder(plaintext.length());
        for (char ch : plaintext.toCharArray()) {
            sb.append(encMap.getOrDefault(ch, ch)); // leave non-letters as-is
        }
        return sb.toString();
    }

    public String decrypt(String ciphertext) {
        StringBuilder sb = new StringBuilder(ciphertext.length());
        for (char ch : ciphertext.toCharArray()) {
            sb.append(decMap.getOrDefault(ch, ch));
        }
        return sb.toString();
    }

    // Utility: create a random key (optional)
    public static String randomKey() {
        List<Character> letters = new ArrayList<>();
        for (char c = 'A'; c <= 'Z'; c++) letters.add(c);
        Collections.shuffle(letters, new Random()); // you can seed for reproducibility
        StringBuilder k = new StringBuilder(26);
        for (char c : letters) k.append(c);
        return k.toString();
    }

    public static void main(String[] args) {
        // Use fixed key
        Monoalpha cipher = new Monoalpha(KEY);

        String plain = "Hello, World! Zebra-123.";
        String enc = cipher.encrypt(plain);
        String dec = cipher.decrypt(enc);

        System.out.println("Key : " + KEY);
        System.out.println("Plain: " + plain);
        System.out.println("Enc  : " + enc);
        System.out.println("Dec  : " + dec);


    }
}