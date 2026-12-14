package io.fotoapparat.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToDecodeBitmapException.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/exception/UnableToDecodeBitmapException;", "<init>", "()V", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class UnableToDecodeBitmapException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnableToDecodeBitmapException() {
        super("Unable to decode bitmap");
        Intrinsics.checkParameterIsNotNull("Unable to decode bitmap", "message");
    }
}
