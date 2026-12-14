package com.amazon.rabbit.android.presentation.presentinstructions.addressinstructions;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressInstructionsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presentinstructions/addressinstructions/LocationNotes;", "", "text", "", "arg", "hasArg", "", "isBolded", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getText", "()Ljava/lang/String;", "getArg", "getHasArg", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationNotes {
    public static final int $stable = 0;
    private final String arg;
    private final boolean hasArg;
    private final boolean isBolded;
    private final String text;

    public LocationNotes(String text, String str, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.arg = str;
        this.hasArg = z2;
        this.isBolded = z3;
    }

    public /* synthetic */ LocationNotes(String str, String str2, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3);
    }

    public static /* synthetic */ LocationNotes copy$default(LocationNotes locationNotes, String str, String str2, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = locationNotes.text;
        }
        if ((i2 & 2) != 0) {
            str2 = locationNotes.arg;
        }
        if ((i2 & 4) != 0) {
            z2 = locationNotes.hasArg;
        }
        if ((i2 & 8) != 0) {
            z3 = locationNotes.isBolded;
        }
        return locationNotes.copy(str, str2, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArg() {
        return this.arg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasArg() {
        return this.hasArg;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsBolded() {
        return this.isBolded;
    }

    public final LocationNotes copy(String text, String arg, boolean hasArg, boolean isBolded) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new LocationNotes(text, arg, hasArg, isBolded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationNotes)) {
            return false;
        }
        LocationNotes locationNotes = (LocationNotes) other;
        return Intrinsics.areEqual(this.text, locationNotes.text) && Intrinsics.areEqual(this.arg, locationNotes.arg) && this.hasArg == locationNotes.hasArg && this.isBolded == locationNotes.isBolded;
    }

    public final String getArg() {
        return this.arg;
    }

    public final boolean getHasArg() {
        return this.hasArg;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.arg;
        return Boolean.hashCode(this.isBolded) + J$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.hasArg);
    }

    public final boolean isBolded() {
        return this.isBolded;
    }

    public String toString() {
        String str = this.text;
        String str2 = this.arg;
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(MetricSchema$$ExternalSyntheticOutline2.m("LocationNotes(text=", str, ", arg=", str2, ", hasArg="), this.hasArg, ", isBolded=", this.isBolded, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
