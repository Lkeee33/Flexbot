package com.bugsnag.android.performance.internal;

import androidx.annotation.RestrictTo;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import com.bugsnag.android.performance.ViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewLoadPhase.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/bugsnag/android/performance/internal/ViewLoadPhase;", "", "phaseName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "phaseNameFor", "viewType", "Lcom/bugsnag/android/performance/ViewType;", "CREATE", "START", "RESUME", "DRAW", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public enum ViewLoadPhase {
    CREATE("Create"),
    START(PickupPreReqMetricsDelegateImpl.START),
    RESUME("Resume"),
    DRAW("Draw");

    private final String phaseName;

    ViewLoadPhase(String str) {
        this.phaseName = str;
    }

    public final String phaseNameFor(ViewType viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return EnumExtensionsKt.getSpanName(viewType) + this.phaseName;
    }
}
