package com.amazon.majixplatform.connectivity;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectivityState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\fR\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/majixplatform/connectivity/ConnectivityState;", "", "reachability", "Lcom/amazon/majixplatform/connectivity/Reachability;", "isValidated", "", "isMetered", "isBlocked", "<init>", "(Lcom/amazon/majixplatform/connectivity/Reachability;ZZZ)V", "getReachability", "()Lcom/amazon/majixplatform/connectivity/Reachability;", "()Z", "isConnected", "isProbablyOnline", "isConfirmedOnline", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConnectivityState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConnectivityState NONE;
    private static final ConnectivityState UNKNOWN;
    private final boolean isBlocked;
    private final boolean isMetered;
    private final boolean isValidated;
    private final Reachability reachability;

    /* JADX INFO: compiled from: ConnectivityState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/majixplatform/connectivity/ConnectivityState$Companion;", "", "<init>", "()V", "UNKNOWN", "Lcom/amazon/majixplatform/connectivity/ConnectivityState;", "getUNKNOWN", "()Lcom/amazon/majixplatform/connectivity/ConnectivityState;", "NONE", "getNONE", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ConnectivityState getNONE() {
            return ConnectivityState.NONE;
        }

        public final ConnectivityState getUNKNOWN() {
            return ConnectivityState.UNKNOWN;
        }
    }

    static {
        boolean z2 = false;
        boolean z3 = false;
        UNKNOWN = new ConnectivityState(Reachability.UNKNOWN, false, z2, z3, 14, null);
        NONE = new ConnectivityState(Reachability.NONE, z2, z3, false, 14, null);
    }

    public ConnectivityState(Reachability reachability, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(reachability, "reachability");
        this.reachability = reachability;
        this.isValidated = z2;
        this.isMetered = z3;
        this.isBlocked = z4;
    }

    public /* synthetic */ ConnectivityState(Reachability reachability, boolean z2, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(reachability, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? false : z4);
    }

    public static /* synthetic */ ConnectivityState copy$default(ConnectivityState connectivityState, Reachability reachability, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            reachability = connectivityState.reachability;
        }
        if ((i2 & 2) != 0) {
            z2 = connectivityState.isValidated;
        }
        if ((i2 & 4) != 0) {
            z3 = connectivityState.isMetered;
        }
        if ((i2 & 8) != 0) {
            z4 = connectivityState.isBlocked;
        }
        return connectivityState.copy(reachability, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Reachability getReachability() {
        return this.reachability;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsValidated() {
        return this.isValidated;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsMetered() {
        return this.isMetered;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsBlocked() {
        return this.isBlocked;
    }

    public final ConnectivityState copy(Reachability reachability, boolean isValidated, boolean isMetered, boolean isBlocked) {
        Intrinsics.checkNotNullParameter(reachability, "reachability");
        return new ConnectivityState(reachability, isValidated, isMetered, isBlocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectivityState)) {
            return false;
        }
        ConnectivityState connectivityState = (ConnectivityState) other;
        return this.reachability == connectivityState.reachability && this.isValidated == connectivityState.isValidated && this.isMetered == connectivityState.isMetered && this.isBlocked == connectivityState.isBlocked;
    }

    public final Reachability getReachability() {
        return this.reachability;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isBlocked) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.reachability.hashCode() * 31, 31, this.isValidated), 31, this.isMetered);
    }

    public final boolean isBlocked() {
        return this.isBlocked;
    }

    public final boolean isConfirmedOnline() {
        return isConnected() && this.isValidated && !this.isBlocked;
    }

    public final boolean isConnected() {
        Reachability reachability = this.reachability;
        return reachability == Reachability.WIFI || reachability == Reachability.CELLULAR;
    }

    public final boolean isMetered() {
        return this.isMetered;
    }

    public final boolean isProbablyOnline() {
        if (this.isBlocked) {
            return false;
        }
        if (this.reachability == Reachability.UNKNOWN) {
            return true;
        }
        return isConnected();
    }

    public final boolean isValidated() {
        return this.isValidated;
    }

    public String toString() {
        Reachability reachability = this.reachability;
        boolean z2 = this.isValidated;
        boolean z3 = this.isMetered;
        boolean z4 = this.isBlocked;
        StringBuilder sb = new StringBuilder("ConnectivityState(reachability=");
        sb.append(reachability);
        sb.append(", isValidated=");
        sb.append(z2);
        sb.append(", isMetered=");
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sb, z3, ", isBlocked=", z4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
