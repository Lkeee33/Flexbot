package org.jmrtd;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public class PACEException extends CardServiceProtocolException {
    private static final long serialVersionUID = 8383980807753919040L;

    public PACEException(String str, int i2) {
        super(str, i2);
    }

    public PACEException(String str, int i2, int i3) {
        super(str, i2, i3);
    }

    public PACEException(String str, int i2, Throwable th) {
        super(str, i2, th);
    }

    public PACEException(String str, int i2, Throwable th, int i3) {
        super(str, i2, th, i3);
    }
}
