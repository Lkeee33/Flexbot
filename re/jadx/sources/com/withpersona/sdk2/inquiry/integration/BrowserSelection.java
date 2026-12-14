package com.withpersona.sdk2.inquiry.integration;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntegrationUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BrowserSelection {
    public final String packageName;
    public final boolean supportsAuthTab;

    public BrowserSelection(String str, boolean z2) {
        this.packageName = str;
        this.supportsAuthTab = z2;
    }

    public static BrowserSelection copy$default(BrowserSelection browserSelection, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = browserSelection.packageName;
        }
        if ((i2 & 2) != 0) {
            z2 = browserSelection.supportsAuthTab;
        }
        browserSelection.getClass();
        return new BrowserSelection(str, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrowserSelection)) {
            return false;
        }
        BrowserSelection browserSelection = (BrowserSelection) obj;
        return Intrinsics.areEqual(this.packageName, browserSelection.packageName) && this.supportsAuthTab == browserSelection.supportsAuthTab;
    }

    public final int hashCode() {
        String str = this.packageName;
        return Boolean.hashCode(this.supportsAuthTab) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("BrowserSelection(packageName=", this.packageName, ", supportsAuthTab=", CrashDetailKeys.CLOSED_PARENTHESIS, this.supportsAuthTab);
    }
}
