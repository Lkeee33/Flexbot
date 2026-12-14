package com.microblink.core;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u000b\u0010\nJ\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\f\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/microblink/core/InitErrorBuilder;", "", "<init>", "()V", "", "nativeLoadError", "", "nativeTerminateInitError", "(J)V", "nativeDetermineConcreteError", "(J)J", "nativeGetMinRequiredMemory", "nativeGetNumResourceLoadErrorEntries", "index", "", "enumValues", "", "nativeGetResourceLoadEntry", "(JJ[I)Ljava/lang/String;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InitErrorBuilder {
    public static final InitErrorBuilder INSTANCE = new InitErrorBuilder();

    private InitErrorBuilder() {
    }

    private final native long nativeDetermineConcreteError(long nativeLoadError);

    private final native long nativeGetMinRequiredMemory(long nativeLoadError);

    private final native long nativeGetNumResourceLoadErrorEntries(long nativeLoadError);

    private final native String nativeGetResourceLoadEntry(long nativeLoadError, long index, int[] enumValues);

    private final native void nativeTerminateInitError(long nativeLoadError);

    public final SdkInitError fromNativeLoadError(long j2) {
        SdkInitError memoryReserveError;
        long jNativeDetermineConcreteError = nativeDetermineConcreteError(j2);
        if (jNativeDetermineConcreteError == 0) {
            long jNativeGetNumResourceLoadErrorEntries = nativeGetNumResourceLoadErrorEntries(j2);
            ArrayList arrayList = new ArrayList((int) jNativeGetNumResourceLoadErrorEntries);
            for (long j3 = 0; j3 < jNativeGetNumResourceLoadErrorEntries; j3++) {
                int[] iArr = new int[1];
                arrayList.add(new ResourceLoadError(nativeGetResourceLoadEntry(j2, j3, iArr), ResourceLoadResult.getEntries().get(iArr[0])));
            }
            memoryReserveError = new SdkInitError.ResourceLoadErrors(arrayList);
        } else if (jNativeDetermineConcreteError == 1) {
            memoryReserveError = new SdkInitError.MemoryReserveError(nativeGetMinRequiredMemory(j2));
        } else {
            if (jNativeDetermineConcreteError != 2) {
                throw new IllegalStateException("unhandled concrete error type");
            }
            memoryReserveError = SdkInitError.LicenseError.INSTANCE;
        }
        nativeTerminateInitError(j2);
        return memoryReserveError;
    }
}
