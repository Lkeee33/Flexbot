package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazonaws.services.iot.model.MaintenanceWindow;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* JADX INFO: loaded from: classes18.dex */
class MaintenanceWindowJsonUnmarshaller implements Unmarshaller<MaintenanceWindow, JsonUnmarshallerContext> {
    private static MaintenanceWindowJsonUnmarshaller instance;

    public static MaintenanceWindowJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new MaintenanceWindowJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public MaintenanceWindow unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (!reader.isContainer()) {
            reader.skipValue();
            return null;
        }
        MaintenanceWindow maintenanceWindow = new MaintenanceWindow();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals(Extras.INSTANT_OFFER_START_TIME)) {
                maintenanceWindow.setStartTime(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("durationInMinutes")) {
                maintenanceWindow.setDurationInMinutes(SimpleTypeJsonUnmarshallers.IntegerJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return maintenanceWindow;
    }
}
