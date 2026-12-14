package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.ListManagedJobTemplatesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;
import com.amplifyframework.api.aws.LazyTypeDeserializersKt;

/* JADX INFO: loaded from: classes18.dex */
public class ListManagedJobTemplatesResultJsonUnmarshaller implements Unmarshaller<ListManagedJobTemplatesResult, JsonUnmarshallerContext> {
    private static ListManagedJobTemplatesResultJsonUnmarshaller instance;

    public static ListManagedJobTemplatesResultJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new ListManagedJobTemplatesResultJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public ListManagedJobTemplatesResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        ListManagedJobTemplatesResult listManagedJobTemplatesResult = new ListManagedJobTemplatesResult();
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        reader.beginObject();
        while (reader.hasNext()) {
            String strNextName = reader.nextName();
            if (strNextName.equals("managedJobTemplates")) {
                listManagedJobTemplatesResult.setManagedJobTemplates(new ListUnmarshaller(ManagedJobTemplateSummaryJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext));
            } else if (strNextName.equals(LazyTypeDeserializersKt.NEXT_TOKEN_KEY)) {
                listManagedJobTemplatesResult.setNextToken(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return listManagedJobTemplatesResult;
    }
}
