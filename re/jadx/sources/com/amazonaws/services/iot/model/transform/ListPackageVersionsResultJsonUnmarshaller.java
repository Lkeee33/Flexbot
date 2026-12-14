package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.ListPackageVersionsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListPackageVersionsResultJsonUnmarshaller implements Unmarshaller<ListPackageVersionsResult, JsonUnmarshallerContext> {
    private static ListPackageVersionsResultJsonUnmarshaller instance;

    public static ListPackageVersionsResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new ListPackageVersionsResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public ListPackageVersionsResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListPackageVersionsResult listPackageVersionsResult = new ListPackageVersionsResult();
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals("packageVersionSummaries")) {
                listPackageVersionsResult.setPackageVersionSummaries(new ListUnmarshaller(PackageVersionSummaryJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals(LazyTypeDeserializersKt.NEXT_TOKEN_KEY)) {
                listPackageVersionsResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return listPackageVersionsResult;
    }
}
