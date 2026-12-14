package com.withpersona.sdk2.jsonlogic.string;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplaceMode.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ReplaceData {
    public final String newString;
    public final String oldString;
    public final String replaceCandidate;

    public ReplaceData(String replaceCandidate, String oldString, String newString) {
        Intrinsics.checkNotNullParameter(replaceCandidate, "replaceCandidate");
        Intrinsics.checkNotNullParameter(oldString, "oldString");
        Intrinsics.checkNotNullParameter(newString, "newString");
        this.replaceCandidate = replaceCandidate;
        this.oldString = oldString;
        this.newString = newString;
    }

    public static ReplaceData copy$default(ReplaceData replaceData, String replaceCandidate, String oldString, String newString, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            replaceCandidate = replaceData.replaceCandidate;
        }
        if ((i2 & 2) != 0) {
            oldString = replaceData.oldString;
        }
        if ((i2 & 4) != 0) {
            newString = replaceData.newString;
        }
        replaceData.getClass();
        Intrinsics.checkNotNullParameter(replaceCandidate, "replaceCandidate");
        Intrinsics.checkNotNullParameter(oldString, "oldString");
        Intrinsics.checkNotNullParameter(newString, "newString");
        return new ReplaceData(replaceCandidate, oldString, newString);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplaceData)) {
            return false;
        }
        ReplaceData replaceData = (ReplaceData) obj;
        return Intrinsics.areEqual(this.replaceCandidate, replaceData.replaceCandidate) && Intrinsics.areEqual(this.oldString, replaceData.oldString) && Intrinsics.areEqual(this.newString, replaceData.newString);
    }

    public final int hashCode() {
        return this.newString.hashCode() + c$$ExternalSyntheticOutline0.m(this.replaceCandidate.hashCode() * 31, 31, this.oldString);
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ReplaceData(replaceCandidate=", this.replaceCandidate, ", oldString=", this.oldString, ", newString="), this.newString, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
