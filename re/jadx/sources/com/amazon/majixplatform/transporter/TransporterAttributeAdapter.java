package com.amazon.majixplatform.transporter;

import com.amazon.rabbit.android.startup.UpdateConditionsTaskHandlerInteractor;
import kotlin.Metadata;

/* JADX INFO: compiled from: TransporterAttributeAdapter.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\nH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/transporter/TransporterAttributeAdapter;", "", "getTransporterId", "", "getTransporterRegion", "getTransporterCountry", "getServiceAreaId", "getVehicleServiceTier", "getTransporterSessionId", UpdateConditionsTaskHandlerInteractor.IS_CURRENT_DEVICE_ACTIVE, "", UpdateConditionsTaskHandlerInteractor.IS_TRANSPORTER_ON_DUTY, "isInstantOffersEnabled", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TransporterAttributeAdapter {

    /* JADX INFO: compiled from: TransporterAttributeAdapter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getServiceAreaId(TransporterAttributeAdapter transporterAttributeAdapter) {
            return TransporterAttributeAdapter.super.getServiceAreaId();
        }

        @Deprecated
        public static String getTransporterCountry(TransporterAttributeAdapter transporterAttributeAdapter) {
            return TransporterAttributeAdapter.super.getTransporterCountry();
        }

        @Deprecated
        public static String getTransporterSessionId(TransporterAttributeAdapter transporterAttributeAdapter) {
            return TransporterAttributeAdapter.super.getTransporterSessionId();
        }

        @Deprecated
        public static String getVehicleServiceTier(TransporterAttributeAdapter transporterAttributeAdapter) {
            return TransporterAttributeAdapter.super.getVehicleServiceTier();
        }
    }

    default String getServiceAreaId() {
        return null;
    }

    default String getTransporterCountry() {
        return "DUMMY";
    }

    String getTransporterId();

    String getTransporterRegion();

    default String getTransporterSessionId() {
        return null;
    }

    default String getVehicleServiceTier() {
        return null;
    }

    boolean isCurrentDeviceActive();

    boolean isInstantOffersEnabled();

    boolean isTransporterOnDuty();
}
