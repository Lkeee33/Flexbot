package com.nimbusds.jose.jwk;

import com.amazon.accesspoint.security.commons.CryptoConstants;
import com.amazon.rabbit.avd.business.AVDEncryptor;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.Requirement;
import java.io.Serializable;

/* JADX INFO: loaded from: classes17.dex */
public final class KeyType implements Serializable {
    public static final KeyType EC;
    public static final KeyType OCT;
    public static final KeyType OKP;
    public static final KeyType RSA;
    private static final long serialVersionUID = 1;
    public final String value;

    static {
        Requirement requirement = Requirement.REQUIRED;
        EC = new KeyType(CryptoConstants.EC_ALGORITHM);
        RSA = new KeyType(AVDEncryptor.RSA_KEY_SPEC_NAME);
        OCT = new KeyType("oct");
        OKP = new KeyType("OKP");
    }

    public KeyType(String str) {
        this.value = str;
    }

    public static KeyType forAlgorithm(Algorithm algorithm) {
        if (algorithm == null) {
            return null;
        }
        if (JWSAlgorithm.Family.RSA.contains(algorithm)) {
            return RSA;
        }
        if (JWSAlgorithm.Family.EC.contains(algorithm)) {
            return EC;
        }
        if (JWSAlgorithm.Family.HMAC_SHA.contains(algorithm)) {
            return OCT;
        }
        if (JWEAlgorithm.Family.RSA.contains(algorithm)) {
            return RSA;
        }
        if (JWEAlgorithm.Family.ECDH_ES.contains(algorithm)) {
            return EC;
        }
        if (!JWEAlgorithm.DIR.equals(algorithm) && !JWEAlgorithm.Family.AES_GCM_KW.contains(algorithm) && !JWEAlgorithm.Family.AES_KW.contains(algorithm) && !JWEAlgorithm.Family.PBES2.contains(algorithm)) {
            if (JWSAlgorithm.Family.ED.contains(algorithm)) {
                return OKP;
            }
            return null;
        }
        return OCT;
    }

    public static KeyType parse(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The key type to parse must not be null");
        }
        KeyType keyType = EC;
        if (str.equals(keyType.value)) {
            return keyType;
        }
        KeyType keyType2 = RSA;
        if (str.equals(keyType2.value)) {
            return keyType2;
        }
        KeyType keyType3 = OCT;
        if (str.equals(keyType3.value)) {
            return keyType3;
        }
        KeyType keyType4 = OKP;
        return str.equals(keyType4.value) ? keyType4 : new KeyType(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof KeyType) {
            return this.value.equals(((KeyType) obj).value);
        }
        return false;
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return this.value;
    }
}
