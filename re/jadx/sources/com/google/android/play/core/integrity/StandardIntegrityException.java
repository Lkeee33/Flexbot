package com.google.android.play.core.integrity;

import com.amazonaws.services.s3.model.InstructionFileId;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class StandardIntegrityException extends ApiException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f3220a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardIntegrityException(int i2, Exception exc) {
        super(new Status(i2, ReactNativeHost$$ExternalSyntheticLambda0.m(i2, "Standard Integrity API error (", "): ", com.google.android.play.core.integrity.model.b.a(i2), InstructionFileId.DOT), null, null));
        Locale locale = Locale.ROOT;
        if (i2 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f3220a = exc;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f3220a;
    }
}
