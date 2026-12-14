package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.VersionUpdateByJobsConfig;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* JADX INFO: loaded from: classes18.dex */
class VersionUpdateByJobsConfigJsonUnmarshaller implements Unmarshaller<VersionUpdateByJobsConfig, JsonUnmarshallerContext> {
    private static VersionUpdateByJobsConfigJsonUnmarshaller instance;

    public static VersionUpdateByJobsConfigJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new VersionUpdateByJobsConfigJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public VersionUpdateByJobsConfig unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (!reader.isContainer()) {
            reader.skipValue();
            return null;
        }
        VersionUpdateByJobsConfig versionUpdateByJobsConfig = new VersionUpdateByJobsConfig();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals("enabled")) {
                versionUpdateByJobsConfig.setEnabled(SimpleTypeJsonUnmarshallers.BooleanJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("roleArn")) {
                versionUpdateByJobsConfig.setRoleArn(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return versionUpdateByJobsConfig;
    }
}
