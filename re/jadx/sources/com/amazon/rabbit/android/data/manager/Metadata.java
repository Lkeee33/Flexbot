package com.amazon.rabbit.android.data.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertNotificationManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0004\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0006\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0007\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/Metadata;", "", "routeId", "", "isRDSModal", "", "isOffline", "isIronhideUnpair", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getRouteId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/data/manager/Metadata;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Metadata {
    public static final int $stable = 0;
    private final Boolean isIronhideUnpair;
    private final Boolean isOffline;
    private final Boolean isRDSModal;
    private final String routeId;

    public Metadata() {
        this(null, null, null, null, 15, null);
    }

    public Metadata(String str, Boolean bool, Boolean bool2, Boolean bool3) {
        this.routeId = str;
        this.isRDSModal = bool;
        this.isOffline = bool2;
        this.isIronhideUnpair = bool3;
    }

    public /* synthetic */ Metadata(String str, Boolean bool, Boolean bool2, Boolean bool3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : bool2, (i2 & 8) != 0 ? null : bool3);
    }

    public static /* synthetic */ Metadata copy$default(Metadata metadata, String str, Boolean bool, Boolean bool2, Boolean bool3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metadata.routeId;
        }
        if ((i2 & 2) != 0) {
            bool = metadata.isRDSModal;
        }
        if ((i2 & 4) != 0) {
            bool2 = metadata.isOffline;
        }
        if ((i2 & 8) != 0) {
            bool3 = metadata.isIronhideUnpair;
        }
        return metadata.copy(str, bool, bool2, bool3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsRDSModal() {
        return this.isRDSModal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsOffline() {
        return this.isOffline;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsIronhideUnpair() {
        return this.isIronhideUnpair;
    }

    public final Metadata copy(String routeId, Boolean isRDSModal, Boolean isOffline, Boolean isIronhideUnpair) {
        return new Metadata(routeId, isRDSModal, isOffline, isIronhideUnpair);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Metadata)) {
            return false;
        }
        Metadata metadata = (Metadata) other;
        return Intrinsics.areEqual(this.routeId, metadata.routeId) && Intrinsics.areEqual(this.isRDSModal, metadata.isRDSModal) && Intrinsics.areEqual(this.isOffline, metadata.isOffline) && Intrinsics.areEqual(this.isIronhideUnpair, metadata.isIronhideUnpair);
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public int hashCode() {
        String str = this.routeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isRDSModal;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isOffline;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isIronhideUnpair;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final Boolean isIronhideUnpair() {
        return this.isIronhideUnpair;
    }

    public final Boolean isOffline() {
        return this.isOffline;
    }

    public final Boolean isRDSModal() {
        return this.isRDSModal;
    }

    public String toString() {
        return "Metadata(routeId=" + this.routeId + ", isRDSModal=" + this.isRDSModal + ", isOffline=" + this.isOffline + ", isIronhideUnpair=" + this.isIronhideUnpair + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
