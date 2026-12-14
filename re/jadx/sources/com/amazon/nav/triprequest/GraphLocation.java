package com.amazon.nav.triprequest;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: GraphLocation.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013J:\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/amazon/nav/triprequest/GraphLocation;", "Landroid/os/Parcelable;", EnrichmentsDaoConstants.COL_ARC_ID, "", EnrichmentsDaoConstants.COL_ARC_OFFSET, "", EnrichmentsDaoConstants.COL_SIDE_OF_STREET, "", EnrichmentsDaoConstants.COL_UTURN_ALONG_ARC_RESTRICTED, "", "<init>", "(JDLjava/lang/String;Ljava/lang/Boolean;)V", "getArcId", "()J", "getArcOffset", "()D", "getSideOfStreet", "()Ljava/lang/String;", "getUTurnAlongArcRestricted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(JDLjava/lang/String;Ljava/lang/Boolean;)Lcom/amazon/nav/triprequest/GraphLocation;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GraphLocation implements Parcelable {
    public static final Parcelable.Creator<GraphLocation> CREATOR = new Creator();
    private final long arcId;
    private final double arcOffset;
    private final String sideOfStreet;
    private final Boolean uTurnAlongArcRestricted;

    /* JADX INFO: compiled from: GraphLocation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GraphLocation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GraphLocation createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j2 = parcel.readLong();
            double d2 = parcel.readDouble();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new GraphLocation(j2, d2, string, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GraphLocation[] newArray(int i2) {
            return new GraphLocation[i2];
        }
    }

    public GraphLocation(long j2, double d2, String str, Boolean bool) {
        this.arcId = j2;
        this.arcOffset = d2;
        this.sideOfStreet = str;
        this.uTurnAlongArcRestricted = bool;
    }

    public static /* synthetic */ GraphLocation copy$default(GraphLocation graphLocation, long j2, double d2, String str, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = graphLocation.arcId;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            d2 = graphLocation.arcOffset;
        }
        double d3 = d2;
        if ((i2 & 4) != 0) {
            str = graphLocation.sideOfStreet;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            bool = graphLocation.uTurnAlongArcRestricted;
        }
        return graphLocation.copy(j3, d3, str2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getArcId() {
        return this.arcId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getArcOffset() {
        return this.arcOffset;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSideOfStreet() {
        return this.sideOfStreet;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getUTurnAlongArcRestricted() {
        return this.uTurnAlongArcRestricted;
    }

    public final GraphLocation copy(long arcId, double arcOffset, String sideOfStreet, Boolean uTurnAlongArcRestricted) {
        return new GraphLocation(arcId, arcOffset, sideOfStreet, uTurnAlongArcRestricted);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphLocation)) {
            return false;
        }
        GraphLocation graphLocation = (GraphLocation) other;
        return this.arcId == graphLocation.arcId && Double.compare(this.arcOffset, graphLocation.arcOffset) == 0 && Intrinsics.areEqual(this.sideOfStreet, graphLocation.sideOfStreet) && Intrinsics.areEqual(this.uTurnAlongArcRestricted, graphLocation.uTurnAlongArcRestricted);
    }

    public final long getArcId() {
        return this.arcId;
    }

    public final double getArcOffset() {
        return this.arcOffset;
    }

    public final String getSideOfStreet() {
        return this.sideOfStreet;
    }

    public final Boolean getUTurnAlongArcRestricted() {
        return this.uTurnAlongArcRestricted;
    }

    public int hashCode() {
        int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.arcOffset, Long.hashCode(this.arcId) * 31, 31);
        String str = this.sideOfStreet;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.uTurnAlongArcRestricted;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        long j2 = this.arcId;
        double d2 = this.arcOffset;
        String str = this.sideOfStreet;
        Boolean bool = this.uTurnAlongArcRestricted;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "GraphLocation(arcId=", ", arcOffset=");
        ExitToAppKt$$ExternalSyntheticOutline0.m(d2, ", sideOfStreet=", str, sbM);
        sbM.append(", uTurnAlongArcRestricted=");
        sbM.append(bool);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.arcId);
        dest.writeDouble(this.arcOffset);
        dest.writeString(this.sideOfStreet);
        Boolean bool = this.uTurnAlongArcRestricted;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            GraphLocation$$ExternalSyntheticOutline0.m(dest, 1, bool);
        }
    }
}
