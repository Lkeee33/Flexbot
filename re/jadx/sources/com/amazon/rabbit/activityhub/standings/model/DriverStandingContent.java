package com.amazon.rabbit.activityhub.standings.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standingsV3.model.StandingsV3;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lapin.utils.DateUtils;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverStandingContent.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÂ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003J`\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010'J\u0014\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0004\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;", "", "countryCode", "", "isNewDriver", "", "joinDate", "banner", "Lcom/amazon/rabbit/activityhub/standings/model/Banner;", "lastUpdatedTimestamp", "overallProviderStanding", "Lcom/amazon/rabbit/activityhub/standings/model/OverallProviderStanding;", "standingsV3Content", "Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingsV3;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standings/model/Banner;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standings/model/OverallProviderStanding;Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingsV3;)V", "getCountryCode", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJoinDate", "getBanner", "()Lcom/amazon/rabbit/activityhub/standings/model/Banner;", "getOverallProviderStanding", "()Lcom/amazon/rabbit/activityhub/standings/model/OverallProviderStanding;", "getStandingsV3Content", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingsV3;", "lastUpdatedDateTime", "Ljava/time/ZonedDateTime;", "getLastUpdatedDateTime", "()Ljava/time/ZonedDateTime;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standings/model/Banner;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standings/model/OverallProviderStanding;Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingsV3;)Lcom/amazon/rabbit/activityhub/standings/model/DriverStandingContent;", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverStandingContent {
    public static final int $stable = 8;
    private final Banner banner;
    private final String countryCode;
    private final Boolean isNewDriver;
    private final String joinDate;
    private final String lastUpdatedTimestamp;
    private final OverallProviderStanding overallProviderStanding;
    private final StandingsV3 standingsV3Content;

    public DriverStandingContent(String str, Boolean bool, String str2, Banner banner, String lastUpdatedTimestamp, OverallProviderStanding overallProviderStanding, StandingsV3 standingsV3) {
        Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
        this.countryCode = str;
        this.isNewDriver = bool;
        this.joinDate = str2;
        this.banner = banner;
        this.lastUpdatedTimestamp = lastUpdatedTimestamp;
        this.overallProviderStanding = overallProviderStanding;
        this.standingsV3Content = standingsV3;
    }

    public /* synthetic */ DriverStandingContent(String str, Boolean bool, String str2, Banner banner, String str3, OverallProviderStanding overallProviderStanding, StandingsV3 standingsV3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bool, str2, (i2 & 8) != 0 ? null : banner, str3, overallProviderStanding, standingsV3);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public static /* synthetic */ DriverStandingContent copy$default(DriverStandingContent driverStandingContent, String str, Boolean bool, String str2, Banner banner, String str3, OverallProviderStanding overallProviderStanding, StandingsV3 standingsV3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = driverStandingContent.countryCode;
        }
        if ((i2 & 2) != 0) {
            bool = driverStandingContent.isNewDriver;
        }
        if ((i2 & 4) != 0) {
            str2 = driverStandingContent.joinDate;
        }
        if ((i2 & 8) != 0) {
            banner = driverStandingContent.banner;
        }
        if ((i2 & 16) != 0) {
            str3 = driverStandingContent.lastUpdatedTimestamp;
        }
        if ((i2 & 32) != 0) {
            overallProviderStanding = driverStandingContent.overallProviderStanding;
        }
        if ((i2 & 64) != 0) {
            standingsV3 = driverStandingContent.standingsV3Content;
        }
        OverallProviderStanding overallProviderStanding2 = overallProviderStanding;
        StandingsV3 standingsV4 = standingsV3;
        String str4 = str3;
        String str5 = str2;
        return driverStandingContent.copy(str, bool, str5, banner, str4, overallProviderStanding2, standingsV4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsNewDriver() {
        return this.isNewDriver;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJoinDate() {
        return this.joinDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OverallProviderStanding getOverallProviderStanding() {
        return this.overallProviderStanding;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StandingsV3 getStandingsV3Content() {
        return this.standingsV3Content;
    }

    public final DriverStandingContent copy(String countryCode, Boolean isNewDriver, String joinDate, Banner banner, String lastUpdatedTimestamp, OverallProviderStanding overallProviderStanding, StandingsV3 standingsV3Content) {
        Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
        return new DriverStandingContent(countryCode, isNewDriver, joinDate, banner, lastUpdatedTimestamp, overallProviderStanding, standingsV3Content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverStandingContent)) {
            return false;
        }
        DriverStandingContent driverStandingContent = (DriverStandingContent) other;
        return Intrinsics.areEqual(this.countryCode, driverStandingContent.countryCode) && Intrinsics.areEqual(this.isNewDriver, driverStandingContent.isNewDriver) && Intrinsics.areEqual(this.joinDate, driverStandingContent.joinDate) && Intrinsics.areEqual(this.banner, driverStandingContent.banner) && Intrinsics.areEqual(this.lastUpdatedTimestamp, driverStandingContent.lastUpdatedTimestamp) && Intrinsics.areEqual(this.overallProviderStanding, driverStandingContent.overallProviderStanding) && Intrinsics.areEqual(this.standingsV3Content, driverStandingContent.standingsV3Content);
    }

    public final Banner getBanner() {
        return this.banner;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getJoinDate() {
        return this.joinDate;
    }

    public final ZonedDateTime getLastUpdatedDateTime() {
        ZonedDateTime lastUpdatedDateTime;
        StandingsV3 standingsV3 = this.standingsV3Content;
        return (standingsV3 == null || (lastUpdatedDateTime = standingsV3.getLastUpdatedDateTime()) == null) ? DateUtils.INSTANCE.parseDate(this.lastUpdatedTimestamp) : lastUpdatedDateTime;
    }

    public final OverallProviderStanding getOverallProviderStanding() {
        return this.overallProviderStanding;
    }

    public final StandingsV3 getStandingsV3Content() {
        return this.standingsV3Content;
    }

    public int hashCode() {
        String str = this.countryCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isNewDriver;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.joinDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Banner banner = this.banner;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode3 + (banner == null ? 0 : banner.hashCode())) * 31, 31, this.lastUpdatedTimestamp);
        OverallProviderStanding overallProviderStanding = this.overallProviderStanding;
        int iHashCode4 = (iM + (overallProviderStanding == null ? 0 : overallProviderStanding.hashCode())) * 31;
        StandingsV3 standingsV3 = this.standingsV3Content;
        return iHashCode4 + (standingsV3 != null ? standingsV3.hashCode() : 0);
    }

    public final Boolean isNewDriver() {
        return this.isNewDriver;
    }

    public String toString() {
        return "DriverStandingContent(countryCode=" + this.countryCode + ", isNewDriver=" + this.isNewDriver + ", joinDate=" + this.joinDate + ", banner=" + this.banner + ", lastUpdatedTimestamp=" + this.lastUpdatedTimestamp + ", overallProviderStanding=" + this.overallProviderStanding + ", standingsV3Content=" + this.standingsV3Content + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
