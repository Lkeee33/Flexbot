package qrcode.exception;

import kotlin.Metadata;

/* JADX INFO: compiled from: InsufficientInformationDensityException.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lqrcode/exception/InsufficientInformationDensityException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "qrcode-kotlin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InsufficientInformationDensityException extends IllegalArgumentException {
    public final String message;

    public InsufficientInformationDensityException() {
        this(null, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InsufficientInformationDensityException(String str, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        super(str, null);
        this.message = str;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return null;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.message;
    }
}
