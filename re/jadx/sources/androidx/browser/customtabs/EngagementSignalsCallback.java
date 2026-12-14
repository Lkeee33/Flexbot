package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes.dex */
public interface EngagementSignalsCallback {
    default void onGreatestScrollPercentageIncreased(@IntRange(from = 1, to = 100) int i2, Bundle bundle) {
    }

    default void onSessionEnded(boolean z2, Bundle bundle) {
    }

    default void onVerticalScrollEvent(boolean z2, Bundle bundle) {
    }
}
