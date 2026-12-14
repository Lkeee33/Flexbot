package com.bugsnag.android;

import a.J$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ErrorTypes.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bugsnag/android/ErrorTypes;", "", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ErrorTypes {
    public final boolean anrs;
    public final boolean ndkCrashes;
    public final boolean unhandledExceptions;
    public final boolean unhandledRejections;

    public ErrorTypes() {
        this(true, true, true, true);
    }

    public ErrorTypes(boolean z2, boolean z3, boolean z4, boolean z5) {
        this.anrs = z2;
        this.ndkCrashes = z3;
        this.unhandledExceptions = z4;
        this.unhandledRejections = z5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ErrorTypes)) {
            return false;
        }
        ErrorTypes errorTypes = (ErrorTypes) obj;
        return this.anrs == errorTypes.anrs && this.ndkCrashes == errorTypes.ndkCrashes && this.unhandledExceptions == errorTypes.unhandledExceptions && this.unhandledRejections == errorTypes.unhandledRejections;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.unhandledRejections) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.anrs) * 31, 31, this.ndkCrashes), 31, this.unhandledExceptions);
    }
}
