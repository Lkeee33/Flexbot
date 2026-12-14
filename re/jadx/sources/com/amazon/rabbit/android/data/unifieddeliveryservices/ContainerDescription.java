package com.amazon.rabbit.android.data.unifieddeliveryservices;

import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportationWasteForm.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ContainerDescription;", "", ShipperContainerMessagePayload.CONTAINER_TYPE, "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ContainerType;", "otherTypeDescription", "", "<init>", "(Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ContainerType;Ljava/lang/String;)V", "getContainerType", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ContainerType;", "getOtherTypeDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContainerDescription {
    private final ContainerType containerType;
    private final String otherTypeDescription;

    public ContainerDescription(ContainerType containerType, String str) {
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        this.containerType = containerType;
        this.otherTypeDescription = str;
    }

    public /* synthetic */ ContainerDescription(ContainerType containerType, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(containerType, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ContainerDescription copy$default(ContainerDescription containerDescription, ContainerType containerType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            containerType = containerDescription.containerType;
        }
        if ((i2 & 2) != 0) {
            str = containerDescription.otherTypeDescription;
        }
        return containerDescription.copy(containerType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContainerType getContainerType() {
        return this.containerType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOtherTypeDescription() {
        return this.otherTypeDescription;
    }

    public final ContainerDescription copy(ContainerType containerType, String otherTypeDescription) {
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        return new ContainerDescription(containerType, otherTypeDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerDescription)) {
            return false;
        }
        ContainerDescription containerDescription = (ContainerDescription) other;
        return this.containerType == containerDescription.containerType && Intrinsics.areEqual(this.otherTypeDescription, containerDescription.otherTypeDescription);
    }

    public final ContainerType getContainerType() {
        return this.containerType;
    }

    public final String getOtherTypeDescription() {
        return this.otherTypeDescription;
    }

    public int hashCode() {
        int iHashCode = this.containerType.hashCode() * 31;
        String str = this.otherTypeDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ContainerDescription(containerType=" + this.containerType + ", otherTypeDescription=" + this.otherTypeDescription + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
