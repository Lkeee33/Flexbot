package com.withpersona.sdk2.inquiry.shared.systemUiController;

import android.content.Context;
import android.graphics.Color;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.WindowInsetsControllerCompat;
import com.withpersona.sdk2.inquiry.shared.ContextUtilsKt;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemUiController.kt */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/systemUiController/SystemUiController;", "", "", "controlNavigationBar", "controlStatusBar", "<init>", "(ZZ)V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SystemUiController {
    public final boolean controlNavigationBar;
    public final boolean controlStatusBar;

    @Inject
    public SystemUiController(boolean z2, boolean z3) {
        this.controlNavigationBar = z2;
        this.controlStatusBar = z3;
    }

    public final void updateSystemUiColor(Context context, int i2) {
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatActivity activity = ContextUtilsKt.getActivity(context);
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        int iRgb = Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
        double dCalculateContrast = ColorUtils.calculateContrast(-1, iRgb);
        double dCalculateContrast2 = ColorUtils.calculateContrast(-16777216, iRgb);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, window.getDecorView());
        if (this.controlNavigationBar) {
            windowInsetsControllerCompat.setAppearanceLightNavigationBars(dCalculateContrast < dCalculateContrast2);
        }
        if (this.controlStatusBar) {
            windowInsetsControllerCompat.setAppearanceLightStatusBars(dCalculateContrast < dCalculateContrast2);
        }
    }
}
