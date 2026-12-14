package com.th3rdwave.safeareacontext;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaViewEdges.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SafeAreaViewEdges {
    public final SafeAreaViewEdgeModes bottom;
    public final SafeAreaViewEdgeModes left;
    public final SafeAreaViewEdgeModes right;
    public final SafeAreaViewEdgeModes top;

    public SafeAreaViewEdges(SafeAreaViewEdgeModes top, SafeAreaViewEdgeModes right, SafeAreaViewEdgeModes bottom, SafeAreaViewEdgeModes left) {
        Intrinsics.checkNotNullParameter(top, "top");
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        Intrinsics.checkNotNullParameter(left, "left");
        this.top = top;
        this.right = right;
        this.bottom = bottom;
        this.left = left;
    }

    public static SafeAreaViewEdges copy$default(SafeAreaViewEdges safeAreaViewEdges, SafeAreaViewEdgeModes top, SafeAreaViewEdgeModes right, SafeAreaViewEdgeModes bottom, SafeAreaViewEdgeModes left, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            top = safeAreaViewEdges.top;
        }
        if ((i2 & 2) != 0) {
            right = safeAreaViewEdges.right;
        }
        if ((i2 & 4) != 0) {
            bottom = safeAreaViewEdges.bottom;
        }
        if ((i2 & 8) != 0) {
            left = safeAreaViewEdges.left;
        }
        safeAreaViewEdges.getClass();
        Intrinsics.checkNotNullParameter(top, "top");
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        Intrinsics.checkNotNullParameter(left, "left");
        return new SafeAreaViewEdges(top, right, bottom, left);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeAreaViewEdges)) {
            return false;
        }
        SafeAreaViewEdges safeAreaViewEdges = (SafeAreaViewEdges) obj;
        return this.top == safeAreaViewEdges.top && this.right == safeAreaViewEdges.right && this.bottom == safeAreaViewEdges.bottom && this.left == safeAreaViewEdges.left;
    }

    public final int hashCode() {
        return this.left.hashCode() + ((this.bottom.hashCode() + ((this.right.hashCode() + (this.top.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewEdges(top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ", left=" + this.left + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
