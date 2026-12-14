package com.amazon.flex.scheduling.vegas.presentation.views;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VegasViewsResourceManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/views/VegasImageResource;", "", "imageResourceId", "", "tintResourceId", "<init>", "(ILjava/lang/Integer;)V", "getImageResourceId", "()I", "getTintResourceId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ILjava/lang/Integer;)Lcom/amazon/flex/scheduling/vegas/presentation/views/VegasImageResource;", "equals", "", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VegasImageResource {
    public static final int $stable = 0;
    private final int imageResourceId;
    private final Integer tintResourceId;

    public VegasImageResource(int i2, Integer num) {
        this.imageResourceId = i2;
        this.tintResourceId = num;
    }

    public /* synthetic */ VegasImageResource(int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : num);
    }

    public static /* synthetic */ VegasImageResource copy$default(VegasImageResource vegasImageResource, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = vegasImageResource.imageResourceId;
        }
        if ((i3 & 2) != 0) {
            num = vegasImageResource.tintResourceId;
        }
        return vegasImageResource.copy(i2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getImageResourceId() {
        return this.imageResourceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTintResourceId() {
        return this.tintResourceId;
    }

    public final VegasImageResource copy(int imageResourceId, Integer tintResourceId) {
        return new VegasImageResource(imageResourceId, tintResourceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VegasImageResource)) {
            return false;
        }
        VegasImageResource vegasImageResource = (VegasImageResource) other;
        return this.imageResourceId == vegasImageResource.imageResourceId && Intrinsics.areEqual(this.tintResourceId, vegasImageResource.tintResourceId);
    }

    public final int getImageResourceId() {
        return this.imageResourceId;
    }

    public final Integer getTintResourceId() {
        return this.tintResourceId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.imageResourceId) * 31;
        Integer num = this.tintResourceId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "VegasImageResource(imageResourceId=" + this.imageResourceId + ", tintResourceId=" + this.tintResourceId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
