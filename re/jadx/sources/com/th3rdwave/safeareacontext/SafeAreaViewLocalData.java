package com.th3rdwave.safeareacontext;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaViewLocalData.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SafeAreaViewLocalData {
    public final SafeAreaViewEdges edges;
    public final EdgeInsets insets;
    public final SafeAreaViewMode mode;

    public SafeAreaViewLocalData(EdgeInsets insets, SafeAreaViewMode mode, SafeAreaViewEdges edges) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(edges, "edges");
        this.insets = insets;
        this.mode = mode;
        this.edges = edges;
    }

    public static SafeAreaViewLocalData copy$default(SafeAreaViewLocalData safeAreaViewLocalData, EdgeInsets insets, SafeAreaViewMode mode, SafeAreaViewEdges edges, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            insets = safeAreaViewLocalData.insets;
        }
        if ((i2 & 2) != 0) {
            mode = safeAreaViewLocalData.mode;
        }
        if ((i2 & 4) != 0) {
            edges = safeAreaViewLocalData.edges;
        }
        safeAreaViewLocalData.getClass();
        Intrinsics.checkNotNullParameter(insets, "insets");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(edges, "edges");
        return new SafeAreaViewLocalData(insets, mode, edges);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeAreaViewLocalData)) {
            return false;
        }
        SafeAreaViewLocalData safeAreaViewLocalData = (SafeAreaViewLocalData) obj;
        return Intrinsics.areEqual(this.insets, safeAreaViewLocalData.insets) && this.mode == safeAreaViewLocalData.mode && Intrinsics.areEqual(this.edges, safeAreaViewLocalData.edges);
    }

    public final int hashCode() {
        return this.edges.hashCode() + ((this.mode.hashCode() + (this.insets.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewLocalData(insets=" + this.insets + ", mode=" + this.mode + ", edges=" + this.edges + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
