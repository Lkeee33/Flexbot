package com.amazonaws.services.logs.model.transform;

import com.amazonaws.services.logs.model.RejectedLogEventsInfo;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* JADX INFO: loaded from: classes18.dex */
class RejectedLogEventsInfoJsonUnmarshaller implements Unmarshaller<RejectedLogEventsInfo, JsonUnmarshallerContext> {
    private static RejectedLogEventsInfoJsonUnmarshaller instance;

    public static RejectedLogEventsInfoJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new RejectedLogEventsInfoJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public RejectedLogEventsInfo unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (!reader.isContainer()) {
            reader.skipValue();
            return null;
        }
        RejectedLogEventsInfo rejectedLogEventsInfo = new RejectedLogEventsInfo();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals("tooNewLogEventStartIndex")) {
                rejectedLogEventsInfo.setTooNewLogEventStartIndex(SimpleTypeJsonUnmarshallers.IntegerJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("tooOldLogEventEndIndex")) {
                rejectedLogEventsInfo.setTooOldLogEventEndIndex(SimpleTypeJsonUnmarshallers.IntegerJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("expiredLogEventEndIndex")) {
                rejectedLogEventsInfo.setExpiredLogEventEndIndex(SimpleTypeJsonUnmarshallers.IntegerJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return rejectedLogEventsInfo;
    }
}
