package com.amazon.meridian;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianExtensions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¨\u0006\u0006"}, d2 = {"isRTLModeEnabled", "", "Landroid/content/Context;", "setTextDirection", "", "context", "RDSMeridianAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MeridianExtensionsKt {
    public static final boolean isRTLModeEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static final int setTextDirection(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isRTLModeEnabled(context) ? 4 : 3;
    }
}
