package com.bugsnag.android;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes27.dex */
public class StackframeDeserializer {
    public static Stackframe deserialize(Map map) {
        return new Stackframe((String) MapUtils.getOrNull(map, "method"), (String) MapUtils.getOrNull(map, "file"), (Number) MapUtils.getOrNull(map, "lineNumber"), (Boolean) MapUtils.getOrNull(map, "inProject"), (Map) MapUtils.getOrNull(map, EzetapConstants.CODE), (Number) MapUtils.getOrNull(map, "columnNumber"));
    }
}
