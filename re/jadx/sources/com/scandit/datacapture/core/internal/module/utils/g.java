package com.scandit.datacapture.core.internal.module.utils;

import androidx.compose.animation.core.Motion$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes19.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6935a;

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f6935a == ((g) obj).f6935a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6935a);
    }

    public final String toString() {
        return Motion$$ExternalSyntheticOutline0.m("Timestamp(value=", this.f6935a, ')');
    }
}
