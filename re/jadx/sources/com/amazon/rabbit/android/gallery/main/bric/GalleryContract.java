package com.amazon.rabbit.android.gallery.main.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageGalleryContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\u000b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/gallery/main/bric/GalleryContract;", "", "galleryModelList", "Ljava/util/ArrayList;", "Lcom/amazon/rabbit/android/gallery/main/bric/GalleryModel;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getGalleryModelList", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidGallery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GalleryContract {
    private final ArrayList<GalleryModel> galleryModelList;

    public GalleryContract(ArrayList<GalleryModel> galleryModelList) {
        Intrinsics.checkNotNullParameter(galleryModelList, "galleryModelList");
        this.galleryModelList = galleryModelList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalleryContract copy$default(GalleryContract galleryContract, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = galleryContract.galleryModelList;
        }
        return galleryContract.copy(arrayList);
    }

    public final ArrayList<GalleryModel> component1() {
        return this.galleryModelList;
    }

    public final GalleryContract copy(ArrayList<GalleryModel> galleryModelList) {
        Intrinsics.checkNotNullParameter(galleryModelList, "galleryModelList");
        return new GalleryContract(galleryModelList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GalleryContract) && Intrinsics.areEqual(this.galleryModelList, ((GalleryContract) other).galleryModelList);
    }

    public final ArrayList<GalleryModel> getGalleryModelList() {
        return this.galleryModelList;
    }

    public int hashCode() {
        return this.galleryModelList.hashCode();
    }

    public String toString() {
        return "GalleryContract(galleryModelList=" + this.galleryModelList + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
