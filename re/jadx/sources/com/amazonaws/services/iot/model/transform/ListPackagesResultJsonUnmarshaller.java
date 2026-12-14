package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.ListPackagesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListPackagesResultJsonUnmarshaller implements Unmarshaller<ListPackagesResult, JsonUnmarshallerContext> {
    private static ListPackagesResultJsonUnmarshaller instance;

    public static ListPackagesResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new ListPackagesResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public ListPackagesResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListPackagesResult listPackagesResult = new ListPackagesResult();
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals("packageSummaries")) {
                listPackagesResult.setPackageSummaries(new ListUnmarshaller(PackageSummaryJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals(LazyTypeDeserializersKt.NEXT_TOKEN_KEY)) {
                listPackagesResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return listPackagesResult;
    }
}
