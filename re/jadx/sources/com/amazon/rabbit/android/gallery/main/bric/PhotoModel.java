package com.amazon.rabbit.android.gallery.main.bric;

import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.data.model.PhotoAttributeType;
import com.amazon.rabbit.android.gallery.metrics.GalleryPhotoSource;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageGalleryContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\r\u0010\u0011J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0016J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J]\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u00020 HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/bric/PhotoModel;", "Landroid/os/Parcelable;", "label", "", "uri", "stopId", "addressId", "photoId", "photoAttributeType", "Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "reasonCode", "photoSource", "Lcom/amazon/rabbit/android/gallery/metrics/GalleryPhotoSource;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;Ljava/lang/String;Lcom/amazon/rabbit/android/gallery/metrics/GalleryPhotoSource;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getLabel", "()Ljava/lang/String;", "getUri", "getStopId", "getAddressId", "getPhotoId", "getPhotoAttributeType", "()Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "getReasonCode", "getPhotoSource", "()Lcom/amazon/rabbit/android/gallery/metrics/GalleryPhotoSource;", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoModel implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String addressId;
    private final String label;
    private final PhotoAttributeType photoAttributeType;
    private final String photoId;
    private final GalleryPhotoSource photoSource;
    private final String reasonCode;
    private final String stopId;
    private final String uri;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.gallery.main.bric.PhotoModel$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ImageGalleryContract.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/bric/PhotoModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/gallery/main/bric/PhotoModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/gallery/main/bric/PhotoModel;", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<PhotoModel> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PhotoModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhotoModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PhotoModel[] newArray(int size) {
            return new PhotoModel[size];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PhotoModel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        String str4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this(str, str2, str3, str4, string5 == null ? "" : string5, PhotoAttributeType.values()[parcel.readInt()], null, GalleryPhotoSource.INSTANCE.fromOrdinal(parcel.readInt()), 64, null);
    }

    public PhotoModel(String label, String uri, String stopId, String addressId, String photoId, PhotoAttributeType photoAttributeType, String str, GalleryPhotoSource galleryPhotoSource) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
        this.label = label;
        this.uri = uri;
        this.stopId = stopId;
        this.addressId = addressId;
        this.photoId = photoId;
        this.photoAttributeType = photoAttributeType;
        this.reasonCode = str;
        this.photoSource = galleryPhotoSource;
    }

    public /* synthetic */ PhotoModel(String str, String str2, String str3, String str4, String str5, PhotoAttributeType photoAttributeType, String str6, GalleryPhotoSource galleryPhotoSource, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, photoAttributeType, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? GalleryPhotoSource.POLAROID : galleryPhotoSource);
    }

    public static /* synthetic */ PhotoModel copy$default(PhotoModel photoModel, String str, String str2, String str3, String str4, String str5, PhotoAttributeType photoAttributeType, String str6, GalleryPhotoSource galleryPhotoSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoModel.label;
        }
        if ((i2 & 2) != 0) {
            str2 = photoModel.uri;
        }
        if ((i2 & 4) != 0) {
            str3 = photoModel.stopId;
        }
        if ((i2 & 8) != 0) {
            str4 = photoModel.addressId;
        }
        if ((i2 & 16) != 0) {
            str5 = photoModel.photoId;
        }
        if ((i2 & 32) != 0) {
            photoAttributeType = photoModel.photoAttributeType;
        }
        if ((i2 & 64) != 0) {
            str6 = photoModel.reasonCode;
        }
        if ((i2 & 128) != 0) {
            galleryPhotoSource = photoModel.photoSource;
        }
        String str7 = str6;
        GalleryPhotoSource galleryPhotoSource2 = galleryPhotoSource;
        String str8 = str5;
        PhotoAttributeType photoAttributeType2 = photoAttributeType;
        return photoModel.copy(str, str2, str3, str4, str8, photoAttributeType2, str7, galleryPhotoSource2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PhotoAttributeType getPhotoAttributeType() {
        return this.photoAttributeType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GalleryPhotoSource getPhotoSource() {
        return this.photoSource;
    }

    public final PhotoModel copy(String label, String uri, String stopId, String addressId, String photoId, PhotoAttributeType photoAttributeType, String reasonCode, GalleryPhotoSource photoSource) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
        return new PhotoModel(label, uri, stopId, addressId, photoId, photoAttributeType, reasonCode, photoSource);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoModel)) {
            return false;
        }
        PhotoModel photoModel = (PhotoModel) other;
        return Intrinsics.areEqual(this.label, photoModel.label) && Intrinsics.areEqual(this.uri, photoModel.uri) && Intrinsics.areEqual(this.stopId, photoModel.stopId) && Intrinsics.areEqual(this.addressId, photoModel.addressId) && Intrinsics.areEqual(this.photoId, photoModel.photoId) && this.photoAttributeType == photoModel.photoAttributeType && Intrinsics.areEqual(this.reasonCode, photoModel.reasonCode) && this.photoSource == photoModel.photoSource;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final PhotoAttributeType getPhotoAttributeType() {
        return this.photoAttributeType;
    }

    public final String getPhotoId() {
        return this.photoId;
    }

    public final GalleryPhotoSource getPhotoSource() {
        return this.photoSource;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = (this.photoAttributeType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, 31, this.uri), 31, this.stopId), 31, this.addressId), 31, this.photoId)) * 31;
        String str = this.reasonCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GalleryPhotoSource galleryPhotoSource = this.photoSource;
        return iHashCode2 + (galleryPhotoSource != null ? galleryPhotoSource.hashCode() : 0);
    }

    public String toString() {
        String str = this.label;
        String str2 = this.uri;
        String str3 = this.stopId;
        String str4 = this.addressId;
        String str5 = this.photoId;
        PhotoAttributeType photoAttributeType = this.photoAttributeType;
        String str6 = this.reasonCode;
        GalleryPhotoSource galleryPhotoSource = this.photoSource;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PhotoModel(label=", str, ", uri=", str2, ", stopId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", addressId=", str4, ", photoId=");
        sbM.append(str5);
        sbM.append(", photoAttributeType=");
        sbM.append(photoAttributeType);
        sbM.append(", reasonCode=");
        sbM.append(str6);
        sbM.append(", photoSource=");
        sbM.append(galleryPhotoSource);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.label);
        parcel.writeString(this.uri);
        parcel.writeString(this.stopId);
        parcel.writeString(this.addressId);
        parcel.writeString(this.photoId);
        parcel.writeInt(this.photoAttributeType.ordinal());
        GalleryPhotoSource galleryPhotoSource = this.photoSource;
        if (galleryPhotoSource == null) {
            galleryPhotoSource = GalleryPhotoSource.POLAROID;
        }
        parcel.writeInt(galleryPhotoSource.ordinal());
    }
}
