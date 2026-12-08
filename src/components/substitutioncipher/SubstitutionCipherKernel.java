package components.substitutioncipher;

import components.standard.Standard;

/**
 * SubstitutionCipher kernel component with primary methods.
 */
public interface SubstitutionCipherKernel extends Standard<SubstitutionCipher> {

    void substitute(char plaintext, char ciphertext){

    }

    Map.pair<P, C> remove(char plaintext) {

    }

    boolean mapped(char plaintext) {

    }

    char value(char plaintext) {

    }

    int size() {

    }
}
