package com.amazon.rabbit.android.data.model;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichmentsDataTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/data/model/GuidancePhotoAttribute;", "", "attributeType", "", "reasonCode", "addressId", "guidancePhotoDataList", "", "Lcom/amazon/rabbit/android/data/model/GuidancePhotoData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAttributeType", "()Ljava/lang/String;", "getReasonCode", "getAddressId", "getGuidancePhotoDataList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GuidancePhotoAttribute {
    private final String addressId;
    private final String attributeType;
    private final List<GuidancePhotoData> guidancePhotoDataList;
    private final String reasonCode;

    public GuidancePhotoAttribute(String attributeType, String reasonCode, String addressId, List<GuidancePhotoData> guidancePhotoDataList) {
        Intrinsics.checkNotNullParameter(attributeType, "attributeType");
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(guidancePhotoDataList, "guidancePhotoDataList");
        this.attributeType = attributeType;
        this.reasonCode = reasonCode;
        this.addressId = addressId;
        this.guidancePhotoDataList = guidancePhotoDataList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuidancePhotoAttribute copy$default(GuidancePhotoAttribute guidancePhotoAttribute, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = guidancePhotoAttribute.attributeType;
        }
        if ((i2 & 2) != 0) {
            str2 = guidancePhotoAttribute.reasonCode;
        }
        if ((i2 & 4) != 0) {
            str3 = guidancePhotoAttribute.addressId;
        }
        if ((i2 & 8) != 0) {
            list = guidancePhotoAttribute.guidancePhotoDataList;
        }
        return guidancePhotoAttribute.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttributeType() {
        return this.attributeType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final List<GuidancePhotoData> component4() {
        return this.guidancePhotoDataList;
    }

    public final GuidancePhotoAttribute copy(String attributeType, String reasonCode, String addressId, List<GuidancePhotoData> guidancePhotoDataList) {
        Intrinsics.checkNotNullParameter(attributeType, "attributeType");
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(guidancePhotoDataList, "guidancePhotoDataList");
        return new GuidancePhotoAttribute(attributeType, reasonCode, addressId, guidancePhotoDataList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuidancePhotoAttribute)) {
            return false;
        }
        GuidancePhotoAttribute guidancePhotoAttribute = (GuidancePhotoAttribute) other;
        return Intrinsics.areEqual(this.attributeType, guidancePhotoAttribute.attributeType) && Intrinsics.areEqual(this.reasonCode, guidancePhotoAttribute.reasonCode) && Intrinsics.areEqual(this.addressId, guidancePhotoAttribute.addressId) && Intrinsics.areEqual(this.guidancePhotoDataList, guidancePhotoAttribute.guidancePhotoDataList);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getAttributeType() {
        return this.attributeType;
    }

    public final List<GuidancePhotoData> getGuidancePhotoDataList() {
        return this.guidancePhotoDataList;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public int hashCode() {
        return this.guidancePhotoDataList.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.attributeType.hashCode() * 31, 31, this.reasonCode), 31, this.addressId);
    }

    public String toString() {
        String str = this.attributeType;
        String str2 = this.reasonCode;
        return Z$$ExternalSyntheticOutline0.m(this.addressId, ", guidancePhotoDataList=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("GuidancePhotoAttribute(attributeType=", str, ", reasonCode=", str2, ", addressId="), this.guidancePhotoDataList);
    }
}
