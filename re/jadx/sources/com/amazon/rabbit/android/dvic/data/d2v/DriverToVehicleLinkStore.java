package com.amazon.rabbit.android.dvic.data.d2v;

import a.Z$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.datastore.DataStoreDelegateKt$$ExternalSyntheticOutline0;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.d2v.SmileLightInfo;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.data.sync.broadcast.BroadcastIntentDefinitions;
import com.amazon.rabbit.android.dvic.models.DriverToVehicleLink;
import com.amazon.rabbit.android.dvic.models.VehicleData;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.joda.time.DateTime;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
public class DriverToVehicleLinkStore implements RabbitPreferences {
    private static final String EXTRA_ENCODED_KEY = "EncodedKey";
    private static final String LAST_VEHICLE_STATUS_UPDATED_TIME = "LastVehicleStatusUpdatedTime";
    private static final String LINKED_ID_PREF_TAG = "LinkedId";
    private static final String LINKED_VEHICLE_KEY_SHARED_PREF_TAG = "LinkedVehicleKey";
    private static final String LINKED_VEHICLE_VIN_SHARED_PREF_TAG = "LinkedVehicleVin";
    private static final String LINK_START_TIMESTAMP_PREF_TAG = "LinkStartTimeStemp";
    private static final String POST_TRIP_DVIC_COMPLETED_PREF_TAG = "PostTripDVICCompletedFlag";
    private static final String PRE_TRIP_DVIC_COMPLETED_PREF_TAG = "PreTripDVICCompletedFlag";
    private static final String PRE_TRIP_DVIC_ENDED_PREF_TAG = "PreTripDVICEndedFlag";
    private static final String RAW_INPUT_VIN_SHARED_PREF_TAG = "RawInputVin";
    private static final String SCAN_TIMESTAMP_PREF_TAG = "ScanTimestamp";
    private static final String SESSION_ID_PREF_TAG = "D2VSessionID";
    private static final String SMILE_LIGHT_COLOR_PREF_TAG = "SmileLightColor";
    private static final String SWITCH_VEHICLE_REQUIRED_FLAG_TAG = "SwitchVehicleRequired";
    private static final String TAG = "DriverToVehicleLinkStore";
    private static final String VEHICLE_OPERATIONAL_STATUS_PREF_TAG = "VehicleOperationalStatus";
    private static final String VEHICLE_SERVICE_TIER_PREF_TAG = "VehicleServiceTier";
    private final LocalBroadcastManager mLocalBroadcastManager;
    private final SharedPreferences mSharedPreferences;

    @Inject
    public DriverToVehicleLinkStore(Context context) {
        this.mSharedPreferences = context.getSharedPreferences(TAG, 0);
        this.mLocalBroadcastManager = LocalBroadcastManager.getInstance(context);
    }

    private void sendBroadCastForVINUpdate() {
        String encodedKey = getEncodedKey();
        Intent intent = new Intent(BroadcastIntentDefinitions.INTENT_ACTION_D2V_CHANGED);
        if (!encodedKey.isEmpty()) {
            intent.putExtra(EXTRA_ENCODED_KEY, encodedKey);
        }
        this.mLocalBroadcastManager.sendBroadcast(intent);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.mSharedPreferences.edit().clear().commit();
    }

    public void clearDriverToVehicleLink() {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString("LinkedVehicleVin", "");
        editorEdit.putString("RawInputVin", "");
        editorEdit.putString(LINKED_ID_PREF_TAG, "");
        editorEdit.putString(LINK_START_TIMESTAMP_PREF_TAG, "");
        editorEdit.putString("LinkedVehicleKey", "");
        clearLinkedVehicleData();
        clearSmileLightData();
        editorEdit.commit();
        RLog.i(TAG, "D2V link cleaned from SharedPreference");
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(BroadcastIntentDefinitions.INTENT_ACTION_D2V_CHANGED, this.mLocalBroadcastManager);
    }

    public void clearLinkedVehicleData() {
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString("VehicleOperationalStatus", "OPERATIONAL");
        editorEdit.putString("VehicleServiceTier", "STANDARD_CARGO_VAN");
        editorEdit.putLong(LAST_VEHICLE_STATUS_UPDATED_TIME, DateTime.now().getMillis());
        editorEdit.commit();
        RLog.i(TAG, "Vehicle data cleaned from SharedPreference");
    }

