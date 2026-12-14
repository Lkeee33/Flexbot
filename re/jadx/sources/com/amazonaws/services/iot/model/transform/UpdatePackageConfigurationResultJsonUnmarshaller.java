package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.UpdatePackageConfigurationResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* JADX INFO: loaded from: classes18.dex */
public class UpdatePackageConfigurationResultJsonUnmarshaller implements Unmarshaller<UpdatePackageConfigurationResult, JsonUnmarshallerContext> {
    private static UpdatePackageConfigurationResultJsonUnmarshaller instance;

    public static UpdatePackageConfigurationResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new UpdatePackageConfigurationResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public UpdatePackageConfigurationResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new UpdatePackageConfigurationResult();
    }
}
