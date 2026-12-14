package com.scandit.datacapture.core.common.feedback;

import androidx.annotation.RawRes;

/* JADX INFO: loaded from: classes19.dex */
public final class ResourceSound extends Sound {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5864a;

    public ResourceSound(@RawRes int i2) {
        this.f5864a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ResourceSound) {
            return this.f5864a == ((ResourceSound) obj).f5864a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5864a;
    }
}
