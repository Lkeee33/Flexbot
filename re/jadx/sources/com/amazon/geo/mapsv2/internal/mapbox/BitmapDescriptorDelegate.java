package com.amazon.geo.mapsv2.internal.mapbox;

import com.amazon.maps.visual.internal.IBitmapDescriptorDelegate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.annotations.Icon;

/* JADX INFO: compiled from: BitmapDescriptorDelegate.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\rHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/amazon/geo/mapsv2/internal/mapbox/BitmapDescriptorDelegate;", "Lcom/amazon/maps/visual/internal/IBitmapDescriptorDelegate;", "mIcon", "Lorg/maplibre/android/annotations/Icon;", "mSource", "Lcom/amazon/maps/visual/internal/IBitmapDescriptorDelegate$BitmapSource;", "<init>", "(Lorg/maplibre/android/annotations/Icon;Lcom/amazon/maps/visual/internal/IBitmapDescriptorDelegate$BitmapSource;)V", "data", "", "getData", "()Ljava/lang/Object;", "id", "", "getId", "()Ljava/lang/String;", "bitmapSource", "getBitmapSource", "()Lcom/amazon/maps/visual/internal/IBitmapDescriptorDelegate$BitmapSource;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BitmapDescriptorDelegate implements IBitmapDescriptorDelegate {
    private final Icon mIcon;
    private final IBitmapDescriptorDelegate.BitmapSource mSource;

    public BitmapDescriptorDelegate(Icon mIcon, IBitmapDescriptorDelegate.BitmapSource mSource) {
        Intrinsics.checkNotNullParameter(mIcon, "mIcon");
        Intrinsics.checkNotNullParameter(mSource, "mSource");
        this.mIcon = mIcon;
        this.mSource = mSource;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final Icon getMIcon() {
        return this.mIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final IBitmapDescriptorDelegate.BitmapSource getMSource() {
        return this.mSource;
    }

    public static /* synthetic */ BitmapDescriptorDelegate copy$default(BitmapDescriptorDelegate bitmapDescriptorDelegate, Icon icon, IBitmapDescriptorDelegate.BitmapSource bitmapSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            icon = bitmapDescriptorDelegate.mIcon;
        }
        if ((i2 & 2) != 0) {
            bitmapSource = bitmapDescriptorDelegate.mSource;
        }
        return bitmapDescriptorDelegate.copy(icon, bitmapSource);
    }

    public final BitmapDescriptorDelegate copy(Icon mIcon, IBitmapDescriptorDelegate.BitmapSource mSource) {
        Intrinsics.checkNotNullParameter(mIcon, "mIcon");
        Intrinsics.checkNotNullParameter(mSource, "mSource");
        return new BitmapDescriptorDelegate(mIcon, mSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitmapDescriptorDelegate)) {
            return false;
        }
        BitmapDescriptorDelegate bitmapDescriptorDelegate = (BitmapDescriptorDelegate) other;
        return Intrinsics.areEqual(this.mIcon, bitmapDescriptorDelegate.mIcon) && this.mSource == bitmapDescriptorDelegate.mSource;
    }

    @Override // com.amazon.maps.visual.internal.IBitmapDescriptorDelegate
    public IBitmapDescriptorDelegate.BitmapSource getBitmapSource() {
        return this.mSource;
    }

    @Override // com.amazon.maps.visual.internal.IBitmapDescriptorDelegate
    public Object getData() {
        return this.mIcon;
    }

    @Override // com.amazon.maps.visual.internal.IBitmapDescriptorDelegate
    public String getId() {
        String str = this.mIcon.mId;
        Intrinsics.checkNotNullExpressionValue(str, "getId(...)");
        return str;
    }

    public int hashCode() {
        return this.mSource.hashCode() + (this.mIcon.hashCode() * 31);
    }

    public String toString() {
        return "BitmapDescriptorDelegate(mIcon=" + this.mIcon + ", mSource=" + this.mSource + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
