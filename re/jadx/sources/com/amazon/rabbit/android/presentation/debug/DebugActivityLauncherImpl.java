package com.amazon.rabbit.android.presentation.debug;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.debug.sreconoverrides.SreconOverridesActivity;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugActivityLauncherImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/debug/DebugActivityLauncherImpl;", "Lcom/amazon/rabbit/android/presentation/debug/DebugActivityLauncher;", "<init>", "()V", "getTreatmentOverridesIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "getSreconOverridesIntent", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DebugActivityLauncherImpl implements DebugActivityLauncher {
    public static final int $stable = 0;

    @Inject
    public DebugActivityLauncherImpl() {
    }

    @Override // com.amazon.rabbit.android.presentation.debug.DebugActivityLauncher
    public Intent getSreconOverridesIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SreconOverridesActivity.INSTANCE.getIntent(context);
    }

    @Override // com.amazon.rabbit.android.presentation.debug.DebugActivityLauncher
    public Intent getTreatmentOverridesIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = TreatmentOverridesActivity.getIntent(context);
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }
}