    public void clearSmileLightData() {
        Z$$ExternalSyntheticOutline0.m(this.mSharedPreferences, "SmileLightColor", "");
    }

    public DriverToVehicleLink getDriverToVehicleLink() {
        DriverToVehicleLink driverToVehicleLink = new DriverToVehicleLink(this.mSharedPreferences.getString(LINKED_ID_PREF_TAG, ""), this.mSharedPreferences.getString(LINK_START_TIMESTAMP_PREF_TAG, ""), getLinkedVehicleData(), this.mSharedPreferences.getString("LinkedVehicleVin", ""), getSmileLightData());
        RLog.i(TAG, "current D2V link: " + driverToVehicleLink);
        return driverToVehicleLink;
    }

    public String getEncodedKey() {
        String string = this.mSharedPreferences.getString("LinkedVehicleKey", "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("linked vehicle vin: ", string, TAG);
        return string;
    }

    public DateTime getLastVehicleStatusUpdateTime() {
        return new DateTime(this.mSharedPreferences.getLong(LAST_VEHICLE_STATUS_UPDATED_TIME, 0L));
    }

    public VehicleData getLinkedVehicleData() {
        VehicleData vehicleData = new VehicleData("", this.mSharedPreferences.getString("VehicleServiceTier", "STANDARD_CARGO_VAN"), this.mSharedPreferences.getString("VehicleOperationalStatus", "OPERATIONAL"));
        RLog.i(TAG, "current vehicle data: " + vehicleData);
        return vehicleData;
    }

    public String getLinkedVehicleVin() {
        String string = this.mSharedPreferences.getString("LinkedVehicleVin", "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("linked vehicle vin: ", string, TAG);
        return string;
    }

    public Boolean getPostTripDVICCompletedFlag() {
        Boolean boolValueOf = Boolean.valueOf(this.mSharedPreferences.getBoolean(POST_TRIP_DVIC_COMPLETED_PREF_TAG, false));
        RLog.i(TAG, "current post-trip DVIC completed flag : " + boolValueOf);
        return boolValueOf;
    }

    public Boolean getPreTripDVICCompletedFlag() {
        Boolean boolValueOf = Boolean.valueOf(this.mSharedPreferences.getBoolean(PRE_TRIP_DVIC_COMPLETED_PREF_TAG, false));
        RLog.i(TAG, "current pre-trip DVIC completed flag : " + boolValueOf);
        return boolValueOf;
    }

    public Boolean getPreTripDVICEndedFlag() {
        Boolean boolValueOf = Boolean.valueOf(this.mSharedPreferences.getBoolean(PRE_TRIP_DVIC_ENDED_PREF_TAG, false));
        RLog.i(TAG, "current pre-trip DVIC activity ended flag: " + boolValueOf);
        return boolValueOf;
    }

    public String getRawInputVin() {
        String string = this.mSharedPreferences.getString("RawInputVin", "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("vehicle vin input by user: ", string, TAG);
        return string;
    }

    public String getScanTimestamp() {
        String string = this.mSharedPreferences.getString(SCAN_TIMESTAMP_PREF_TAG, "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("latest vin scan timestamp: ", string, TAG);
        return string;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public SmileLightInfo getSmileLightData() {
        return new SmileLightInfo(this.mSharedPreferences.getString("SmileLightColor", ""));
    }

    public String getStoredSessionId() {
        String string = this.mSharedPreferences.getString(SESSION_ID_PREF_TAG, "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("stored session ID: ", string, TAG);
        return string;
    }

    public Boolean getSwitchVehicleRequiredFlag() {
        Boolean boolValueOf = Boolean.valueOf(this.mSharedPreferences.getBoolean(SWITCH_VEHICLE_REQUIRED_FLAG_TAG, false));
        RLog.i(TAG, "current switch vehicle required flag : " + boolValueOf);
        return boolValueOf;
    }

    public String getVIN() {
        String string = this.mSharedPreferences.getString("LinkedVehicleVin", "");
        if (string.isEmpty()) {
            RLog.w(TAG, "No formally linked VIN found, fall back to raw scan value");
            string = this.mSharedPreferences.getString("RawInputVin", "");
        }
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("vehicle vin retrieved from local storage: ", string, TAG);
        return string;
    }

    public void setDriverToVehicleLink(DriverToVehicleLink driverToVehicleLink) {
        RLog.i(TAG, "persist D2V link: " + driverToVehicleLink);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString("LinkedVehicleVin", driverToVehicleLink.getVin());
        editorEdit.putString(LINKED_ID_PREF_TAG, driverToVehicleLink.getLinkId());
        editorEdit.putString(LINK_START_TIMESTAMP_PREF_TAG, driverToVehicleLink.getLinkStartAt());
        setLinkedVehicleData(driverToVehicleLink.getVehicleInformation());
        setSmileLightData(driverToVehicleLink.getSmileLightInfo());
        editorEdit.commit();
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(BroadcastIntentDefinitions.INTENT_ACTION_D2V_CHANGED, this.mLocalBroadcastManager);
    }

    public void setEncodedKey(String str) {
        RLog.i(TAG, "setting encoded Key");
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString("LinkedVehicleKey", str);
        editorEdit.commit();
    }

    public void setLinkedVehicleData(VehicleData vehicleData) {
        if (vehicleData != null) {
            RLog.i(TAG, "persist vehicle data : " + vehicleData);
            SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
            editorEdit.putString("VehicleOperationalStatus", vehicleData.getVehicleOperationalStatus());
            editorEdit.putString("VehicleServiceTier", vehicleData.getServiceTier());
            editorEdit.putLong(LAST_VEHICLE_STATUS_UPDATED_TIME, DateTime.now().getMillis());
            editorEdit.commit();
        }
    }

    public void setLinkedVehicleVin(String str) {
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("setting linked vehicle vin: ", str, TAG);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString("LinkedVehicleVin", str);
        editorEdit.commit();
        sendBroadCastForVINUpdate();
    }

    public void setPostTripDVICCompletedFlag(Boolean bool) {
        RLog.i(TAG, "persist post-trip DVIC completed flag : " + bool);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putBoolean(POST_TRIP_DVIC_COMPLETED_PREF_TAG, bool.booleanValue());
        editorEdit.commit();
    }

    public void setPreTripDVICCompletedFlag(Boolean bool) {
        RLog.i(TAG, "persist pre-trip DVIC completed flag : " + bool);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putBoolean(PRE_TRIP_DVIC_COMPLETED_PREF_TAG, bool.booleanValue());
        editorEdit.commit();
    }

    public void setPreTripDVICEndedFlag(Boolean bool) {
        RLog.i(TAG, "persist pre-trip DVIC activity ended flag: " + bool);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putBoolean(PRE_TRIP_DVIC_ENDED_PREF_TAG, bool.booleanValue());
        editorEdit.commit();
    }

    public void setRawInputVin(String str) {
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("setting raw input vin: ", str, TAG);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString("RawInputVin", str);
        editorEdit.commit();
        sendBroadCastForVINUpdate();
    }

    public void setScanTimestamp(String str) {
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("latest vin scan timestamp: ", str, TAG);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(SCAN_TIMESTAMP_PREF_TAG, str);
        editorEdit.commit();
    }

    public void setSmileLightData(SmileLightInfo smileLightInfo) {
        if (smileLightInfo != null) {
            SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
            editorEdit.putString("SmileLightColor", smileLightInfo.getLightColor());
            editorEdit.apply();
        }
    }

    public void setStoredSessionId(String str) {
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("setting current session ID: ", str, TAG);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(SESSION_ID_PREF_TAG, str);
        editorEdit.commit();
    }

    public void setSwitchVehicleRequiredFlag(Boolean bool) {
        RLog.i(TAG, "persist switch vehicle required flag : " + bool);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putBoolean(SWITCH_VEHICLE_REQUIRED_FLAG_TAG, bool.booleanValue());
        editorEdit.commit();
    }

    public void setVehicleOperationalStatus(String str) {
        if (str != null) {
            SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
            editorEdit.putString("VehicleOperationalStatus", str);
            editorEdit.putLong(LAST_VEHICLE_STATUS_UPDATED_TIME, DateTime.now().getMillis());
            editorEdit.apply();
        }
    }
}
