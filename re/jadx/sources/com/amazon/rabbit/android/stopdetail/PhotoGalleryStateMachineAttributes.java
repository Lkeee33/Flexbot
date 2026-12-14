package com.amazon.rabbit.android.stopdetail;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.model.PhotoAttributeType;
import com.amazon.rabbit.android.gallery.main.bric.GalleryModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailBuilder.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;", "", "stopId", "", "addressId", "photoAttributeType", "Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "galleryLoadedFrom", "galleryMode", "galleryModelList", "", "Lcom/amazon/rabbit/android/gallery/main/bric/GalleryModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getStopId", "()Ljava/lang/String;", "getAddressId", "getPhotoAttributeType", "()Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "getGalleryLoadedFrom", "getGalleryMode", "getGalleryModelList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoGalleryStateMachineAttributes {
    private final String addressId;
    private final String galleryLoadedFrom;
    private final String galleryMode;
    private final List<GalleryModel> galleryModelList;
    private final PhotoAttributeType photoAttributeType;
    private final String stopId;

    public PhotoGalleryStateMachineAttributes(String stopId, String addressId, PhotoAttributeType photoAttributeType, String galleryLoadedFrom, String galleryMode, List<GalleryModel> galleryModelList) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
        Intrinsics.checkNotNullParameter(galleryLoadedFrom, "galleryLoadedFrom");
        Intrinsics.checkNotNullParameter(galleryMode, "galleryMode");
        Intrinsics.checkNotNullParameter(galleryModelList, "galleryModelList");
        this.stopId = stopId;
        this.addressId = addressId;
        this.photoAttributeType = photoAttributeType;
        this.galleryLoadedFrom = galleryLoadedFrom;
        this.galleryMode = galleryMode;
        this.galleryModelList = galleryModelList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoGalleryStateMachineAttributes copy$default(PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String str, String str2, PhotoAttributeType photoAttributeType, String str3, String str4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoGalleryStateMachineAttributes.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = photoGalleryStateMachineAttributes.addressId;
        }
        if ((i2 & 4) != 0) {
            photoAttributeType = photoGalleryStateMachineAttributes.photoAttributeType;
        }
        if ((i2 & 8) != 0) {
            str3 = photoGalleryStateMachineAttributes.galleryLoadedFrom;
        }
        if ((i2 & 16) != 0) {
            str4 = photoGalleryStateMachineAttributes.galleryMode;
        }
        if ((i2 & 32) != 0) {
            list = photoGalleryStateMachineAttributes.galleryModelList;
        }
        String str5 = str4;
        List list2 = list;
        return photoGalleryStateMachineAttributes.copy(str, str2, photoAttributeType, str3, str5, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhotoAttributeType getPhotoAttributeType() {
        return this.photoAttributeType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGalleryLoadedFrom() {
        return this.galleryLoadedFrom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGalleryMode() {
        return this.galleryMode;
    }

    public final List<GalleryModel> component6() {
        return this.galleryModelList;
    }

    public final PhotoGalleryStateMachineAttributes copy(String stopId, String addressId, PhotoAttributeType photoAttributeType, String galleryLoadedFrom, String galleryMode, List<GalleryModel> galleryModelList) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
        Intrinsics.checkNotNullParameter(galleryLoadedFrom, "galleryLoadedFrom");
        Intrinsics.checkNotNullParameter(galleryMode, "galleryMode");
        Intrinsics.checkNotNullParameter(galleryModelList, "galleryModelList");
        return new PhotoGalleryStateMachineAttributes(stopId, addressId, photoAttributeType, galleryLoadedFrom, galleryMode, galleryModelList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoGalleryStateMachineAttributes)) {
            return false;
        }
        PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes = (PhotoGalleryStateMachineAttributes) other;
        return Intrinsics.areEqual(this.stopId, photoGalleryStateMachineAttributes.stopId) && Intrinsics.areEqual(this.addressId, photoGalleryStateMachineAttributes.addressId) && this.photoAttributeType == photoGalleryStateMachineAttributes.photoAttributeType && Intrinsics.areEqual(this.galleryLoadedFrom, photoGalleryStateMachineAttributes.galleryLoadedFrom) && Intrinsics.areEqual(this.galleryMode, photoGalleryStateMachineAttributes.galleryMode) && Intrinsics.areEqual(this.galleryModelList, photoGalleryStateMachineAttributes.galleryModelList);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getGalleryLoadedFrom() {
        return this.galleryLoadedFrom;
    }

    public final String getGalleryMode() {
        return this.galleryMode;
    }

    public final List<GalleryModel> getGalleryModelList() {
        return this.galleryModelList;
    }

    public final PhotoAttributeType getPhotoAttributeType() {
        return this.photoAttributeType;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        return this.galleryModelList.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.photoAttributeType.hashCode() + c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.addressId)) * 31, 31, this.galleryLoadedFrom), 31, this.galleryMode);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.addressId;
        PhotoAttributeType photoAttributeType = this.photoAttributeType;
        String str3 = this.galleryLoadedFrom;
        String str4 = this.galleryMode;
        List<GalleryModel> list = this.galleryModelList;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PhotoGalleryStateMachineAttributes(stopId=", str, ", addressId=", str2, ", photoAttributeType=");
        sbM.append(photoAttributeType);
        sbM.append(", galleryLoadedFrom=");
        sbM.append(str3);
        sbM.append(", galleryMode=");
        return Z$$ExternalSyntheticOutline0.m(str4, ", galleryModelList=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, list);
    }
}
