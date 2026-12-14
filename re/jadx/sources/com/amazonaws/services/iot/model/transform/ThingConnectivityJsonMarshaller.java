package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.amazonaws.services.iot.model.ThingConnectivity;
import com.amazonaws.util.json.AwsJsonWriter;
import com.citibox.devices.domain.models.BleState;

/* JADX INFO: loaded from: classes18.dex */
class ThingConnectivityJsonMarshaller {
    private static ThingConnectivityJsonMarshaller instance;

    public static ThingConnectivityJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new ThingConnectivityJsonMarshaller();
        }
        return instance;
    }

    public void marshall(ThingConnectivity thingConnectivity, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (thingConnectivity.getConnected() != null) {
            Boolean connected = thingConnectivity.getConnected();
            awsJsonWriter.name(BleState.CONNECTED);
            awsJsonWriter.value(connected.booleanValue());
        }
        if (thingConnectivity.getTimestamp() != null) {
            Long timestamp = thingConnectivity.getTimestamp();
            awsJsonWriter.name(KirchhoffDaoConstants.COLUMN_TIMESTAMP);
            awsJsonWriter.value(timestamp);
        }
        if (thingConnectivity.getDisconnectReason() != null) {
            String disconnectReason = thingConnectivity.getDisconnectReason();
            awsJsonWriter.name("disconnectReason");
            awsJsonWriter.value(disconnectReason);
        }
        awsJsonWriter.endObject();
    }
}
