package com.amazon.nav.tripsafety;

import a.B$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.nav.safetycues.SafetyCue;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripSafetyData.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/amazon/nav/tripsafety/SafetyCuesData;", "", "requestId", "", "cues", "", "Lcom/amazon/nav/safetycues/SafetyCue;", "fromNewTrip", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getRequestId", "()Ljava/lang/String;", "getCues", "()Ljava/util/List;", "getFromNewTrip", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SafetyCuesData {
    private final List<SafetyCue> cues;
    private final boolean fromNewTrip;
    private final String requestId;

    public SafetyCuesData(String requestId, List<SafetyCue> cues, boolean z2) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(cues, "cues");
        this.requestId = requestId;
        this.cues = cues;
        this.fromNewTrip = z2;
    }

    public /* synthetic */ SafetyCuesData(String str, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i2 & 4) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SafetyCuesData copy$default(SafetyCuesData safetyCuesData, String str, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = safetyCuesData.requestId;
        }
        if ((i2 & 2) != 0) {
            list = safetyCuesData.cues;
        }
        if ((i2 & 4) != 0) {
            z2 = safetyCuesData.fromNewTrip;
        }
        return safetyCuesData.copy(str, list, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final List<SafetyCue> component2() {
        return this.cues;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFromNewTrip() {
        return this.fromNewTrip;
    }

    public final SafetyCuesData copy(String requestId, List<SafetyCue> cues, boolean fromNewTrip) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(cues, "cues");
        return new SafetyCuesData(requestId, cues, fromNewTrip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafetyCuesData)) {
            return false;
        }
        SafetyCuesData safetyCuesData = (SafetyCuesData) other;
        return Intrinsics.areEqual(this.requestId, safetyCuesData.requestId) && Intrinsics.areEqual(this.cues, safetyCuesData.cues) && this.fromNewTrip == safetyCuesData.fromNewTrip;
    }

    public final List<SafetyCue> getCues() {
        return this.cues;
    }

    public final boolean getFromNewTrip() {
        return this.fromNewTrip;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.fromNewTrip) + B$$ExternalSyntheticOutline0.m(this.requestId.hashCode() * 31, 31, this.cues);
    }

    public String toString() {
        String str = this.requestId;
        List<SafetyCue> list = this.cues;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("SafetyCuesData(requestId=", str, ", cues=", ", fromNewTrip=", list), this.fromNewTrip, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
