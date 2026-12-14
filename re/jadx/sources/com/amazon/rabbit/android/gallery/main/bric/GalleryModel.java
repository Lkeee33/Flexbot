package com.amazon.rabbit.android.gallery.main.bric;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageGalleryContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B/\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0019\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/bric/GalleryModel;", "Landroid/os/Parcelable;", "photoList", "Ljava/util/ArrayList;", "Lcom/amazon/rabbit/android/gallery/main/bric/PhotoModel;", "Lkotlin/collections/ArrayList;", "displayText", "", "stopId", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getPhotoList", "()Ljava/util/ArrayList;", "getDisplayText", "()Ljava/lang/String;", "getStopId", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GalleryModel implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String displayText;
    private final ArrayList<PhotoModel> photoList;
    private final String stopId;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.gallery.main.bric.GalleryModel$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ImageGalleryContract.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/bric/GalleryModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/gallery/main/bric/GalleryModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/gallery/main/bric/GalleryModel;", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<GalleryModel> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GalleryModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GalleryModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GalleryModel[] newArray(int size) {
            return new GalleryModel[size];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GalleryModel(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(PhotoModel.INSTANCE);
        arrayListCreateTypedArrayList = arrayListCreateTypedArrayList == null ? new ArrayList() : arrayListCreateTypedArrayList;
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        this(arrayListCreateTypedArrayList, string, string2 != null ? string2 : "");
    }

    public GalleryModel(ArrayList<PhotoModel> photoList, String displayText, String stopId) {
        Intrinsics.checkNotNullParameter(photoList, "photoList");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.photoList = photoList;
        this.displayText = displayText;
        this.stopId = stopId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalleryModel copy$default(GalleryModel galleryModel, ArrayList arrayList, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = galleryModel.photoList;
        }
        if ((i2 & 2) != 0) {
            str = galleryModel.displayText;
        }
        if ((i2 & 4) != 0) {
            str2 = galleryModel.stopId;
        }
        return galleryModel.copy(arrayList, str, str2);
    }

    public final ArrayList<PhotoModel> component1() {
        return this.photoList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final GalleryModel copy(ArrayList<PhotoModel> photoList, String displayText, String stopId) {
        Intrinsics.checkNotNullParameter(photoList, "photoList");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new GalleryModel(photoList, displayText, stopId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryModel)) {
            return false;
        }
        GalleryModel galleryModel = (GalleryModel) other;
        return Intrinsics.areEqual(this.photoList, galleryModel.photoList) && Intrinsics.areEqual(this.displayText, galleryModel.displayText) && Intrinsics.areEqual(this.stopId, galleryModel.stopId);
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final ArrayList<PhotoModel> getPhotoList() {
        return this.photoList;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        return this.stopId.hashCode() + c$$ExternalSyntheticOutline0.m(this.photoList.hashCode() * 31, 31, this.displayText);
    }

    public String toString() {
        ArrayList<PhotoModel> arrayList = this.photoList;
        String str = this.displayText;
        String str2 = this.stopId;
        StringBuilder sb = new StringBuilder("GalleryModel(photoList=");
        sb.append(arrayList);
        sb.append(", displayText=");
        sb.append(str);
        sb.append(", stopId=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeTypedList(this.photoList);
        parcel.writeString(this.displayText);
        parcel.writeString(this.stopId);
    }
}
