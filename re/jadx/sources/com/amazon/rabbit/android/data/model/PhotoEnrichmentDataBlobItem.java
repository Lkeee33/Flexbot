package com.amazon.rabbit.android.data.model;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichmentsDataTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/model/PhotoEnrichmentDataBlobItem;", "", "addressId", "", "photoAttributes", "", "Lcom/amazon/rabbit/android/data/model/PhotoAttributes;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAddressId", "()Ljava/lang/String;", "getPhotoAttributes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoEnrichmentDataBlobItem {
    private final String addressId;
    private final List<PhotoAttributes> photoAttributes;

    public PhotoEnrichmentDataBlobItem(String str, List<PhotoAttributes> list) {
        this.addressId = str;
        this.photoAttributes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoEnrichmentDataBlobItem copy$default(PhotoEnrichmentDataBlobItem photoEnrichmentDataBlobItem, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoEnrichmentDataBlobItem.addressId;
        }
        if ((i2 & 2) != 0) {
            list = photoEnrichmentDataBlobItem.photoAttributes;
        }
        return photoEnrichmentDataBlobItem.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final List<PhotoAttributes> component2() {
        return this.photoAttributes;
    }

    public final PhotoEnrichmentDataBlobItem copy(String addressId, List<PhotoAttributes> photoAttributes) {
        return new PhotoEnrichmentDataBlobItem(addressId, photoAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoEnrichmentDataBlobItem)) {
            return false;
        }
        PhotoEnrichmentDataBlobItem photoEnrichmentDataBlobItem = (PhotoEnrichmentDataBlobItem) other;
        return Intrinsics.areEqual(this.addressId, photoEnrichmentDataBlobItem.addressId) && Intrinsics.areEqual(this.photoAttributes, photoEnrichmentDataBlobItem.photoAttributes);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final List<PhotoAttributes> getPhotoAttributes() {
        return this.photoAttributes;
    }

    public int hashCode() {
        String str = this.addressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PhotoAttributes> list = this.photoAttributes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("PhotoEnrichmentDataBlobItem(addressId=", this.addressId, ", photoAttributes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.photoAttributes);
    }
}
