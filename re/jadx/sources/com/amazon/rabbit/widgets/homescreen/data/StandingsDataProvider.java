package com.amazon.rabbit.widgets.homescreen.data;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: StandingsDataProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\nJ\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/data/StandingsDataProvider;", "", "standingsData", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/widgets/homescreen/data/StandingsDataProvider$StandingsData;", "getStandingsData", "()Lkotlinx/coroutines/flow/StateFlow;", "resetStandingsData", "", "requestStandingsData", "StandingsData", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StandingsDataProvider {

    /* JADX INFO: compiled from: StandingsDataProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void resetStandingsData(StandingsDataProvider standingsDataProvider) {
            StandingsDataProvider.super.resetStandingsData();
        }
    }

    /* JADX INFO: compiled from: StandingsDataProvider.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/data/StandingsDataProvider$StandingsData;", "", "lastUpdatedTimestamp", "", "title", "subTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLastUpdatedTimestamp", "()Ljava/lang/String;", "getTitle", "getSubTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StandingsData {
        public static final int $stable = 0;
        private final String lastUpdatedTimestamp;
        private final String subTitle;
        private final String title;

        public StandingsData() {
            this(null, null, null, 7, null);
        }

        public StandingsData(String str, String str2, String str3) {
            this.lastUpdatedTimestamp = str;
            this.title = str2;
            this.subTitle = str3;
        }

        public /* synthetic */ StandingsData(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
        }

        public static /* synthetic */ StandingsData copy$default(StandingsData standingsData, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = standingsData.lastUpdatedTimestamp;
            }
            if ((i2 & 2) != 0) {
                str2 = standingsData.title;
            }
            if ((i2 & 4) != 0) {
                str3 = standingsData.subTitle;
            }
            return standingsData.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLastUpdatedTimestamp() {
            return this.lastUpdatedTimestamp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        public final StandingsData copy(String lastUpdatedTimestamp, String title, String subTitle) {
            return new StandingsData(lastUpdatedTimestamp, title, subTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandingsData)) {
                return false;
            }
            StandingsData standingsData = (StandingsData) other;
            return Intrinsics.areEqual(this.lastUpdatedTimestamp, standingsData.lastUpdatedTimestamp) && Intrinsics.areEqual(this.title, standingsData.title) && Intrinsics.areEqual(this.subTitle, standingsData.subTitle);
        }

        public final String getLastUpdatedTimestamp() {
            return this.lastUpdatedTimestamp;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.lastUpdatedTimestamp;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subTitle;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            String str = this.lastUpdatedTimestamp;
            String str2 = this.title;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("StandingsData(lastUpdatedTimestamp=", str, ", title=", str2, ", subTitle="), this.subTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    StateFlow<StandingsData> getStandingsData();

    void requestStandingsData();

    default void resetStandingsData() {
    }
}
