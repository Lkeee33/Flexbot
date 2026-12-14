package com.amazon.rabbit.android.data.stops.model;

import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.deg.StopEnhancedVisibilityData;
import com.amazon.rabbit.android.data.deg.StopTimeWindowData;
import com.amazon.rabbit.android.data.model.ExpectedExecutor;
import com.amazon.rabbit.android.data.ptrs.model.trlocation.Geocode;
import com.amazon.rabbit.android.data.stops.ExecutionExceptionState;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import com.amazon.rabbit.itinerarycontract.DepartureSetDetails;
import com.amazon.rabbit.itinerarycontract.OwnerCustomerInformation;
import java.util.List;
import kotlin.Metadata;
import org.joda.time.Interval;

/* JADX INFO: compiled from: Stop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010^\u001a\u00020\u00002\u0006\u0010_\u001a\u00020\u001cH&J\u0010\u0010`\u001a\u00020\u00002\u0006\u0010a\u001a\u00020 H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001b\u001a\u00020\u001cX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0012\u0010\u001f\u001a\u00020 X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010#\u001a\u00020$X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0012\u0010'\u001a\u00020(X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0012\u0010+\u001a\u00020,X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0005R\u0014\u00101\u001a\u0004\u0018\u000102X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u0004\u0018\u000106X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u00109\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0005R\u0018\u0010;\u001a\u00020<X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010=\"\u0004\b>\u0010?R\u0012\u0010@\u001a\u00020<X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010=R\u0014\u0010A\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0005R\u0014\u0010C\u001a\u0004\u0018\u00010DX¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0012\u0010G\u001a\u00020<X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010=R\u0018\u0010I\u001a\u00020<X¦\u000e¢\u0006\f\u001a\u0004\bI\u0010=\"\u0004\bJ\u0010?R\u0012\u0010K\u001a\u00020<X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010=R\u0014\u0010L\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u0005R\u0012\u0010N\u001a\u00020<X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010=R\u0014\u0010O\u001a\u0004\u0018\u00010PX¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0016\u0010S\u001a\u0004\u0018\u00010T8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0016\u0010W\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010Z\u001a\u00020<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010=R\u001a\u0010[\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010\u000e¨\u0006bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/model/Stop;", "", "stopKey", "", "getStopKey", "()Ljava/lang/String;", "stopGeocode", "Lcom/amazon/rabbit/android/data/ptrs/model/trlocation/Geocode;", "getStopGeocode", "()Lcom/amazon/rabbit/android/data/ptrs/model/trlocation/Geocode;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/android/data/stops/model/Substop;", "getSubstops", "()Ljava/util/List;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/data/stops/model/Address;", "getAddress", "()Lcom/amazon/rabbit/android/data/stops/model/Address;", "stopWindow", "Lorg/joda/time/Interval;", "getStopWindow", "()Lorg/joda/time/Interval;", DeliveryActivity.STOP_TYPE, "Lcom/amazon/rabbit/android/data/stops/model/StopType;", "getStopType", "()Lcom/amazon/rabbit/android/data/stops/model/StopType;", "stopExecutionStatus", "Lcom/amazon/rabbit/android/data/stops/model/StopExecutionStatus;", "getStopExecutionStatus", "()Lcom/amazon/rabbit/android/data/stops/model/StopExecutionStatus;", "stopProgressStatus", "Lcom/amazon/rabbit/android/data/stops/model/StopProgressStatus;", "getStopProgressStatus", "()Lcom/amazon/rabbit/android/data/stops/model/StopProgressStatus;", "executionExceptionState", "Lcom/amazon/rabbit/android/data/stops/ExecutionExceptionState;", "getExecutionExceptionState", "()Lcom/amazon/rabbit/android/data/stops/ExecutionExceptionState;", "stopTrCount", "", "getStopTrCount", "()I", "stopCategory", "Lcom/amazon/rabbit/android/data/stops/model/StopCategory;", "getStopCategory", "()Lcom/amazon/rabbit/android/data/stops/model/StopCategory;", "displayLabel", "getDisplayLabel", "businessHours", "Lcom/amazon/rabbit/android/data/stops/model/BusinessHours;", "getBusinessHours", "()Lcom/amazon/rabbit/android/data/stops/model/BusinessHours;", "ownerCustomerInformation", "Lcom/amazon/rabbit/itinerarycontract/OwnerCustomerInformation;", "getOwnerCustomerInformation", "()Lcom/amazon/rabbit/itinerarycontract/OwnerCustomerInformation;", "beaconConfig", "getBeaconConfig", "isSkipped", "", "()Z", "setSkipped", "(Z)V", "isDivert", "routeId", "getRouteId", "departureSetDetails", "Lcom/amazon/rabbit/itinerarycontract/DepartureSetDetails;", "getDepartureSetDetails", "()Lcom/amazon/rabbit/itinerarycontract/DepartureSetDetails;", "allowAdditionalPackagePickup", "getAllowAdditionalPackagePickup", "isBlocked", "setBlocked", "isHighVolumeStop", "itineraryStopId", "getItineraryStopId", "isReattemptable", "stopTimeWindowData", "Lcom/amazon/rabbit/android/data/deg/StopTimeWindowData;", "getStopTimeWindowData", "()Lcom/amazon/rabbit/android/data/deg/StopTimeWindowData;", "enhancedVisibilityConfig", "Lcom/amazon/rabbit/android/data/deg/StopEnhancedVisibilityData;", "getEnhancedVisibilityConfig", "()Lcom/amazon/rabbit/android/data/deg/StopEnhancedVisibilityData;", "rushTargetPromiseDurationMinutes", "getRushTargetPromiseDurationMinutes", "()Ljava/lang/Integer;", "isInternalLegContract", EnrichmentsDaoConstants.EXPECTED_EXECUTORS_TABLE, "Lcom/amazon/rabbit/android/data/model/ExpectedExecutor;", "getExpectedExecutors", "withStopExecutionStatus", "newStopExecutionStatus", "withStopProgressStatus", "newStopProgressStatus", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Stop {

    /* JADX INFO: compiled from: Stop.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static StopEnhancedVisibilityData getEnhancedVisibilityConfig(Stop stop) {
            return Stop.super.getEnhancedVisibilityConfig();
        }

        @Deprecated
        public static Integer getRushTargetPromiseDurationMinutes(Stop stop) {
            return Stop.super.getRushTargetPromiseDurationMinutes();
        }

        @Deprecated
        public static boolean isInternalLegContract(Stop stop) {
            return Stop.super.isInternalLegContract();
        }
    }

    Address getAddress();

    boolean getAllowAdditionalPackagePickup();

    String getBeaconConfig();

    BusinessHours getBusinessHours();

    DepartureSetDetails getDepartureSetDetails();

    String getDisplayLabel();

    default StopEnhancedVisibilityData getEnhancedVisibilityConfig() {
        return null;
    }

    ExecutionExceptionState getExecutionExceptionState();

    List<ExpectedExecutor> getExpectedExecutors();

    String getItineraryStopId();

    OwnerCustomerInformation getOwnerCustomerInformation();

    String getRouteId();

    default Integer getRushTargetPromiseDurationMinutes() {
        return null;
    }

    StopCategory getStopCategory();

    StopExecutionStatus getStopExecutionStatus();

    Geocode getStopGeocode();

    String getStopKey();

    StopProgressStatus getStopProgressStatus();

    StopTimeWindowData getStopTimeWindowData();

    int getStopTrCount();

    StopType getStopType();

    Interval getStopWindow();

    List<Substop> getSubstops();

    boolean isBlocked();

    boolean isDivert();

    boolean isHighVolumeStop();

    default boolean isInternalLegContract() {
        return false;
    }

    boolean isReattemptable();

    boolean isSkipped();

    void setBlocked(boolean z2);

    void setSkipped(boolean z2);

    Stop withStopExecutionStatus(StopExecutionStatus newStopExecutionStatus);

    Stop withStopProgressStatus(StopProgressStatus newStopProgressStatus);
}
