package com.google.android.play.agesignals;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes12.dex */
public final class AgeSignalsException extends ApiException {
    public AgeSignalsException(int i2) {
        super(new Status(i2, String.format(Locale.getDefault(), "Age Signals Error: %d", Integer.valueOf(i2)), null, null));
        if (i2 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }
}
