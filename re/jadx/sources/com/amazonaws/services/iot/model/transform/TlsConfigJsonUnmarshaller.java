package com.amazonaws.services.iot.model.transform;

import com.amazonaws.services.iot.model.TlsConfig;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

/* JADX INFO: loaded from: classes18.dex */
class TlsConfigJsonUnmarshaller implements Unmarshaller<TlsConfig, JsonUnmarshallerContext> {
    private static TlsConfigJsonUnmarshaller instance;

    public static TlsConfigJsonUnmarshaller getInstance() {
        if (instance == null) {
            instance = new TlsConfigJsonUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public TlsConfig unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader reader = jsonUnmarshallerContext.getReader();
        if (!reader.isContainer()) {
            reader.skipValue();
            return null;
        }
        TlsConfig tlsConfig = new TlsConfig();
        reader.beginObject();
        while (reader.hasNext()) {
            if (reader.nextName().equals("securityPolicy")) {
                tlsConfig.setSecurityPolicy(SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext));
            } else {
                reader.skipValue();
            }
        }
        reader.endObject();
        return tlsConfig;
    }
}
