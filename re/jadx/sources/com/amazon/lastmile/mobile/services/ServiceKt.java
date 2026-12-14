package com.amazon.lastmile.mobile.services;

import com.amazonaws.services.s3.model.InstructionFileId;
import kotlin.Metadata;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"checkVersion", "", "minVersion", "", "version", "(ILjava/lang/Integer;)V", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ServiceKt {
    public static final void checkVersion(int i2, Integer num) {
        if (num == null || i2 <= num.intValue()) {
            return;
        }
        throw new UnsupportedOperationException("Not supported in " + num + ", requires " + i2 + InstructionFileId.DOT);
    }
}
