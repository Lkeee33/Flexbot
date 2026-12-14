package com.google.androidbrowserhelper.trusted;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsCallback;
import com.amazon.geo.mapsv2.internal.mapbox.MarkerManager$$ExternalSyntheticLambda1;
import com.amazon.geostudiogam.model.AttributeSummary$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes12.dex */
public class QualityEnforcer extends CustomTabsCallback {
    static final String CRASH = "quality_enforcement.crash";
    static final String KEY_CRASH_REASON = "crash_reason";
    static final String KEY_SUCCESS = "success";
    private static final String TAG = "TwaQualityEnforcement";
    public final AttributeSummary$$ExternalSyntheticOutline0 mDelegate = new AttributeSummary$$ExternalSyntheticOutline0();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(String str) {
        throw new RuntimeException(str);
    }

    private static /* synthetic */ void lambda$new$1(String str) {
        new Handler(Looper.getMainLooper()).post(new MarkerManager$$ExternalSyntheticLambda1(str, 4));
    }

    @Override // androidx.browser.customtabs.CustomTabsCallback
    @Nullable
    public final Bundle extraCallbackWithResult(@NonNull String str, @Nullable Bundle bundle) {
        String string = bundle != null ? bundle.getString(KEY_CRASH_REASON) : null;
        if (string == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle2 = new Bundle();
        if (str.equals(CRASH)) {
            bundle2.putBoolean("success", true);
            this.mDelegate.getClass();
            lambda$new$1(string);
        }
        return bundle2;
    }
}
