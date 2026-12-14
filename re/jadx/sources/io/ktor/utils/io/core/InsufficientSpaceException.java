package io.ktor.utils.io.core;

import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/utils/io/core/InsufficientSpaceException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ktor-io"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InsufficientSpaceException extends Exception {
    public InsufficientSpaceException() {
        this("Not enough free space");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsufficientSpaceException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public InsufficientSpaceException(String name, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = new StringBuilder("Not enough free space to write ");
        sb.append(name);
        sb.append(" of ");
        this(BackEventCompat$$ExternalSyntheticOutline3.m(i2, i3, " bytes, available ", " bytes.", sb));
    }
}
