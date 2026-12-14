package com.amazon.rabbit.android.data.d2v;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemporaryDriverToVehicleLinkStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R$\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/data/d2v/TemporaryDriverToVehicleLinkStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mSharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getMSharedPreferences$RabbitAndroidFramework_release$annotations", "()V", "getMSharedPreferences$RabbitAndroidFramework_release", "()Landroid/content/SharedPreferences;", "getVehicleData", "Lcom/amazon/rabbit/android/data/d2v/TemporaryVehicleData;", "getVehicleKey", "Lcom/amazon/rabbit/android/data/d2v/VehicleKey;", "getDittoMetadata", "", "getVin", "getSmileLightData", "Lcom/amazon/rabbit/android/data/d2v/SmileLightInfo;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TemporaryDriverToVehicleLinkStore implements RabbitPreferences {
    public static final String LINKED_VEHICLE_DITTO_METADATA_SHARED_PREF_TAG = "LinkedVehicleDittoMetadata";
    public static final String LINKED_VEHICLE_KEY_SHARED_PREF_TAG = "LinkedVehicleKey";
    public static final String LINKED_VEHICLE_VIN_SHARED_PREF_TAG = "LinkedVehicleVin";
    public static final String RAW_INPUT_VIN_SHARED_PREF_TAG = "RawInputVin";
    public static final String SMILE_LIGHT_COLOR_PREF_TAG = "SmileLightColor";
    private static final String TAG = "DriverToVehicleLinkStore";
    public static final String VEHICLE_OPERATIONAL_STATUS_PREF_TAG = "VehicleOperationalStatus";
    public static final String VEHICLE_SERVICE_TIER_PREF_TAG = "VehicleServiceTier";
    private final SharedPreferences mSharedPreferences;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TemporaryDriverToVehicleLinkStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003R\u0016\u0010\b\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003R\u0016\u0010\n\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003R\u0016\u0010\f\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0003¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/d2v/TemporaryDriverToVehicleLinkStore$Companion;", "", "<init>", "()V", "TAG", "", "LINKED_VEHICLE_VIN_SHARED_PREF_TAG", "getLINKED_VEHICLE_VIN_SHARED_PREF_TAG$RabbitAndroidFramework_release$annotations", "LINKED_VEHICLE_KEY_SHARED_PREF_TAG", "getLINKED_VEHICLE_KEY_SHARED_PREF_TAG$RabbitAndroidFramework_release$annotations", "LINKED_VEHICLE_DITTO_METADATA_SHARED_PREF_TAG", "getLINKED_VEHICLE_DITTO_METADATA_SHARED_PREF_TAG$RabbitAndroidFramework_release$annotations", "VEHICLE_OPERATIONAL_STATUS_PREF_TAG", "getVEHICLE_OPERATIONAL_STATUS_PREF_TAG$RabbitAndroidFramework_release$annotations", "VEHICLE_SERVICE_TIER_PREF_TAG", "getVEHICLE_SERVICE_TIER_PREF_TAG$RabbitAndroidFramework_release$annotations", "SMILE_LIGHT_COLOR_PREF_TAG", "getSMILE_LIGHT_COLOR_PREF_TAG$RabbitAndroidFramework_release$annotations", "RAW_INPUT_VIN_SHARED_PREF_TAG", "getRAW_INPUT_VIN_SHARED_PREF_TAG$RabbitAndroidFramework_release$annotations", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getLINKED_VEHICLE_DITTO_METADATA_SHARED_PREF_TAG$RabbitAndroidFramework_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getLINKED_VEHICLE_KEY_SHARED_PREF_TAG$RabbitAndroidFramework_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getLINKED_VEHICLE_VIN_SHARED_PREF_TAG$RabbitAndroidFramework_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getRAW_INPUT_VIN_SHARED_PREF_TAG$RabbitAndroidFramework_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getSMILE_LIGHT_COLOR_PREF_TAG$RabbitAndroidFramework_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getVEHICLE_OPERATIONAL_STATUS_PREF_TAG$RabbitAndroidFramework_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getVEHICLE_SERVICE_TIER_PREF_TAG$RabbitAndroidFramework_release$annotations() {
        }
    }

    @Inject
    public TemporaryDriverToVehicleLinkStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSharedPreferences = context.getSharedPreferences(TAG, 0);
    }

    @VisibleForTesting
    public static /* synthetic */ void getMSharedPreferences$RabbitAndroidFramework_release$annotations() {
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorClear = editorEdit.clear()) == null) {
            return;
        }
        editorClear.apply();
    }

    public String getDittoMetadata() {
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(LINKED_VEHICLE_DITTO_METADATA_SHARED_PREF_TAG, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: getMSharedPreferences$RabbitAndroidFramework_release, reason: from getter */
    public final SharedPreferences getMSharedPreferences() {
        return this.mSharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public SmileLightInfo getSmileLightData() {
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        return new SmileLightInfo(sharedPreferences != null ? sharedPreferences.getString(SMILE_LIGHT_COLOR_PREF_TAG, "") : null);
    }

    public TemporaryVehicleData getVehicleData() {
        String vin = getVin();
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        String string = sharedPreferences != null ? sharedPreferences.getString(VEHICLE_OPERATIONAL_STATUS_PREF_TAG, "") : null;
        SharedPreferences sharedPreferences2 = this.mSharedPreferences;
        return new TemporaryVehicleData(vin, string, sharedPreferences2 != null ? sharedPreferences2.getString(VEHICLE_SERVICE_TIER_PREF_TAG, "") : null);
    }

    public VehicleKey getVehicleKey() {
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        return new VehicleKey(sharedPreferences != null ? sharedPreferences.getString(LINKED_VEHICLE_KEY_SHARED_PREF_TAG, null) : null);
    }

    public String getVin() {
        String string;
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null || (string = sharedPreferences.getString(LINKED_VEHICLE_VIN_SHARED_PREF_TAG, "")) == null) {
            return null;
        }
        if (string.length() != 0) {
            return string;
        }
        SharedPreferences sharedPreferences2 = this.mSharedPreferences;
        if (sharedPreferences2 != null) {
            return sharedPreferences2.getString(RAW_INPUT_VIN_SHARED_PREF_TAG, "");
        }
        return null;
    }
}
