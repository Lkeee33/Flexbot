package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import com.amazon.identity.auth.device.actor.ActorManagerCommunication;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HesSlotAccessModels.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJL\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessRequest;", "", "trackingId", "", "operation", "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/ReservationType;", "reason", "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Reason;", ActorManagerCommunication.SetActorMappingAction.KEY_ACTOR, "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Actor;", "hub", "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Hub;", "accessed", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/ReservationType;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Reason;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Actor;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Hub;Ljava/lang/Boolean;)V", "getTrackingId", "()Ljava/lang/String;", "getOperation", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/ReservationType;", "getReason", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Reason;", "getActor", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Actor;", "getHub", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Hub;", "getAccessed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/ReservationType;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Reason;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Actor;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Hub;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessRequest;", "equals", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SlotAccessRequest {
    private final Boolean accessed;
    private final Actor actor;
    private final Hub hub;
    private final ReservationType operation;
    private final Reason reason;
    private final String trackingId;

    public SlotAccessRequest(String trackingId, ReservationType operation, Reason reason, Actor actor, Hub hub, Boolean bool) {
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(actor, "actor");
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.trackingId = trackingId;
        this.operation = operation;
        this.reason = reason;
        this.actor = actor;
        this.hub = hub;
        this.accessed = bool;
    }

    public /* synthetic */ SlotAccessRequest(String str, ReservationType reservationType, Reason reason, Actor actor, Hub hub, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, reservationType, reason, actor, hub, (i2 & 32) != 0 ? null : bool);
    }

    public static /* synthetic */ SlotAccessRequest copy$default(SlotAccessRequest slotAccessRequest, String str, ReservationType reservationType, Reason reason, Actor actor, Hub hub, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = slotAccessRequest.trackingId;
        }
        if ((i2 & 2) != 0) {
            reservationType = slotAccessRequest.operation;
        }
        if ((i2 & 4) != 0) {
            reason = slotAccessRequest.reason;
        }
        if ((i2 & 8) != 0) {
            actor = slotAccessRequest.actor;
        }
        if ((i2 & 16) != 0) {
            hub = slotAccessRequest.hub;
        }
        if ((i2 & 32) != 0) {
            bool = slotAccessRequest.accessed;
        }
        Hub hub2 = hub;
        Boolean bool2 = bool;
        return slotAccessRequest.copy(str, reservationType, reason, actor, hub2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReservationType getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Actor getActor() {
        return this.actor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Hub getHub() {
        return this.hub;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getAccessed() {
        return this.accessed;
    }

    public final SlotAccessRequest copy(String trackingId, ReservationType operation, Reason reason, Actor actor, Hub hub, Boolean accessed) {
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(actor, "actor");
        Intrinsics.checkNotNullParameter(hub, "hub");
        return new SlotAccessRequest(trackingId, operation, reason, actor, hub, accessed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlotAccessRequest)) {
            return false;
        }
        SlotAccessRequest slotAccessRequest = (SlotAccessRequest) other;
        return Intrinsics.areEqual(this.trackingId, slotAccessRequest.trackingId) && this.operation == slotAccessRequest.operation && Intrinsics.areEqual(this.reason, slotAccessRequest.reason) && Intrinsics.areEqual(this.actor, slotAccessRequest.actor) && Intrinsics.areEqual(this.hub, slotAccessRequest.hub) && Intrinsics.areEqual(this.accessed, slotAccessRequest.accessed);
    }

    public final Boolean getAccessed() {
        return this.accessed;
    }

    public final Actor getActor() {
        return this.actor;
    }

    public final Hub getHub() {
        return this.hub;
    }

    public final ReservationType getOperation() {
        return this.operation;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final String getTrackingId() {
        return this.trackingId;
    }

    public int hashCode() {
        int iHashCode = (this.hub.hashCode() + ((this.actor.hashCode() + ((this.reason.hashCode() + ((this.operation.hashCode() + (this.trackingId.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        Boolean bool = this.accessed;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "SlotAccessRequest(trackingId=" + this.trackingId + ", operation=" + this.operation + ", reason=" + this.reason + ", actor=" + this.actor + ", hub=" + this.hub + ", accessed=" + this.accessed + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
