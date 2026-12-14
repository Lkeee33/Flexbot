package com.google.protobuf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes15.dex */
public class TextFormatParseInfoTree$Builder {
    public final HashMap locationsFromField = new HashMap();
    public final HashMap subtreeBuildersFromField = new HashMap();

    private TextFormatParseInfoTree$Builder() {
    }

    public final TextFormatParseInfoTree$Builder getBuilderForSubMessageField(Descriptors.FieldDescriptor fieldDescriptor) {
        HashMap map = this.subtreeBuildersFromField;
        List arrayList = (List) map.get(fieldDescriptor);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(fieldDescriptor, arrayList);
        }
        TextFormatParseInfoTree$Builder textFormatParseInfoTree$Builder = new TextFormatParseInfoTree$Builder();
        arrayList.add(textFormatParseInfoTree$Builder);
        return textFormatParseInfoTree$Builder;
    }
}
