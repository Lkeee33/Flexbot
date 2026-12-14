package org.apache.commons.lang;

/* JADX INFO: loaded from: classes20.dex */
public final class NullArgumentException extends IllegalArgumentException {
    private static final long serialVersionUID = 1174360235354917591L;

    public NullArgumentException(String str) {
        super(str.concat(" must not be null."));
    }
}
