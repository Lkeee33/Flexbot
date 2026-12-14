package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.DeletePackageVersionResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* JADX INFO: loaded from: classes18.dex */
public class DeletePackageVersionResultJsonUnmarshaller implements Unmarshaller<DeletePackageVersionResult, JsonUnmarshallerContext> {
    private static DeletePackageVersionResultJsonUnmarshaller instance;

    public static DeletePackageVersionResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new DeletePackageVersionResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public DeletePackageVersionResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        return new DeletePackageVersionResult();
    }
}
