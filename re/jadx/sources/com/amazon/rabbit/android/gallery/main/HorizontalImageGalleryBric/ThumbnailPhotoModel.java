package com.amazon.rabbit.android.gallery.main.HorizontalImageGalleryBric;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.data.model.PhotoAttributeType;
import com.amazon.rabbit.android.gallery.main.bric.GalleryModel;
import com.amazon.rabbit.android.gallery.metrics.GalleryPhotoSource;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HorizontalImageGalleryAlbumContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 42\u00020\u0001:\u00014BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ja\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020#HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00065"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ThumbnailPhotoModel;", "Landroid/os/Parcelable;", "label", "", "uri", "photoAttributeType", "Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "galleryModelList", "", "Lcom/amazon/rabbit/android/gallery/main/bric/GalleryModel;", "stopId", "addressId", "photoId", "photoSource", "Lcom/amazon/rabbit/android/gallery/metrics/GalleryPhotoSource;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/gallery/metrics/GalleryPhotoSource;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getLabel", "()Ljava/lang/String;", "getUri", "getPhotoAttributeType", "()Lcom/amazon/rabbit/android/data/model/PhotoAttributeType;", "getGalleryModelList", "()Ljava/util/List;", "getStopId", "getAddressId", "getPhotoId", "getPhotoSource", "()Lcom/amazon/rabbit/android/gallery/metrics/GalleryPhotoSource;", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ThumbnailPhotoModel implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String addressId;
    private final List<GalleryModel> galleryModelList;
    private final String label;
    private final PhotoAttributeType photoAttributeType;
    private final String photoId;
    private final GalleryPhotoSource photoSource;
    private final String stopId;
    private final String uri;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.gallery.main.HorizontalImageGalleryBric.ThumbnailPhotoModel$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HorizontalImageGalleryAlbumContract.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ThumbnailPhotoModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ThumbnailPhotoModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ThumbnailPhotoModel;", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ThumbnailPhotoModel> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThumbnailPhotoModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ThumbnailPhotoModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThumbnailPhotoModel[] newArray(int size) {
            return new ThumbnailPhotoModel[size];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ThumbnailPhotoModel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        PhotoAttributeType photoAttributeType = PhotoAttributeType.values()[parcel.readInt()];
        List listCreateTypedArrayList = parcel.createTypedArrayList(GalleryModel.INSTANCE);
        List listEmptyList = listCreateTypedArrayList == null ? CollectionsKt__CollectionsKt.emptyList() : listCreateTypedArrayList;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        String str4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this(str, str2, photoAttributeType, listEmptyList, str3, str4, string5 == null ? "" : string5, GalleryPhotoSource.INSTANCE.fromOrdinal(parcel.readInt()));
    }

    public ThumbnailPhotoModel(String label, String uri, PhotoAttributeType photoAttributeType, List<GalleryModel> galleryModelList, String stopId, String addressId, String photoId, GalleryPhotoSource galleryPhotoSource) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
        Intrinsics.checkNotNullParameter(galleryModelList, "galleryModelList");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        this.label = label;
        this.uri = uri;
        this.photoAttributeType = photoAttributeType;
        this.galleryModelList = galleryModelList;
        this.stopId = stopId;
        this.addressId = addressId;
        this.photoId = photoId;
        this.photoSource = galleryPhotoSource;
    }

    public /* synthetic */ ThumbnailPhotoModel(String str, String str2, PhotoAttributeType photoAttributeType, List list, String str3, String str4, String str5, GalleryPhotoSource galleryPhotoSource, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, photoAttributeType, list, str3, str4, str5, (i2 & 128) != 0 ? GalleryPhotoSource.POLAROID : galleryPhotoSource);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ThumbnailPhotoModel copy$default(ThumbnailPhotoModel thumbnailPhotoModel, String str, String str2, PhotoAttributeType photoAttributeType, List list, String str3, String str4, String str5, GalleryPhotoSource galleryPhotoSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = thumbnailPhotoModel.label;
        }
        if ((i2 & 2) != 0) {
            str2 = thumbnailPhotoModel.uri;
        }
        if ((i2 & 4) != 0) {
            photoAttributeType = thumbnailPhotoModel.photoAttributeType;
        }
        if ((i2 & 8) != 0) {
            list = thumbnailPhotoModel.galleryModelList;
        }
        if ((i2 & 16) != 0) {
            str3 = thumbnailPhotoModel.stopId;
        }
        if ((i2 & 32) != 0) {
            str4 = thumbnailPhotoModel.addressId;
        }
        if ((i2 & 64) != 0) {
            str5 = thumbnailPhotoModel.photoId;
        }
        if ((i2 & 128) != 0) {
            galleryPhotoSource = thumbnailPhotoModel.photoSource;
        }
        String str6 = str5;
        GalleryPhotoSource galleryPhotoSource2 = galleryPhotoSource;
        String str7 = str3;
        String str8 = str4;
        return thumbnailPhotoModel.copy(str, str2, photoAttributeType, list, str7, str8, str6, galleryPhotoSource2);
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
    public final PhotoAttributeType getPhotoAttributeType() {
        return this.photoAttributeType;
    }

    public final List<GalleryModel> component4() {
        return this.galleryModelList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final GalleryPhotoSource getPhotoSource() {
        return this.photoSource;
    }

    public final ThumbnailPhotoModel copy(String label, String uri, PhotoAttributeType photoAttributeType, List<GalleryModel> galleryModelList, String stopId, String addressId, String photoId, GalleryPhotoSource photoSource) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(photoAttributeType, "photoAttributeType");
        Intrinsics.checkNotNullParameter(galleryModelList, "galleryModelList");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        return new ThumbnailPhotoModel(label, uri, photoAttributeType, galleryModelList, stopId, addressId, photoId, photoSource);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThumbnailPhotoModel)) {
            return false;
        }
        ThumbnailPhotoModel thumbnailPhotoModel = (ThumbnailPhotoModel) other;
        return Intrinsics.areEqual(this.label, thumbnailPhotoModel.label) && Intrinsics.areEqual(this.uri, thumbnailPhotoModel.uri) && this.photoAttributeType == thumbnailPhotoModel.photoAttributeType && Intrinsics.areEqual(this.galleryModelList, thumbnailPhotoModel.galleryModelList) && Intrinsics.areEqual(this.stopId, thumbnailPhotoModel.stopId) && Intrinsics.areEqual(this.addressId, thumbnailPhotoModel.addressId) && Intrinsics.areEqual(this.photoId, thumbnailPhotoModel.photoId) && this.photoSource == thumbnailPhotoModel.photoSource;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final List<GalleryModel> getGalleryModelList() {
        return this.galleryModelList;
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

    public final String getStopId() {
        return this.stopId;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.photoAttributeType.hashCode() + c$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, 31, this.uri)) * 31, 31, this.galleryModelList), 31, this.stopId), 31, this.addressId), 31, this.photoId);
        GalleryPhotoSource galleryPhotoSource = this.photoSource;
        return iM + (galleryPhotoSource == null ? 0 : galleryPhotoSource.hashCode());
    }

    public String toString() {
        String str = this.label;
        String str2 = this.uri;
        PhotoAttributeType photoAttributeType = this.photoAttributeType;
        List<GalleryModel> list = this.galleryModelList;
        String str3 = this.stopId;
        String str4 = this.addressId;
        String str5 = this.photoId;
        GalleryPhotoSource galleryPhotoSource = this.photoSource;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ThumbnailPhotoModel(label=", str, ", uri=", str2, ", photoAttributeType=");
        sbM.append(photoAttributeType);
        sbM.append(", galleryModelList=");
        sbM.append(list);
        sbM.append(", stopId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", addressId=", str4, ", photoId=");
        sbM.append(str5);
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
        parcel.writeInt(this.photoAttributeType.ordinal());
        parcel.writeTypedList(this.galleryModelList);
        parcel.writeString(this.stopId);
        parcel.writeString(this.addressId);
        parcel.writeString(this.photoId);
        GalleryPhotoSource galleryPhotoSource = this.photoSource;
        if (galleryPhotoSource == null) {
            galleryPhotoSource = GalleryPhotoSource.POLAROID;
        }
        parcel.writeInt(galleryPhotoSource.ordinal());
    }
}
