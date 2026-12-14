package com.nimbusds.jose;

/* JADX INFO: loaded from: classes17.dex */
public final class EncryptionMethod extends Algorithm {
    public static final EncryptionMethod A128CBC_HS256;
    public static final EncryptionMethod A128CBC_HS256_DEPRECATED;
    public static final EncryptionMethod A128GCM;
    public static final EncryptionMethod A192CBC_HS384;
    public static final EncryptionMethod A192GCM;
    public static final EncryptionMethod A256CBC_HS512;
    public static final EncryptionMethod A256CBC_HS512_DEPRECATED;
    public static final EncryptionMethod A256GCM;
    public static final EncryptionMethod XC20P;
    private static final long serialVersionUID = 1;

    static {
        Requirement requirement = Requirement.REQUIRED;
        A128CBC_HS256 = new EncryptionMethod("A128CBC-HS256");
        A192CBC_HS384 = new EncryptionMethod("A192CBC-HS384");
        A256CBC_HS512 = new EncryptionMethod("A256CBC-HS512");
        A128CBC_HS256_DEPRECATED = new EncryptionMethod("A128CBC+HS256");
        A256CBC_HS512_DEPRECATED = new EncryptionMethod("A256CBC+HS512");
        A128GCM = new EncryptionMethod("A128GCM");
        A192GCM = new EncryptionMethod("A192GCM");
        A256GCM = new EncryptionMethod("A256GCM");
        XC20P = new EncryptionMethod("XC20P");
    }

    public static EncryptionMethod parse(String str) {
        EncryptionMethod encryptionMethod = A128CBC_HS256;
        if (str.equals(encryptionMethod.name)) {
            return encryptionMethod;
        }
        EncryptionMethod encryptionMethod2 = A192CBC_HS384;
        if (str.equals(encryptionMethod2.name)) {
            return encryptionMethod2;
        }
        EncryptionMethod encryptionMethod3 = A256CBC_HS512;
        if (str.equals(encryptionMethod3.name)) {
            return encryptionMethod3;
        }
        EncryptionMethod encryptionMethod4 = A128GCM;
        if (str.equals(encryptionMethod4.name)) {
            return encryptionMethod4;
        }
        EncryptionMethod encryptionMethod5 = A192GCM;
        if (str.equals(encryptionMethod5.name)) {
            return encryptionMethod5;
        }
        EncryptionMethod encryptionMethod6 = A256GCM;
        if (str.equals(encryptionMethod6.name)) {
            return encryptionMethod6;
        }
        EncryptionMethod encryptionMethod7 = A128CBC_HS256_DEPRECATED;
        if (str.equals(encryptionMethod7.name)) {
            return encryptionMethod7;
        }
        EncryptionMethod encryptionMethod8 = A256CBC_HS512_DEPRECATED;
        if (str.equals(encryptionMethod8.name)) {
            return encryptionMethod8;
        }
        EncryptionMethod encryptionMethod9 = XC20P;
        return str.equals(encryptionMethod9.name) ? encryptionMethod9 : new EncryptionMethod(str);
    }
}
