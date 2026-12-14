package com.amazonaws.services.logs.model.transform;

import com.amazonaws.services.logs.model.DescribeDestinationsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class DescribeDestinationsResultJsonUnmarshaller implements Unmarshaller<DescribeDestinationsResult, JsonUnmarshallerContext> {
    private static DescribeDestinationsResultJsonUnmarshaller instance;

    public static DescribeDestinationsResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new DescribeDestinationsResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public DescribeDestinationsResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        DescribeDestinationsResult describeDestinationsResult = new DescribeDestinationsResult();
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals("destinations")) {
                describeDestinationsResult.setDestinations(new ListUnmarshaller(DestinationJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals(LazyTypeDeserializersKt.NEXT_TOKEN_KEY)) {
                describeDestinationsResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return describeDestinationsResult;
    }
}
