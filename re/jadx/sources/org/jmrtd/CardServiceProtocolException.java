package org.jmrtd;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import net.sf.scuba.smartcards.CardServiceException;

/* JADX INFO: loaded from: classes21.dex */
public class CardServiceProtocolException extends CardServiceException {
    private static final long serialVersionUID = 8527846223511524125L;
    private int step;

    public CardServiceProtocolException(String str, int i2) {
        super(str);
        this.step = i2;
    }

    public CardServiceProtocolException(String str, int i2, int i3) {
        super(str, i3);
        this.step = i2;
    }

    public CardServiceProtocolException(String str, int i2, Throwable th) {
        super(str, th);
        this.step = i2;
    }

    public CardServiceProtocolException(String str, int i2, Throwable th, int i3) {
        super(str, th, i3);
        this.step = i2;
    }

    @Override // net.sf.scuba.smartcards.CardServiceException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.getMessage());
        sb.append(" (step: ");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.step, sb);
    }

    public int getStep() {
        return this.step;
    }
}
