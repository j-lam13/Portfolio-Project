package components.substitutioncipher;

/**
 * Layered implementations of secondary methods for {@code SubstitutionCipher}.
 */
public abstract class SubstitutionCipherSecondary
        implements SubstitutionCipher {

    /**
     *
     * @param text
     *            text to be encrypted
     * @param key
     *            key to scramble the inputted text
     * @return encrypted text
     */
    @Override
    public String encrypt(String text, String key) {
        return null;
    }

    /**
     *
     * @param text
     *            text to be decrypted
     * @param key
     *            key to unscramble the inputted text
     * @return decrypted text
     */
    @Override
    public String decrypt(String text, String key) {
        return null;
    }

    /**
     *
     * @param word
     *            word that the cipher will be based on
     * @return key of the cipher
     */
    @Override
    public String createKey(String word) {
        String key = "";
        final int alphabetLength = 26;
        final String alphabet = "abcdefghijklmnopqrstuvwxyz";
        int count = 0;
        while (count < word.length()) {
            if (key.indexOf(word.charAt(count)) < 0) {
                key += word.charAt(count);
            }
            count++;
        }

        count = 0;
        while (key.length() < alphabetLength) {
            if (key.indexOf(alphabet.charAt(count)) < 0) {
                key += alphabet.charAt(count);
            }
            count++;
        }

        return key;
    }
}
