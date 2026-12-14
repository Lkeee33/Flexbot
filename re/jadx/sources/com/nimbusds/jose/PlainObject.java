package com.nimbusds.jose;

import com.nimbusds.jose.util.Base64URL;
import java.text.ParseException;
import java.util.Objects;

/* JADX INFO: loaded from: classes17.dex */
public final class PlainObject extends JOSEObject {
    private static final long serialVersionUID = 1;

    public static PlainObject parse(String str) throws ParseException {
        Base64URL[] base64URLArrSplit = JOSEObject.split(str);
        if (!base64URLArrSplit[2].value.isEmpty()) {
            throw new ParseException("Unexpected third Base64URL part", 0);
        }
        Base64URL base64URL = base64URLArrSplit[0];
        Base64URL base64URL2 = base64URLArrSplit[1];
        PlainObject plainObject = new PlainObject();
        try {
            Objects.requireNonNull(base64URL);
            PlainHeader.parse(base64URL);
            Objects.requireNonNull(base64URL2);
            plainObject.payload = new Payload(base64URL2);
            return plainObject;
        } catch (ParseException e2) {
            throw new ParseException("Invalid unsecured header: " + e2.getMessage(), 0);
        }
    }
}
