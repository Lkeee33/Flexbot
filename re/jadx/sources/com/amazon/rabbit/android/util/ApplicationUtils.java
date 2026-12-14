package com.amazon.rabbit.android.util;

import android.content.Context;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BuildCompat;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.presentation.login.RestartActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\bH\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/util/ApplicationUtils;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "assertNotNull", "", "val", "restart", "", "context", "Landroid/content/Context;", "getPendingIntentFlags", "", "defaultFlag", "isMutable", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApplicationUtils {
    public static final int $stable = 0;
    public static final ApplicationUtils INSTANCE = new ApplicationUtils();
    private static final String TAG = "ApplicationUtils";

    private ApplicationUtils() {
    }

    @JvmStatic
    public static final boolean assertNotNull(Object val) {
        if (val != null) {
            return false;
        }
        RLog.wtf(TAG, "NULL value encountered where unexpected");
        return true;
    }

    @JvmStatic
    public static final int getPendingIntentFlags(int defaultFlag) {
        return BuildCompat.isAtLeastS() ? defaultFlag | 67108864 : defaultFlag;
    }

    @JvmStatic
    public static final int getPendingIntentFlags(int defaultFlag, boolean isMutable) {
        if (BuildCompat.isAtLeastS()) {
            return defaultFlag | (isMutable ? GroupFlagsKt.HasAuxSlotFlag : 67108864);
        }
        return defaultFlag;
    }

    @JvmStatic
    public static final void restart(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RestartActivity.start(context);
    }
}
