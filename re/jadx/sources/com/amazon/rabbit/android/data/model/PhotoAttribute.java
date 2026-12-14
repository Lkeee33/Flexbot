package com.amazon.rabbit.android.data.model;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichmentsDataTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/data/model/PhotoAttribute;", "", "addressId", "", "stopId", "photoId", "attributeType", "Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "filePath", "order", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;Ljava/lang/String;J)V", "getAddressId", "()Ljava/lang/String;", "getStopId", "getPhotoId", "getAttributeType", "()Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "getFilePath", "setFilePath", "(Ljava/lang/String;)V", "getOrder", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoAttribute {
    private final String addressId;
    private final PhotoAttributeType attributeType;
    private String filePath;
    private final long order;
    private final String photoId;
    private final String stopId;

    public PhotoAttribute(String addressId, String stopId, String photoId, PhotoAttributeType attributeType, String str, long j2) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(attributeType, "attributeType");
        this.addressId = addressId;
        this.stopId = stopId;
        this.photoId = photoId;
        this.attributeType = attributeType;
        this.filePath = str;
        this.order = j2;
    }

    public static /* synthetic */ PhotoAttribute copy$default(PhotoAttribute photoAttribute, String str, String str2, String str3, PhotoAttributeType photoAttributeType, String str4, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoAttribute.addressId;
        }
        if ((i2 & 2) != 0) {
            str2 = photoAttribute.stopId;
        }
        if ((i2 & 4) != 0) {
            str3 = photoAttribute.photoId;
        }
        if ((i2 & 8) != 0) {
            photoAttributeType = photoAttribute.attributeType;
        }
        if ((i2 & 16) != 0) {
            str4 = photoAttribute.filePath;
        }
        if ((i2 & 32) != 0) {
            j2 = photoAttribute.order;
        }
        long j3 = j2;
        String str5 = str4;
        String str6 = str3;
        return photoAttribute.copy(str, str2, str6, photoAttributeType, str5, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PhotoAttributeType getAttributeType() {
        return this.attributeType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getOrder() {
        return this.order;
    }

    public final PhotoAttribute copy(String addressId, String stopId, String photoId, PhotoAttributeType attributeType, String filePath, long order) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(attributeType, "attributeType");
        return new PhotoAttribute(addressId, stopId, photoId, attributeType, filePath, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoAttribute)) {
            return false;
        }
        PhotoAttribute photoAttribute = (PhotoAttribute) other;
        return Intrinsics.areEqual(this.addressId, photoAttribute.addressId) && Intrinsics.areEqual(this.stopId, photoAttribute.stopId) && Intrinsics.areEqual(this.photoId, photoAttribute.photoId) && this.attributeType == photoAttribute.attributeType && Intrinsics.areEqual(this.filePath, photoAttribute.filePath) && this.order == photoAttribute.order;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final PhotoAttributeType getAttributeType() {
        return this.attributeType;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final long getOrder() {
        return this.order;
    }

    public final String getPhotoId() {
        return this.photoId;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        int iHashCode = (this.attributeType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.addressId.hashCode() * 31, 31, this.stopId), 31, this.photoId)) * 31;
        String str = this.filePath;
        return Long.hashCode(this.order) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public String toString() {
        String str = this.addressId;
        String str2 = this.stopId;
        String str3 = this.photoId;
        PhotoAttributeType photoAttributeType = this.attributeType;
        String str4 = this.filePath;
        long j2 = this.order;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PhotoAttribute(addressId=", str, ", stopId=", str2, ", photoId=");
        sbM.append(str3);
        sbM.append(", attributeType=");
        sbM.append(photoAttributeType);
        sbM.append(", filePath=");
        Z$$ExternalSyntheticOutline0.m(j2, str4, ", order=", sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
