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
        return null;
    }
}
