package com.nimbusds.jose;

import com.nimbusds.jose.util.ArrayUtils;

/* JADX INFO: loaded from: classes17.dex */
public final class JWEAlgorithm extends Algorithm {
    public static final JWEAlgorithm A128GCMKW;
    public static final JWEAlgorithm A128KW;
    public static final JWEAlgorithm A192GCMKW;
    public static final JWEAlgorithm A192KW;
    public static final JWEAlgorithm A256GCMKW;
    public static final JWEAlgorithm A256KW;
    public static final JWEAlgorithm DIR;
    public static final JWEAlgorithm ECDH_1PU;
    public static final JWEAlgorithm ECDH_1PU_A128KW;
    public static final JWEAlgorithm ECDH_1PU_A192KW;
    public static final JWEAlgorithm ECDH_1PU_A256KW;
    public static final JWEAlgorithm ECDH_ES;
    public static final JWEAlgorithm ECDH_ES_A128KW;
    public static final JWEAlgorithm ECDH_ES_A192KW;
    public static final JWEAlgorithm ECDH_ES_A256KW;
    public static final JWEAlgorithm PBES2_HS256_A128KW;
    public static final JWEAlgorithm PBES2_HS384_A192KW;
    public static final JWEAlgorithm PBES2_HS512_A256KW;

    @Deprecated
    public static final JWEAlgorithm RSA1_5;

    @Deprecated
    public static final JWEAlgorithm RSA_OAEP;
    public static final JWEAlgorithm RSA_OAEP_256;
    public static final JWEAlgorithm RSA_OAEP_384;
    public static final JWEAlgorithm RSA_OAEP_512;
    private static final long serialVersionUID = 1;

    public static final class Family extends AlgorithmFamily<JWEAlgorithm> {
        public static final Family AES_GCM_KW;
        public static final Family AES_KW;
        public static final Family ASYMMETRIC;
        public static final Family ECDH_1PU;
        public static final Family ECDH_ES;
        public static final Family PBES2;
        public static final Family RSA;
        public static final Family SYMMETRIC;
        private static final long serialVersionUID = 1;

        static {
            Family family = new Family(JWEAlgorithm.RSA1_5, JWEAlgorithm.RSA_OAEP, JWEAlgorithm.RSA_OAEP_256, JWEAlgorithm.RSA_OAEP_384, JWEAlgorithm.RSA_OAEP_512);
            RSA = family;
            Family family2 = new Family(JWEAlgorithm.A128KW, JWEAlgorithm.A192KW, JWEAlgorithm.A256KW);
            AES_KW = family2;
            Family family3 = new Family(JWEAlgorithm.ECDH_ES, JWEAlgorithm.ECDH_ES_A128KW, JWEAlgorithm.ECDH_ES_A192KW, JWEAlgorithm.ECDH_ES_A256KW);
            ECDH_ES = family3;
            ECDH_1PU = new Family(JWEAlgorithm.ECDH_1PU, JWEAlgorithm.ECDH_1PU_A128KW, JWEAlgorithm.ECDH_1PU_A192KW, JWEAlgorithm.ECDH_1PU_A256KW);
            Family family4 = new Family(JWEAlgorithm.A128GCMKW, JWEAlgorithm.A192GCMKW, JWEAlgorithm.A256GCMKW);
            AES_GCM_KW = family4;
            PBES2 = new Family(JWEAlgorithm.PBES2_HS256_A128KW, JWEAlgorithm.PBES2_HS384_A192KW, JWEAlgorithm.PBES2_HS512_A256KW);
            ASYMMETRIC = new Family((JWEAlgorithm[]) ArrayUtils.concat(family.toArray(new JWEAlgorithm[0]), (JWEAlgorithm[]) family3.toArray(new JWEAlgorithm[0])));
            SYMMETRIC = new Family((JWEAlgorithm[]) ArrayUtils.concat(family2.toArray(new JWEAlgorithm[0]), (JWEAlgorithm[]) family4.toArray(new JWEAlgorithm[0]), new JWEAlgorithm[]{JWEAlgorithm.DIR}));
        }
    }

    static {
        Requirement requirement = Requirement.REQUIRED;
        RSA1_5 = new JWEAlgorithm("RSA1_5");
        RSA_OAEP = new JWEAlgorithm("RSA-OAEP");
        RSA_OAEP_256 = new JWEAlgorithm("RSA-OAEP-256");
        RSA_OAEP_384 = new JWEAlgorithm("RSA-OAEP-384");
        RSA_OAEP_512 = new JWEAlgorithm("RSA-OAEP-512");
        A128KW = new JWEAlgorithm("A128KW");
        A192KW = new JWEAlgorithm("A192KW");
        A256KW = new JWEAlgorithm("A256KW");
        DIR = new JWEAlgorithm("dir");
        ECDH_ES = new JWEAlgorithm("ECDH-ES");
        ECDH_ES_A128KW = new JWEAlgorithm("ECDH-ES+A128KW");
        ECDH_ES_A192KW = new JWEAlgorithm("ECDH-ES+A192KW");
        ECDH_ES_A256KW = new JWEAlgorithm("ECDH-ES+A256KW");
        ECDH_1PU = new JWEAlgorithm("ECDH-1PU");
        ECDH_1PU_A128KW = new JWEAlgorithm("ECDH-1PU+A128KW");
        ECDH_1PU_A192KW = new JWEAlgorithm("ECDH-1PU+A192KW");
        ECDH_1PU_A256KW = new JWEAlgorithm("ECDH-1PU+A256KW");
        A128GCMKW = new JWEAlgorithm("A128GCMKW");
        A192GCMKW = new JWEAlgorithm("A192GCMKW");
        A256GCMKW = new JWEAlgorithm("A256GCMKW");
        PBES2_HS256_A128KW = new JWEAlgorithm("PBES2-HS256+A128KW");
        PBES2_HS384_A192KW = new JWEAlgorithm("PBES2-HS384+A192KW");
        PBES2_HS512_A256KW = new JWEAlgorithm("PBES2-HS512+A256KW");
    }

