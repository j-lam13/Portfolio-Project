package components.substitutioncipher;

/**
 * {@code SubstitutionCipherKernel} enhanced with secondary methods.
 */
public interface SubstitutionCipher extends SubstitutionCipherKernel {

    /**
     * TODO: Add description.
     *
     * @param text
     *            text to be encrypted
     * @param key
     *            key to scramble the inputted text
     * @return encrypted text
     */
    String encrypt(String text, String key);

    /**
     * TODO: Add description.
     *
     * @param text
     *            text to be decrypted
     * @param key
     *            key to unscramble the inputted text
     * @return decrypted text
     */
    String decrypt(String text, String key);

    /**
     * TODO: Add description.
     *
     * @param word
     *            word that the cipher will be based on
     * @return key of the cipher
     */
    String createKey(String word);
}
