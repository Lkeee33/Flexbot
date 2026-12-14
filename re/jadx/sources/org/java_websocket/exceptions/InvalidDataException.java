package org.java_websocket.exceptions;

import java.nio.charset.CharacterCodingException;

/* JADX INFO: loaded from: classes21.dex */
public class InvalidDataException extends Exception {
    private static final long serialVersionUID = 3731842424390998726L;
    public final int closecode;

    public InvalidDataException(int i2) {
        this.closecode = i2;
    }

    public InvalidDataException(int i2, String str) {
        super(str);
        this.closecode = i2;
    }

    public InvalidDataException(CharacterCodingException characterCodingException) {
        super(characterCodingException);
        this.closecode = 1007;
    }
}
