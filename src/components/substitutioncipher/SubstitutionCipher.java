package components.substitutioncipher;

/**
 * {@code SubstitutionCipherKernel} enhanced with secondary methods.
 */
public interface SubstitutionCipher extends SubstitutionCipherKernel {

    /**
     * Takes a given message and encrypts it based on a key.
     *
     * @param text
     *            text to be encrypted
     * @param key
     *            key to scramble the inputted text
     * @return encrypted text
     */
    String encrypt(String text, String key);

    /**
     * Takes an encrypted message and decrypts it based on a key.
     *
     * @param text
     *            text to be decrypted
     * @param key
     *            key to unscramble the inputted text
     * @return decrypted text
     */
    String decrypt(String text, String key);

    /**
     * Creates a key based on a given word.
     *
     * @param word
     *            word that the cipher will be based on
     * @return key of the cipher
     */
    String createKey(String word);
}
