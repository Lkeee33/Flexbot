package com.amazon.maps.visual.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapPadding.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000fJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0011J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006%"}, d2 = {"Lcom/amazon/maps/visual/model/MapPadding;", "Landroid/os/Parcelable;", "leftPadding", "", "topPadding", "rightPadding", "bottomPadding", "<init>", "(DDDD)V", "getLeftPadding", "()D", "getTopPadding", "getRightPadding", "getBottomPadding", "getPadding", "", "getIntPadding", "", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapPadding implements Parcelable {
    public static final int BOTTOM_PADDING_INDEX = 3;
    public static final int LEFT_PADDING_INDEX = 0;
    public static final int RIGHT_PADDING_INDEX = 2;
    public static final int TOP_PADDING_INDEX = 1;
    private final double bottomPadding;
    private final double leftPadding;
    private final double rightPadding;
    private final double topPadding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<MapPadding> CREATOR = new Creator();

    /* JADX INFO: compiled from: MapPadding.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007J\u0016\u0010\u000e\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0007J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\rH\u0007J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visual/model/MapPadding$Companion;", "", "<init>", "()V", "LEFT_PADDING_INDEX", "", "TOP_PADDING_INDEX", "RIGHT_PADDING_INDEX", "BOTTOM_PADDING_INDEX", "fromDoublePadding", "Lcom/amazon/maps/visual/model/MapPadding;", ViewProps.PADDING, "", "", "fromIntPadding", "fromSingleDouble", "value", "fromSingleInt", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final MapPadding fromDoublePadding(List<Double> padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new MapPadding(padding.get(0).doubleValue(), padding.get(1).doubleValue(), padding.get(2).doubleValue(), padding.get(3).doubleValue());
        }

        @JvmStatic
        public final MapPadding fromIntPadding(List<Integer> padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new MapPadding(padding.get(0).intValue(), padding.get(1).intValue(), padding.get(2).intValue(), padding.get(3).intValue());
        }

        @JvmStatic
        public final MapPadding fromSingleDouble(double value) {
            return new MapPadding(value, value, value, value);
        }

        @JvmStatic
        public final MapPadding fromSingleInt(int value) {
            return fromSingleDouble(value);
        }
    }

    /* JADX INFO: compiled from: MapPadding.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MapPadding> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MapPadding createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MapPadding(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MapPadding[] newArray(int i2) {
            return new MapPadding[i2];
        }
    }

    public MapPadding(double d2, double d3, double d4, double d5) {
        this.leftPadding = d2;
        this.topPadding = d3;
        this.rightPadding = d4;
        this.bottomPadding = d5;
    }

    public static /* synthetic */ MapPadding copy$default(MapPadding mapPadding, double d2, double d3, double d4, double d5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = mapPadding.leftPadding;
        }
        double d6 = d2;
        if ((i2 & 2) != 0) {
            d3 = mapPadding.topPadding;
        }
        double d7 = d3;
        if ((i2 & 4) != 0) {
            d4 = mapPadding.rightPadding;
        }
        return mapPadding.copy(d6, d7, d4, (i2 & 8) != 0 ? mapPadding.bottomPadding : d5);
    }

    @JvmStatic
    public static final MapPadding fromDoublePadding(List<Double> list) {
        return INSTANCE.fromDoublePadding(list);
    }

    @JvmStatic
    public static final MapPadding fromIntPadding(List<Integer> list) {
        return INSTANCE.fromIntPadding(list);
    }

    @JvmStatic
    public static final MapPadding fromSingleDouble(double d2) {
        return INSTANCE.fromSingleDouble(d2);
    }

    @JvmStatic
    public static final MapPadding fromSingleInt(int i2) {
        return INSTANCE.fromSingleInt(i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLeftPadding() {
        return this.leftPadding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getTopPadding() {
        return this.topPadding;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getRightPadding() {
        return this.rightPadding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getBottomPadding() {
        return this.bottomPadding;
    }

    public final MapPadding copy(double leftPadding, double topPadding, double rightPadding, double bottomPadding) {
        return new MapPadding(leftPadding, topPadding, rightPadding, bottomPadding);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapPadding)) {
            return false;
        }
        MapPadding mapPadding = (MapPadding) other;
        return Double.compare(this.leftPadding, mapPadding.leftPadding) == 0 && Double.compare(this.topPadding, mapPadding.topPadding) == 0 && Double.compare(this.rightPadding, mapPadding.rightPadding) == 0 && Double.compare(this.bottomPadding, mapPadding.bottomPadding) == 0;
    }

    public final double getBottomPadding() {
        return this.bottomPadding;
    }

    public final List<Integer> getIntPadding() {
        List<Double> padding = getPadding();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(padding, 10));
        Iterator<T> it = padding.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) ((Number) it.next()).doubleValue()));
        }
        return arrayList;
    }

    public final double getLeftPadding() {
        return this.leftPadding;
    }

    public final List<Double> getPadding() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.leftPadding), Double.valueOf(this.topPadding), Double.valueOf(this.rightPadding), Double.valueOf(this.bottomPadding)});
    }

    public final double getRightPadding() {
        return this.rightPadding;
    }

    public final double getTopPadding() {
        return this.topPadding;
    }

    public int hashCode() {
        return Double.hashCode(this.bottomPadding) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.rightPadding, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.topPadding, Double.hashCode(this.leftPadding) * 31, 31), 31);
    }

    public String toString() {
        double d2 = this.leftPadding;
        double d3 = this.topPadding;
        double d4 = this.rightPadding;
        double d5 = this.bottomPadding;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "MapPadding(leftPadding=", ", topPadding=");
        sbM.append(d3);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", rightPadding=", ", bottomPadding=", sbM);
        return zzbe$$ExternalSyntheticOutline0.m(sbM, d5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.leftPadding);
        dest.writeDouble(this.topPadding);
        dest.writeDouble(this.rightPadding);
        dest.writeDouble(this.bottomPadding);
    }
}
