package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.GetPackageConfigurationResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* JADX INFO: loaded from: classes18.dex */
public class GetPackageConfigurationResultJsonUnmarshaller implements Unmarshaller<GetPackageConfigurationResult, JsonUnmarshallerContext> {
    private static GetPackageConfigurationResultJsonUnmarshaller instance;

    public static GetPackageConfigurationResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new GetPackageConfigurationResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public GetPackageConfigurationResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        GetPackageConfigurationResult getPackageConfigurationResult = new GetPackageConfigurationResult();
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        reader.beginObject();
        while (reader.hasNext()) {
            if (reader.nextName().equals("versionUpdateByJobsConfig")) {
                getPackageConfigurationResult.setVersionUpdateByJobsConfig(VersionUpdateByJobsConfigJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return getPackageConfigurationResult;
    }
}
