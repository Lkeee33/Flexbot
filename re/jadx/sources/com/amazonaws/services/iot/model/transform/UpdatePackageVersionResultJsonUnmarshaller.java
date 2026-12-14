package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.UpdatePackageVersionResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* JADX INFO: loaded from: classes18.dex */
public class UpdatePackageVersionResultJsonUnmarshaller implements Unmarshaller<UpdatePackageVersionResult, JsonUnmarshallerContext> {
    private static UpdatePackageVersionResultJsonUnmarshaller instance;

    public static UpdatePackageVersionResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new UpdatePackageVersionResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public UpdatePackageVersionResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new UpdatePackageVersionResult();
    }
}
