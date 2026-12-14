package com.bugsnag.android;

import com.bugsnag.android.internal.StateObserver;
import java.util.Iterator;

/* JADX INFO: compiled from: FeatureFlagState.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/FeatureFlagState;", "Lcom/bugsnag/android/BaseObservable;", "", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FeatureFlagState extends BaseObservable {
    public final FeatureFlags featureFlags;

    public FeatureFlagState() {
        this(0);
    }

    public /* synthetic */ FeatureFlagState(int i2) {
        this(new FeatureFlags());
    }

    public FeatureFlagState(FeatureFlags featureFlags) {
        this.featureFlags = featureFlags;
    }

    public static FeatureFlagState copy$default(FeatureFlagState featureFlagState, FeatureFlags featureFlags, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            featureFlags = featureFlagState.featureFlags;
        }
        featureFlagState.getClass();
        return new FeatureFlagState(featureFlags);
    }

    public final void addFeatureFlag(String str, String str2) {
        this.featureFlags.addFeatureFlag(str, str2);
        if (getObservers$bugsnag_android_core_release().isEmpty()) {
            return;
        }
        StateEvent.AddFeatureFlag addFeatureFlag = new StateEvent.AddFeatureFlag(str, str2);
        Iterator<T> it = getObservers$bugsnag_android_core_release().iterator();
        while (it.hasNext()) {
            ((StateObserver) it.next()).onStateChange(addFeatureFlag);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeatureFlagState) && kotlin.jvm.internal.Intrinsics.areEqual(this.featureFlags, ((FeatureFlagState) obj).featureFlags);
    }

    public final int hashCode() {
        return this.featureFlags.hashCode();
    }

    public final String toString() {
        return "FeatureFlagState(featureFlags=" + this.featureFlags + ')';
    }
}
