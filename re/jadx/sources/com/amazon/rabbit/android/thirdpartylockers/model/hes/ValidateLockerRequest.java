package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.actor.ActorManagerCommunication;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HesValidateLockerModels.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/ValidateLockerRequest;", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "qrCode", ActorManagerCommunication.SetActorMappingAction.KEY_ACTOR, "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Actor;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Actor;)V", "getAccessPointId", "()Ljava/lang/String;", "getQrCode", "getActor", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Actor;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateLockerRequest {
    private final String accessPointId;
    private final Actor actor;
    private final String qrCode;

    public ValidateLockerRequest(String accessPointId, String qrCode, Actor actor) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        Intrinsics.checkNotNullParameter(actor, "actor");
        this.accessPointId = accessPointId;
        this.qrCode = qrCode;
        this.actor = actor;
    }

    public static /* synthetic */ ValidateLockerRequest copy$default(ValidateLockerRequest validateLockerRequest, String str, String str2, Actor actor, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = validateLockerRequest.accessPointId;
        }
        if ((i2 & 2) != 0) {
            str2 = validateLockerRequest.qrCode;
        }
        if ((i2 & 4) != 0) {
            actor = validateLockerRequest.actor;
        }
        return validateLockerRequest.copy(str, str2, actor);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQrCode() {
        return this.qrCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Actor getActor() {
        return this.actor;
    }

    public final ValidateLockerRequest copy(String accessPointId, String qrCode, Actor actor) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        Intrinsics.checkNotNullParameter(actor, "actor");
        return new ValidateLockerRequest(accessPointId, qrCode, actor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateLockerRequest)) {
            return false;
        }
        ValidateLockerRequest validateLockerRequest = (ValidateLockerRequest) other;
        return Intrinsics.areEqual(this.accessPointId, validateLockerRequest.accessPointId) && Intrinsics.areEqual(this.qrCode, validateLockerRequest.qrCode) && Intrinsics.areEqual(this.actor, validateLockerRequest.actor);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final Actor getActor() {
        return this.actor;
    }

    public final String getQrCode() {
        return this.qrCode;
    }

    public int hashCode() {
        return this.actor.hashCode() + c$$ExternalSyntheticOutline0.m(this.accessPointId.hashCode() * 31, 31, this.qrCode);
    }

    public String toString() {
        String str = this.accessPointId;
        String str2 = this.qrCode;
        Actor actor = this.actor;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ValidateLockerRequest(accessPointId=", str, ", qrCode=", str2, ", actor=");
        sbM.append(actor);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
