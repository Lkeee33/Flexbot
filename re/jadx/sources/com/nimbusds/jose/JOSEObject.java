package com.nimbusds.jose;

import com.amazonaws.services.s3.model.InstructionFileId;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.JSONObjectUtils;
import java.io.Serializable;
import java.text.ParseException;

/* JADX INFO: loaded from: classes17.dex */
public abstract class JOSEObject implements Serializable {
    public static final String MIME_TYPE_COMPACT = "application/jose; charset=UTF-8";

    @Deprecated
    public static final String MIME_TYPE_JS = "application/jose+json; charset=UTF-8";
    private static final long serialVersionUID = 1;
    public Payload payload = null;

    public static JOSEObject parse(String str) throws ParseException {
        try {
            Algorithm algorithm = Header.parseAlgorithm(JSONObjectUtils.parse(split(str)[0].decodeToString()));
            if (algorithm.equals(Algorithm.NONE)) {
                return PlainObject.parse(str);
            }
            if (algorithm instanceof JWSAlgorithm) {
                return JWSObject.parse(str);
            }
            if (algorithm instanceof JWEAlgorithm) {
                return JWEObject.parse(str);
            }
            throw new AssertionError("Unexpected algorithm type: " + algorithm);
        } catch (ParseException e2) {
            throw new ParseException("Invalid unsecured/JWS/JWE header: " + e2.getMessage(), 0);
        }
    }

    public static Base64URL[] split(String str) throws ParseException {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(InstructionFileId.DOT);
        if (iIndexOf == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing part delimiters", 0);
        }
        int i2 = iIndexOf + 1;
        int iIndexOf2 = strTrim.indexOf(InstructionFileId.DOT, i2);
        if (iIndexOf2 == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing second delimiter", 0);
        }
        int i3 = iIndexOf2 + 1;
        int iIndexOf3 = strTrim.indexOf(InstructionFileId.DOT, i3);
        if (iIndexOf3 == -1) {
            return new Base64URL[]{new Base64URL(strTrim.substring(0, iIndexOf)), new Base64URL(strTrim.substring(i2, iIndexOf2)), new Base64URL(strTrim.substring(i3))};
        }
        int i4 = iIndexOf3 + 1;
        int iIndexOf4 = strTrim.indexOf(InstructionFileId.DOT, i4);
        if (iIndexOf4 == -1) {
            throw new ParseException("Invalid serialized JWE object: Missing fourth delimiter", 0);
        }
        if (iIndexOf4 == -1 || strTrim.indexOf(InstructionFileId.DOT, iIndexOf4 + 1) == -1) {
            return new Base64URL[]{new Base64URL(strTrim.substring(0, iIndexOf)), new Base64URL(strTrim.substring(i2, iIndexOf2)), new Base64URL(strTrim.substring(i3, iIndexOf3)), new Base64URL(strTrim.substring(i4, iIndexOf4)), new Base64URL(strTrim.substring(iIndexOf4 + 1))};
        }
        throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Too many part delimiters", 0);
    }

    public void setPayload(Payload payload) {
        this.payload = payload;
    }
}
