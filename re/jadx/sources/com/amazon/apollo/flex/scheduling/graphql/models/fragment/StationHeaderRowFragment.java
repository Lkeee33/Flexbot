package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.Z$$ExternalSyntheticOutline0;
import com.amazon.apollo.flex.scheduling.graphql.models.type.TypographyPresentation;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StationHeaderRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\\\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/StationHeaderRowFragment;", "", "", "stationName", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "addressDescription", "badgeText", "iconName", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/TypographyPresentation;", "presentations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/StationHeaderRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStationName", "getAddress", "getAddressDescription", "getBadgeText", "getIconName", "Ljava/util/List;", "getPresentations", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StationHeaderRowFragment {
    private final String address;
    private final String addressDescription;
    private final String badgeText;
    private final String iconName;
    private final List<TypographyPresentation> presentations;
    private final String stationName;

    /* JADX WARN: Multi-variable type inference failed */
    public StationHeaderRowFragment(String stationName, String str, String str2, String str3, String str4, List<? extends TypographyPresentation> list) {
        Intrinsics.checkNotNullParameter(stationName, "stationName");
        this.stationName = stationName;
        this.address = str;
        this.addressDescription = str2;
        this.badgeText = str3;
        this.iconName = str4;
        this.presentations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StationHeaderRowFragment copy$default(StationHeaderRowFragment stationHeaderRowFragment, String str, String str2, String str3, String str4, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stationHeaderRowFragment.stationName;
        }
        if ((i2 & 2) != 0) {
            str2 = stationHeaderRowFragment.address;
        }
        if ((i2 & 4) != 0) {
            str3 = stationHeaderRowFragment.addressDescription;
        }
        if ((i2 & 8) != 0) {
            str4 = stationHeaderRowFragment.badgeText;
        }
        if ((i2 & 16) != 0) {
            str5 = stationHeaderRowFragment.iconName;
        }
        if ((i2 & 32) != 0) {
            list = stationHeaderRowFragment.presentations;
        }
        String str6 = str5;
        List list2 = list;
        return stationHeaderRowFragment.copy(str, str2, str3, str4, str6, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStationName() {
        return this.stationName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressDescription() {
        return this.addressDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBadgeText() {
        return this.badgeText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconName() {
        return this.iconName;
    }

    public final List<TypographyPresentation> component6() {
        return this.presentations;
    }

    public final StationHeaderRowFragment copy(String stationName, String address, String addressDescription, String badgeText, String iconName, List<? extends TypographyPresentation> presentations) {
        Intrinsics.checkNotNullParameter(stationName, "stationName");
        return new StationHeaderRowFragment(stationName, address, addressDescription, badgeText, iconName, presentations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StationHeaderRowFragment)) {
            return false;
        }
        StationHeaderRowFragment stationHeaderRowFragment = (StationHeaderRowFragment) other;
        return Intrinsics.areEqual(this.stationName, stationHeaderRowFragment.stationName) && Intrinsics.areEqual(this.address, stationHeaderRowFragment.address) && Intrinsics.areEqual(this.addressDescription, stationHeaderRowFragment.addressDescription) && Intrinsics.areEqual(this.badgeText, stationHeaderRowFragment.badgeText) && Intrinsics.areEqual(this.iconName, stationHeaderRowFragment.iconName) && Intrinsics.areEqual(this.presentations, stationHeaderRowFragment.presentations);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAddressDescription() {
        return this.addressDescription;
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final List<TypographyPresentation> getPresentations() {
        return this.presentations;
    }

    public final String getStationName() {
        return this.stationName;
    }

    public int hashCode() {
        int iHashCode = this.stationName.hashCode() * 31;
        String str = this.address;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.addressDescription;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.badgeText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<TypographyPresentation> list = this.presentations;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.stationName;
        String str2 = this.address;
        String str3 = this.addressDescription;
        String str4 = this.badgeText;
        String str5 = this.iconName;
        List<TypographyPresentation> list = this.presentations;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StationHeaderRowFragment(stationName=", str, ", address=", str2, ", addressDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", badgeText=", str4, ", iconName=");
        return Z$$ExternalSyntheticOutline0.m(str5, ", presentations=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, list);
    }
}