    public static JWEAlgorithm parse(String str) {
        JWEAlgorithm jWEAlgorithm = RSA1_5;
        if (str.equals(jWEAlgorithm.name)) {
            return jWEAlgorithm;
        }
        JWEAlgorithm jWEAlgorithm2 = RSA_OAEP;
        if (str.equals(jWEAlgorithm2.name)) {
            return jWEAlgorithm2;
        }
        JWEAlgorithm jWEAlgorithm3 = RSA_OAEP_256;
        if (str.equals(jWEAlgorithm3.name)) {
            return jWEAlgorithm3;
        }
        JWEAlgorithm jWEAlgorithm4 = RSA_OAEP_384;
        if (str.equals(jWEAlgorithm4.name)) {
            return jWEAlgorithm4;
        }
        JWEAlgorithm jWEAlgorithm5 = RSA_OAEP_512;
        if (str.equals(jWEAlgorithm5.name)) {
            return jWEAlgorithm5;
        }
        JWEAlgorithm jWEAlgorithm6 = A128KW;
        if (str.equals(jWEAlgorithm6.name)) {
            return jWEAlgorithm6;
        }
        JWEAlgorithm jWEAlgorithm7 = A192KW;
        if (str.equals(jWEAlgorithm7.name)) {
            return jWEAlgorithm7;
        }
        JWEAlgorithm jWEAlgorithm8 = A256KW;
        if (str.equals(jWEAlgorithm8.name)) {
            return jWEAlgorithm8;
        }
        JWEAlgorithm jWEAlgorithm9 = DIR;
        if (str.equals(jWEAlgorithm9.name)) {
            return jWEAlgorithm9;
        }
        JWEAlgorithm jWEAlgorithm10 = ECDH_ES;
        if (str.equals(jWEAlgorithm10.name)) {
            return jWEAlgorithm10;
        }
        JWEAlgorithm jWEAlgorithm11 = ECDH_ES_A128KW;
        if (str.equals(jWEAlgorithm11.name)) {
            return jWEAlgorithm11;
        }
        JWEAlgorithm jWEAlgorithm12 = ECDH_ES_A192KW;
        if (str.equals(jWEAlgorithm12.name)) {
            return jWEAlgorithm12;
        }
        JWEAlgorithm jWEAlgorithm13 = ECDH_ES_A256KW;
        if (str.equals(jWEAlgorithm13.name)) {
            return jWEAlgorithm13;
        }
        JWEAlgorithm jWEAlgorithm14 = ECDH_1PU;
        if (str.equals(jWEAlgorithm14.name)) {
            return jWEAlgorithm14;
        }
        JWEAlgorithm jWEAlgorithm15 = ECDH_1PU_A128KW;
        if (str.equals(jWEAlgorithm15.name)) {
            return jWEAlgorithm15;
        }
        JWEAlgorithm jWEAlgorithm16 = ECDH_1PU_A192KW;
        if (str.equals(jWEAlgorithm16.name)) {
            return jWEAlgorithm16;
        }
        JWEAlgorithm jWEAlgorithm17 = ECDH_1PU_A256KW;
        if (str.equals(jWEAlgorithm17.name)) {
            return jWEAlgorithm17;
        }
        JWEAlgorithm jWEAlgorithm18 = A128GCMKW;
        if (str.equals(jWEAlgorithm18.name)) {
            return jWEAlgorithm18;
        }
        JWEAlgorithm jWEAlgorithm19 = A192GCMKW;
        if (str.equals(jWEAlgorithm19.name)) {
            return jWEAlgorithm19;
        }
        JWEAlgorithm jWEAlgorithm20 = A256GCMKW;
        if (str.equals(jWEAlgorithm20.name)) {
            return jWEAlgorithm20;
        }
        JWEAlgorithm jWEAlgorithm21 = PBES2_HS256_A128KW;
        if (str.equals(jWEAlgorithm21.name)) {
            return jWEAlgorithm21;
        }
        JWEAlgorithm jWEAlgorithm22 = PBES2_HS384_A192KW;
        if (str.equals(jWEAlgorithm22.name)) {
            return jWEAlgorithm22;
        }
        JWEAlgorithm jWEAlgorithm23 = PBES2_HS512_A256KW;
        return str.equals(jWEAlgorithm23.name) ? jWEAlgorithm23 : new JWEAlgorithm(str);
    }
}
