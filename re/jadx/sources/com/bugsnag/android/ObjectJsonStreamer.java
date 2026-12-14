package com.bugsnag.android;

import com.bugsnag.android.internal.DateUtils;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.collections.SetsKt__SetsJVMKt;

/* JADX INFO: compiled from: ObjectJsonStreamer.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/bugsnag/android/ObjectJsonStreamer;", "", "<init>", "()V", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ObjectJsonStreamer {
    private static final Set<Pattern> DEFAULT_REDACTED_KEYS = SetsKt__SetsJVMKt.setOf(Pattern.compile(".*password.*", 2));
    public static final String OBJECT_PLACEHOLDER = "[OBJECT]";
    public static final String REDACTED_PLACEHOLDER = "[REDACTED]";
    public Set<Pattern> redactedKeys = DEFAULT_REDACTED_KEYS;

    public static /* synthetic */ void objectToStream$default(ObjectJsonStreamer objectJsonStreamer, Object obj, JsonStream jsonStream, boolean z2, int i2, Object obj2) throws IOException {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        objectJsonStreamer.objectToStream(obj, jsonStream, z2);
    }

    public final void objectToStream(Object obj, JsonStream jsonStream, boolean z2) throws IOException {
        if (obj == null) {
            jsonStream.nullValue();
            return;
        }
        if (obj instanceof String) {
            jsonStream.value((String) obj);
            return;
        }
        if (obj instanceof Number) {
            jsonStream.value((Number) obj);
            return;
        }
        if (obj instanceof Boolean) {
            jsonStream.value(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof JsonStream.Streamable) {
            ((JsonStream.Streamable) obj).toStream(jsonStream);
            return;
        }
        if (obj instanceof Date) {
            jsonStream.value(DateUtils.toIso8601((Date) obj));
            return;
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof Collection) {
                jsonStream.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    objectToStream$default(this, it.next(), jsonStream, false, 4, null);
                }
                jsonStream.endArray();
                return;
            }
            if (!obj.getClass().isArray()) {
                jsonStream.value(OBJECT_PLACEHOLDER);
                return;
            }
            jsonStream.beginArray();
            int length = Array.getLength(obj);
            for (int i2 = 0; i2 < length; i2++) {
                objectToStream$default(this, Array.get(obj, i2), jsonStream, false, 4, null);
            }
            jsonStream.endArray();
            return;
        }
        jsonStream.beginObject();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            if (key instanceof String) {
                String str = (String) key;
                jsonStream.name(str);
                if (z2) {
                    Set<Pattern> set = this.redactedKeys;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator<T> it2 = set.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((Pattern) it2.next()).matcher(str).matches()) {
                                    jsonStream.value("[REDACTED]");
                                    break;
                                }
                            }
                        }
                    }
                }
                objectToStream(entry.getValue(), jsonStream, z2);
                break;
            }
        }
        jsonStream.endObject();
    }
}
