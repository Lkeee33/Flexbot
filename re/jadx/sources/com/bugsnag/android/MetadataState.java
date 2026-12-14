package com.bugsnag.android;

import com.bugsnag.android.internal.StateObserver;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MetadataState.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/MetadataState;", "Lcom/bugsnag/android/BaseObservable;", "", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MetadataState extends BaseObservable {
    public final Metadata metadata;

    public MetadataState() {
        this(0);
    }

    public /* synthetic */ MetadataState(int i2) {
        this(new Metadata(0));
    }

    public MetadataState(Metadata metadata) {
        this.metadata = metadata;
    }

    public static MetadataState copy$default(MetadataState metadataState, Metadata metadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            metadata = metadataState.metadata;
        }
        metadataState.getClass();
        return new MetadataState(metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MetadataState) && kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((MetadataState) obj).metadata);
    }

    public final int hashCode() {
        return this.metadata.store.hashCode();
    }

    public final void notifyClear(String str, String str2) {
        if (str2 == null) {
            if (getObservers$bugsnag_android_core_release().isEmpty()) {
                return;
            }
            StateEvent.ClearMetadataSection clearMetadataSection = new StateEvent.ClearMetadataSection(str);
            Iterator<T> it = getObservers$bugsnag_android_core_release().iterator();
            while (it.hasNext()) {
                ((StateObserver) it.next()).onStateChange(clearMetadataSection);
            }
            return;
        }
        if (getObservers$bugsnag_android_core_release().isEmpty()) {
            return;
        }
        StateEvent.ClearMetadataValue clearMetadataValue = new StateEvent.ClearMetadataValue(str, str2);
        Iterator<T> it2 = getObservers$bugsnag_android_core_release().iterator();
        while (it2.hasNext()) {
            ((StateObserver) it2.next()).onStateChange(clearMetadataValue);
        }
    }

    public final void notifyMetadataAdded(Object obj, String str, String str2) {
        if (obj == null) {
            notifyClear(str, str2);
            return;
        }
        if (getObservers$bugsnag_android_core_release().isEmpty()) {
            return;
        }
        Map<String, Object> map = this.metadata.store.get(str);
        StateEvent.AddMetadata addMetadata = new StateEvent.AddMetadata(map != null ? map.get(str2) : null, str, str2);
        Iterator<T> it = getObservers$bugsnag_android_core_release().iterator();
        while (it.hasNext()) {
            ((StateObserver) it.next()).onStateChange(addMetadata);
        }
    }

    public final String toString() {
        return "MetadataState(metadata=" + this.metadata + ')';
    }
}
