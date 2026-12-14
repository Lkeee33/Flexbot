package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazonaws.services.iot.model.MaintenanceWindow;
import com.amazonaws.services.iot.model.SchedulingConfig;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
class SchedulingConfigJsonMarshaller {
    private static SchedulingConfigJsonMarshaller instance;

    public static SchedulingConfigJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new SchedulingConfigJsonMarshaller();
        }
        return instance;
    }

    public void marshall(SchedulingConfig schedulingConfig, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (schedulingConfig.getStartTime() != null) {
            String startTime = schedulingConfig.getStartTime();
            awsJsonWriter.name(Extras.INSTANT_OFFER_START_TIME);
            awsJsonWriter.value(startTime);
        }
        if (schedulingConfig.getEndTime() != null) {
            String endTime = schedulingConfig.getEndTime();
            awsJsonWriter.name("endTime");
            awsJsonWriter.value(endTime);
        }
        if (schedulingConfig.getEndBehavior() != null) {
            String endBehavior = schedulingConfig.getEndBehavior();
            awsJsonWriter.name("endBehavior");
            awsJsonWriter.value(endBehavior);
        }
        if (schedulingConfig.getMaintenanceWindows() != null) {
            List<MaintenanceWindow> maintenanceWindows = schedulingConfig.getMaintenanceWindows();
            awsJsonWriter.name("maintenanceWindows");
            awsJsonWriter.beginArray();
            for (MaintenanceWindow maintenanceWindow : maintenanceWindows) {
                if (maintenanceWindow != null) {
                    MaintenanceWindowJsonMarshaller.getInstance().marshall(maintenanceWindow, awsJsonWriter);
                }
            }
            awsJsonWriter.endArray();
        }
        awsJsonWriter.endObject();
    }
}
