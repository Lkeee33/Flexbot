package com.amazon.rabbit.android.data.gateway.translators;

import com.amazon.rabbit.android.data.device.model.OMWDevice;
import com.google.common.base.Function;
import javax.inject.Inject;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CoralDeviceJSONToDeviceTranslator implements Function<JSONObject, OMWDevice> {
    private static final String DEVICE_ID = "deviceId";
    private static final String DEVICE_SERIAL_NUMBER = "deviceSerialNumber";
    private static final String DEVICE_TYPE_ID = "deviceTypeId";
    private static final String LOG_TAG = "CoralPersonJSONToTransporterTranslator";
    private final JSONHelper jsonHelper;

    @Inject
    public CoralDeviceJSONToDeviceTranslator(JSONHelper jSONHelper) {
        this.jsonHelper = jSONHelper;
    }

    @Override // com.google.common.base.Function
    public OMWDevice apply(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        jSONObject.toString();
        OMWDevice oMWDevice = new OMWDevice(this.jsonHelper.optString(jSONObject, DEVICE_TYPE_ID), this.jsonHelper.optString(jSONObject, "deviceId"), this.jsonHelper.optString(jSONObject, "deviceSerialNumber"));
        jSONObject.toString();
        oMWDevice.toString();
        return oMWDevice;
    }
}
