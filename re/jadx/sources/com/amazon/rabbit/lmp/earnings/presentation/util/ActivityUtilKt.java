package com.amazon.rabbit.lmp.earnings.presentation.util;

import android.app.Activity;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityUtil.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000¨\u0006\u0003"}, d2 = {"isInValid", "", "Landroid/app/Activity;", "LMPEarningsViewAndroidLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ActivityUtilKt {
    public static final boolean isInValid(Activity activity) {
        return activity == null || activity.isDestroyed() || activity.isFinishing();
    }
}
