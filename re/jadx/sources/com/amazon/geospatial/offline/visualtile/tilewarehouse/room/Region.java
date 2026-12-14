package com.amazon.geospatial.offline.visualtile.tilewarehouse.room;

import a.c$$ExternalSyntheticOutline0;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Region.kt */
/* JADX INFO: loaded from: classes24.dex */
@Entity(tableName = "regions")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/tilewarehouse/room/Region;", "", "id", "", "definition", "", MetricsConstants.DESCRIPTION, "", "<init>", "(JLjava/lang/String;[B)V", "getId", "()J", "getDefinition", "()Ljava/lang/String;", "getDescription", "()[B", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Region {
    private final String definition;

    @ColumnInfo(typeAffinity = 5)
    private final byte[] description;

    @PrimaryKey(autoGenerate = true)
    private final long id;

    public Region(long j2, String definition, byte[] bArr) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        this.id = j2;
        this.definition = definition;
        this.description = bArr;
    }

    public static /* synthetic */ Region copy$default(Region region, long j2, String str, byte[] bArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = region.id;
        }
        if ((i2 & 2) != 0) {
            str = region.definition;
        }
        if ((i2 & 4) != 0) {
            bArr = region.description;
        }
        return region.copy(j2, str, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefinition() {
        return this.definition;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getDescription() {
        return this.description;
    }

    public final Region copy(long id, String definition, byte[] description) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        return new Region(id, definition, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Region)) {
            return false;
        }
        Region region = (Region) other;
        return this.id == region.id && Intrinsics.areEqual(this.definition, region.definition) && Intrinsics.areEqual(this.description, region.description);
    }

    public final String getDefinition() {
        return this.definition;
    }

    public final byte[] getDescription() {
        return this.description;
    }

    public final long getId() {
        return this.id;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(Long.hashCode(this.id) * 31, 31, this.definition);
        byte[] bArr = this.description;
        return iM + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public String toString() {
        long j2 = this.id;
        String str = this.definition;
        return MetricSchema$$ExternalSyntheticOutline1.m(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "Region(id=", ", definition=", str), ", description=", Arrays.toString(this.description), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
