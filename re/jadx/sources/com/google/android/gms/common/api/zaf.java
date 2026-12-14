package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zaf<R extends Result> extends BasePendingResult<R> {
    public final Result zae;

    public zaf(Result result) {
        super(Looper.getMainLooper());
        this.zae = result;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final R createFailedResult(Status status) {
        int i2 = status.zza;
        R r2 = (R) this.zae;
        if (i2 == r2.getStatus().zza) {
            return r2;
        }
        throw new UnsupportedOperationException("Creating failed results is not supported");
    }
}
