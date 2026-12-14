package com.amplifyframework.util;

import androidx.exifinterface.media.ExifInterface;
import com.amplifyframework.annotations.InternalAmplifyApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExceptionExtensions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a!\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0087\b¨\u0006\u0006"}, d2 = {"throwIf", "", ExifInterface.GPS_DIRECTION_TRUE, "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ExceptionExtensionsKt {
    @InternalAmplifyApi
    public static final /* synthetic */ <T extends Throwable> void throwIf(Exception exc) throws Exception {
        Intrinsics.reifiedOperationMarker(3, ExifInterface.GPS_DIRECTION_TRUE);
        if (exc != null) {
            throw exc;
        }
    }
}
