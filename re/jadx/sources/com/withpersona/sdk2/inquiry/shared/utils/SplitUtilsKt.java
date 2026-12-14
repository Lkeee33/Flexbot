package com.withpersona.sdk2.inquiry.shared.utils;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.play.core.splitcompat.SplitCompat;
import com.withpersona.sdk2.inquiry.shared.R$layout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplitUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SplitUtilsKt {
    public static final void installSplitApkIfNeeded(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intrinsics.checkNotNull(context.getResources().getLayout(R$layout.pi2_navigation_bar));
        } catch (Resources.NotFoundException unused) {
            SplitCompat.installActivity(context);
        }
    }
}
