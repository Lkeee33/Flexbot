package com.amazon.rabbit.android.presentation.itinerary.list;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopExpandState.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/list/StopExpandState;", "", "initialExpandedKey", "", "<init>", "(Ljava/lang/String;)V", "expandedStopKeys", "", "isExpanded", "", "stopKey", "toggle", "", "collapseAll", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopExpandState {
    private final Set<String> expandedStopKeys;

    /* JADX WARN: Multi-variable type inference failed */
    public StopExpandState() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public StopExpandState(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (str != null) {
            linkedHashSet.add(str);
        }
        this.expandedStopKeys = linkedHashSet;
    }

    public /* synthetic */ StopExpandState(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    public final void collapseAll() {
        this.expandedStopKeys.clear();
    }

    public final boolean isExpanded(String stopKey) {
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        return this.expandedStopKeys.contains(stopKey);
    }

    public final void toggle(String stopKey) {
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        if (this.expandedStopKeys.remove(stopKey)) {
            return;
        }
        this.expandedStopKeys.add(stopKey);
    }
}
