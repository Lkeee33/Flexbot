package com.amazon.rabbit.android.routepause.data;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoutepauseIntent.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/routepause/data/RoutepauseIntent;", "Landroid/content/Intent;", "<init>", "()V", "Companion", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoutepauseIntent extends Intent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String ENFORCEMENT_TYPE = "ENFORCEMENT_TYPE";
    public static final String IS_EXECUTING_STOP = "IS_EXECUTING_STOP";
    public static final String IS_NAVIGATING = "IS_NAVIGATING";
    public static final String ON_FINISH = "ON_FINISH";

    /* JADX INFO: compiled from: RoutepauseIntent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/routepause/data/RoutepauseIntent$Companion;", "", "<init>", "()V", RoutepauseIntent.IS_NAVIGATING, "", RoutepauseIntent.IS_EXECUTING_STOP, RoutepauseIntent.ENFORCEMENT_TYPE, RoutepauseIntent.ON_FINISH, "createExtras", "Landroid/os/Bundle;", "enforcementType", "isNavigating", "", "isExecutingStop", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Bundle createExtras(String enforcementType, boolean isNavigating, boolean isExecutingStop) {
            Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
            return BundleKt.bundleOf(TuplesKt.to(RoutepauseIntent.ENFORCEMENT_TYPE, enforcementType), TuplesKt.to(RoutepauseIntent.IS_NAVIGATING, Boolean.valueOf(isNavigating)), TuplesKt.to(RoutepauseIntent.IS_EXECUTING_STOP, Boolean.valueOf(isExecutingStop)));
        }
    }

    @JvmStatic
    public static final Bundle createExtras(String str, boolean z2, boolean z3) {
        return INSTANCE.createExtras(str, z2, z3);
    }
}
