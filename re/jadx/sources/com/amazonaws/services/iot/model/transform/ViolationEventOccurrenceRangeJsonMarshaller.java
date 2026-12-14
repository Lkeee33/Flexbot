package com.amazonaws.services.iot.model.transform;

import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazonaws.services.iot.model.ViolationEventOccurrenceRange;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

/* JADX INFO: loaded from: classes18.dex */
class ViolationEventOccurrenceRangeJsonMarshaller {
    private static ViolationEventOccurrenceRangeJsonMarshaller instance;

    public static ViolationEventOccurrenceRangeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new ViolationEventOccurrenceRangeJsonMarshaller();
        }
        return instance;
    }

    public void marshall(ViolationEventOccurrenceRange violationEventOccurrenceRange, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (violationEventOccurrenceRange.getStartTime() != null) {
            Date startTime = violationEventOccurrenceRange.getStartTime();
            awsJsonWriter.name(Extras.INSTANT_OFFER_START_TIME);
            awsJsonWriter.value(startTime);
        }
        if (violationEventOccurrenceRange.getEndTime() != null) {
            Date endTime = violationEventOccurrenceRange.getEndTime();
            awsJsonWriter.name("endTime");
            awsJsonWriter.value(endTime);
        }
        awsJsonWriter.endObject();
    }
}
