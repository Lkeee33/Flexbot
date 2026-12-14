package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazonaws.services.iot.model.MaintenanceWindow;
import com.amazonaws.util.json.AwsJsonWriter;

/* JADX INFO: loaded from: classes18.dex */
class MaintenanceWindowJsonMarshaller {
    private static MaintenanceWindowJsonMarshaller instance;

    public static MaintenanceWindowJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new MaintenanceWindowJsonMarshaller();
        }
        return instance;
    }

    public void marshall(MaintenanceWindow maintenanceWindow, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (maintenanceWindow.getStartTime() != null) {
            String startTime = maintenanceWindow.getStartTime();
            awsJsonWriter.name(Extras.INSTANT_OFFER_START_TIME);
            awsJsonWriter.value(startTime);
        }
        if (maintenanceWindow.getDurationInMinutes() != null) {
            Integer durationInMinutes = maintenanceWindow.getDurationInMinutes();
            awsJsonWriter.name("durationInMinutes");
            awsJsonWriter.value(durationInMinutes);
        }
        awsJsonWriter.endObject();
    }
}
