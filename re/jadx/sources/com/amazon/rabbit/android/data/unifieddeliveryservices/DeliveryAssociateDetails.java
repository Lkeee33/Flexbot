package com.amazon.rabbit.android.data.unifieddeliveryservices;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportationWasteForm.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryAssociateDetails;", "", "base64Signature", "", "<init>", "(Ljava/lang/String;)V", "getBase64Signature", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryAssociateDetails {
    private final String base64Signature;

    /* JADX WARN: Multi-variable type inference failed */
    public DeliveryAssociateDetails() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DeliveryAssociateDetails(String str) {
        this.base64Signature = str;
    }

    public /* synthetic */ DeliveryAssociateDetails(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ DeliveryAssociateDetails copy$default(DeliveryAssociateDetails deliveryAssociateDetails, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deliveryAssociateDetails.base64Signature;
        }
        return deliveryAssociateDetails.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBase64Signature() {
        return this.base64Signature;
    }

    public final DeliveryAssociateDetails copy(String base64Signature) {
        return new DeliveryAssociateDetails(base64Signature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeliveryAssociateDetails) && Intrinsics.areEqual(this.base64Signature, ((DeliveryAssociateDetails) other).base64Signature);
    }

    public final String getBase64Signature() {
        return this.base64Signature;
    }

    public int hashCode() {
        String str = this.base64Signature;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DeliveryAssociateDetails(base64Signature=", this.base64Signature, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
