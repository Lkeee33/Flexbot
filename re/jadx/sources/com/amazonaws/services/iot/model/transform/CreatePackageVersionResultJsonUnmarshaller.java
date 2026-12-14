package com.amazonaws.services.iot.model.transform;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazonaws.services.iot.model.CreatePackageVersionResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.MapUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* JADX INFO: loaded from: classes18.dex */
public class CreatePackageVersionResultJsonUnmarshaller implements Unmarshaller<CreatePackageVersionResult, JsonUnmarshallerContext> {
    private static CreatePackageVersionResultJsonUnmarshaller instance;

    public static CreatePackageVersionResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new CreatePackageVersionResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public CreatePackageVersionResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        CreatePackageVersionResult createPackageVersionResult = new CreatePackageVersionResult();
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals("packageVersionArn")) {
                createPackageVersionResult.setPackageVersionArn(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("packageName")) {
                createPackageVersionResult.setPackageName(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("versionName")) {
                createPackageVersionResult.setVersionName(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals(MetricsConstants.DESCRIPTION)) {
                createPackageVersionResult.setDescription(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals(MessageBusConstant.ATTRIBUTES)) {
                createPackageVersionResult.setAttributes(new MapUnmarshaller(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("status")) {
                createPackageVersionResult.setStatus(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals("errorReason")) {
                createPackageVersionResult.setErrorReason(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return createPackageVersionResult;
    }
}
