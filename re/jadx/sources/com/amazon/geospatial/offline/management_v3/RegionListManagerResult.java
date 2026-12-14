package com.amazon.geospatial.offline.management_v3;

import com.amazon.geospatial.offline.OfflineRegion;
import com.amazon.geospatial.offline.shared.RegionListType;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RegionListManagerResult.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/RegionListManagerResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerResult$Error;", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerResult$Success;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RegionListManagerResult {

    /* JADX INFO: compiled from: RegionListManagerResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/RegionListManagerResult$Error;", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerResult;", "error", "", "<init>", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends RegionListManagerResult {
        private final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = error.error;
            }
            return error.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Error copy(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public final String getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Error(error=", this.error, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RegionListManagerResult.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/geospatial/offline/management_v3/RegionListManagerResult$Success;", "Lcom/amazon/geospatial/offline/management_v3/RegionListManagerResult;", "regionList", "", "Lcom/amazon/geospatial/offline/OfflineRegion;", "listRegionListType", "Lcom/amazon/geospatial/offline/shared/RegionListType;", "<init>", "(Ljava/util/List;Lcom/amazon/geospatial/offline/shared/RegionListType;)V", "getRegionList", "()Ljava/util/List;", "getListRegionListType", "()Lcom/amazon/geospatial/offline/shared/RegionListType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends RegionListManagerResult {
        private final RegionListType listRegionListType;
        private final List<OfflineRegion> regionList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<OfflineRegion> regionList, RegionListType listRegionListType) {
            super(null);
            Intrinsics.checkNotNullParameter(regionList, "regionList");
            Intrinsics.checkNotNullParameter(listRegionListType, "listRegionListType");
            this.regionList = regionList;
            this.listRegionListType = listRegionListType;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, RegionListType regionListType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = success.regionList;
            }
            if ((i2 & 2) != 0) {
                regionListType = success.listRegionListType;
            }
            return success.copy(list, regionListType);
        }

        public final List<OfflineRegion> component1() {
            return this.regionList;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RegionListType getListRegionListType() {
            return this.listRegionListType;
        }

        public final Success copy(List<OfflineRegion> regionList, RegionListType listRegionListType) {
            Intrinsics.checkNotNullParameter(regionList, "regionList");
            Intrinsics.checkNotNullParameter(listRegionListType, "listRegionListType");
            return new Success(regionList, listRegionListType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.regionList, success.regionList) && this.listRegionListType == success.listRegionListType;
        }

        public final RegionListType getListRegionListType() {
            return this.listRegionListType;
        }

        public final List<OfflineRegion> getRegionList() {
            return this.regionList;
        }

        public int hashCode() {
            return this.listRegionListType.hashCode() + (this.regionList.hashCode() * 31);
        }

        public String toString() {
            return "Success(regionList=" + this.regionList + ", listRegionListType=" + this.listRegionListType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private RegionListManagerResult() {
    }

    public /* synthetic */ RegionListManagerResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
