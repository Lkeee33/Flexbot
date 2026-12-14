package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazonaws.services.iot.model.ScheduledJobRollout;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* JADX INFO: loaded from: classes18.dex */
class ScheduledJobRolloutJsonUnmarshaller implements Unmarshaller<ScheduledJobRollout, JsonUnmarshallerContext> {
    private static ScheduledJobRolloutJsonUnmarshaller instance;

    public static ScheduledJobRolloutJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new ScheduledJobRolloutJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public ScheduledJobRollout unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (!reader.isContainer()) {
            reader.skipValue();
            return null;
        }
        ScheduledJobRollout scheduledJobRollout = new ScheduledJobRollout();
        reader.beginObject();
        while (reader.hasNext()) {
            if (reader.nextName().equals(Extras.INSTANT_OFFER_START_TIME)) {
                scheduledJobRollout.setStartTime(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return scheduledJobRollout;
    }
}
