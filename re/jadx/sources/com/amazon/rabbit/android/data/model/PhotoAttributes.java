package com.amazon.rabbit.android.data.model;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnrichmentsDataTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/data/model/PhotoAttributes;", "", "attributeType", "", "photoIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAttributeType", "()Ljava/lang/String;", "getPhotoIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoAttributes {
    private final String attributeType;
    private final List<String> photoIds;

    public PhotoAttributes(String str, List<String> list) {
        this.attributeType = str;
        this.photoIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoAttributes copy$default(PhotoAttributes photoAttributes, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoAttributes.attributeType;
        }
        if ((i2 & 2) != 0) {
            list = photoAttributes.photoIds;
        }
        return photoAttributes.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttributeType() {
        return this.attributeType;
    }

    public final List<String> component2() {
        return this.photoIds;
    }

    public final PhotoAttributes copy(String attributeType, List<String> photoIds) {
        return new PhotoAttributes(attributeType, photoIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoAttributes)) {
            return false;
        }
        PhotoAttributes photoAttributes = (PhotoAttributes) other;
        return Intrinsics.areEqual(this.attributeType, photoAttributes.attributeType) && Intrinsics.areEqual(this.photoIds, photoAttributes.photoIds);
    }

    public final String getAttributeType() {
        return this.attributeType;
    }

    public final List<String> getPhotoIds() {
        return this.photoIds;
    }

    public int hashCode() {
        String str = this.attributeType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.photoIds;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("PhotoAttributes(attributeType=", this.attributeType, ", photoIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.photoIds);
    }
}
