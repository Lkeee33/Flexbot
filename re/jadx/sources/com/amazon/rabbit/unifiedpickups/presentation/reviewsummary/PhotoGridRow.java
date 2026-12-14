package com.amazon.rabbit.unifiedpickups.presentation.reviewsummary;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.reviewsummary.CapturedPhoto;
import com.amazon.treeadapter.TreeNodeValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewSummaryRows.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/PhotoGridRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "photos", "", "Lcom/amazon/rabbit/android/onroad/core/reviewsummary/CapturedPhoto;", "<init>", "(Ljava/util/List;)V", "getPhotos", "()Ljava/util/List;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoGridRow implements TreeNodeValue {
    private final List<CapturedPhoto> photos;

    public PhotoGridRow(List<CapturedPhoto> photos) {
        Intrinsics.checkNotNullParameter(photos, "photos");
        this.photos = photos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoGridRow copy$default(PhotoGridRow photoGridRow, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = photoGridRow.photos;
        }
        return photoGridRow.copy(list);
    }

    public final List<CapturedPhoto> component1() {
        return this.photos;
    }

    public final PhotoGridRow copy(List<CapturedPhoto> photos) {
        Intrinsics.checkNotNullParameter(photos, "photos");
        return new PhotoGridRow(photos);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PhotoGridRow) && Intrinsics.areEqual(this.photos, ((PhotoGridRow) other).photos);
    }

    public final List<CapturedPhoto> getPhotos() {
        return this.photos;
    }

    public int hashCode() {
        return this.photos.hashCode();
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof PhotoGridRow)) {
            return false;
        }
        List<CapturedPhoto> list = this.photos;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((CapturedPhoto) it.next()).getPhotoId());
        }
        List<CapturedPhoto> list2 = ((PhotoGridRow) other).photos;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((CapturedPhoto) it2.next()).getPhotoId());
        }
        return Intrinsics.areEqual(arrayList, arrayList2);
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("PhotoGridRow(photos=", CrashDetailKeys.CLOSED_PARENTHESIS, this.photos);
    }
}
