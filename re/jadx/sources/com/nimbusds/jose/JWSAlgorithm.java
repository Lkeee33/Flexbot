package com.nimbusds.jose;

import com.nimbusds.jose.util.ArrayUtils;
import org.bouncycastle.jcajce.spec.EdDSAParameterSpec;

/* JADX INFO: loaded from: classes17.dex */
public final class JWSAlgorithm extends Algorithm {
    public static final JWSAlgorithm ES256;
    public static final JWSAlgorithm ES256K;
    public static final JWSAlgorithm ES384;
    public static final JWSAlgorithm ES512;
    public static final JWSAlgorithm Ed25519;
    public static final JWSAlgorithm Ed448;
    public static final JWSAlgorithm EdDSA;
    public static final JWSAlgorithm HS256;
    public static final JWSAlgorithm HS384;
    public static final JWSAlgorithm HS512;
    public static final JWSAlgorithm PS256;
    public static final JWSAlgorithm PS384;
    public static final JWSAlgorithm PS512;
    public static final JWSAlgorithm RS256;
    public static final JWSAlgorithm RS384;
    public static final JWSAlgorithm RS512;
    private static final long serialVersionUID = 1;

    public static final class Family extends AlgorithmFamily<JWSAlgorithm> {
        public static final Family EC;
        public static final Family ED;
        public static final Family HMAC_SHA = new Family(JWSAlgorithm.HS256, JWSAlgorithm.HS384, JWSAlgorithm.HS512);
        public static final Family RSA;
        public static final Family SIGNATURE;
        private static final long serialVersionUID = 1;

        static {
            Family family = new Family(JWSAlgorithm.RS256, JWSAlgorithm.RS384, JWSAlgorithm.RS512, JWSAlgorithm.PS256, JWSAlgorithm.PS384, JWSAlgorithm.PS512);
            RSA = family;
            Family family2 = new Family(JWSAlgorithm.ES256, JWSAlgorithm.ES256K, JWSAlgorithm.ES384, JWSAlgorithm.ES512);
            EC = family2;
            Family family3 = new Family(JWSAlgorithm.EdDSA, JWSAlgorithm.Ed25519, JWSAlgorithm.Ed448);
            ED = family3;
            SIGNATURE = new Family((JWSAlgorithm[]) ArrayUtils.concat(family.toArray(new JWSAlgorithm[0]), (JWSAlgorithm[]) family2.toArray(new JWSAlgorithm[0]), (JWSAlgorithm[]) family3.toArray(new JWSAlgorithm[0])));
        }
    }

    static {
        Requirement requirement = Requirement.REQUIRED;
        HS256 = new JWSAlgorithm("HS256");
        HS384 = new JWSAlgorithm("HS384");
        HS512 = new JWSAlgorithm("HS512");
        RS256 = new JWSAlgorithm("RS256");
        RS384 = new JWSAlgorithm("RS384");
        RS512 = new JWSAlgorithm("RS512");
        ES256 = new JWSAlgorithm("ES256");
        ES256K = new JWSAlgorithm("ES256K");
        ES384 = new JWSAlgorithm("ES384");
        ES512 = new JWSAlgorithm("ES512");
        PS256 = new JWSAlgorithm("PS256");
        PS384 = new JWSAlgorithm("PS384");
        PS512 = new JWSAlgorithm("PS512");
        EdDSA = new JWSAlgorithm("EdDSA");
        Ed25519 = new JWSAlgorithm(EdDSAParameterSpec.Ed25519);
        Ed448 = new JWSAlgorithm(EdDSAParameterSpec.Ed448);
    }

    public static JWSAlgorithm parse(String str) {
        JWSAlgorithm jWSAlgorithm = HS256;
        if (str.equals(jWSAlgorithm.name)) {
            return jWSAlgorithm;
        }
        JWSAlgorithm jWSAlgorithm2 = HS384;
        if (str.equals(jWSAlgorithm2.name)) {
            return jWSAlgorithm2;
        }
        JWSAlgorithm jWSAlgorithm3 = HS512;
        if (str.equals(jWSAlgorithm3.name)) {
            return jWSAlgorithm3;
        }
        JWSAlgorithm jWSAlgorithm4 = RS256;
        if (str.equals(jWSAlgorithm4.name)) {
            return jWSAlgorithm4;
        }
        JWSAlgorithm jWSAlgorithm5 = RS384;
        if (str.equals(jWSAlgorithm5.name)) {
            return jWSAlgorithm5;
        }
        JWSAlgorithm jWSAlgorithm6 = RS512;
        if (str.equals(jWSAlgorithm6.name)) {
            return jWSAlgorithm6;
        }
        JWSAlgorithm jWSAlgorithm7 = ES256;
        if (str.equals(jWSAlgorithm7.name)) {
            return jWSAlgorithm7;
        }
        JWSAlgorithm jWSAlgorithm8 = ES256K;
        if (str.equals(jWSAlgorithm8.name)) {
            return jWSAlgorithm8;
        }
        JWSAlgorithm jWSAlgorithm9 = ES384;
        if (str.equals(jWSAlgorithm9.name)) {
            return jWSAlgorithm9;
        }
        JWSAlgorithm jWSAlgorithm10 = ES512;
        if (str.equals(jWSAlgorithm10.name)) {
            return jWSAlgorithm10;
        }
        JWSAlgorithm jWSAlgorithm11 = PS256;
        if (str.equals(jWSAlgorithm11.name)) {
            return jWSAlgorithm11;
        }
        JWSAlgorithm jWSAlgorithm12 = PS384;
        if (str.equals(jWSAlgorithm12.name)) {
            return jWSAlgorithm12;
        }
        JWSAlgorithm jWSAlgorithm13 = PS512;
        if (str.equals(jWSAlgorithm13.name)) {
            return jWSAlgorithm13;
        }
        JWSAlgorithm jWSAlgorithm14 = EdDSA;
        if (str.equals(jWSAlgorithm14.name)) {
            return jWSAlgorithm14;
        }
        JWSAlgorithm jWSAlgorithm15 = Ed25519;
        if (str.equals(jWSAlgorithm15.name)) {
            return jWSAlgorithm15;
        }
        JWSAlgorithm jWSAlgorithm16 = Ed448;
        return str.equals(jWSAlgorithm16.name) ? jWSAlgorithm16 : new JWSAlgorithm(str);
    }
}
