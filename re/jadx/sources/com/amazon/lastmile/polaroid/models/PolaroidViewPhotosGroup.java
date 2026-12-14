package com.amazon.lastmile.polaroid.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.itinerary.models.PhotoAttributeType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PolaroidViewPhoto.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/polaroid/models/PolaroidViewPhotosGroup;", "", "type", "Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;", "list", "", "Lcom/amazon/lastmile/polaroid/models/PolaroidViewPhoto;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;Ljava/util/List;)V", "getType", "()Lcom/amazon/lastmile/itinerary/models/PhotoAttributeType;", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PolaroidViewPhotosGroup {
    public static final int $stable = 8;
    private final List<PolaroidViewPhoto> list;
    private final PhotoAttributeType type;

    public PolaroidViewPhotosGroup(PhotoAttributeType type, List<PolaroidViewPhoto> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(list, "list");
        this.type = type;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PolaroidViewPhotosGroup copy$default(PolaroidViewPhotosGroup polaroidViewPhotosGroup, PhotoAttributeType photoAttributeType, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            photoAttributeType = polaroidViewPhotosGroup.type;
        }
        if ((i2 & 2) != 0) {
            list = polaroidViewPhotosGroup.list;
        }
        return polaroidViewPhotosGroup.copy(photoAttributeType, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoAttributeType getType() {
        return this.type;
    }

    public final List<PolaroidViewPhoto> component2() {
        return this.list;
    }

    public final PolaroidViewPhotosGroup copy(PhotoAttributeType type, List<PolaroidViewPhoto> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(list, "list");
        return new PolaroidViewPhotosGroup(type, list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolaroidViewPhotosGroup)) {
            return false;
        }
        PolaroidViewPhotosGroup polaroidViewPhotosGroup = (PolaroidViewPhotosGroup) other;
        return this.type == polaroidViewPhotosGroup.type && Intrinsics.areEqual(this.list, polaroidViewPhotosGroup.list);
    }

    public final List<PolaroidViewPhoto> getList() {
        return this.list;
    }

    public final PhotoAttributeType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.list.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "PolaroidViewPhotosGroup(type=" + this.type + ", list=" + this.list + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
