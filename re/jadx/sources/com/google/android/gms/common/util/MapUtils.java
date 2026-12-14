package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.amplifyframework.core.model.ModelIdentifier;
import java.util.HashMap;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticOutline1;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes8.dex */
public class MapUtils {
    public static void writeStringMapToJson(@NonNull StringBuilder sb, @NonNull HashMap<String, String> map) {
        sb.append(VectorFormat.DEFAULT_PREFIX);
        boolean z2 = true;
        for (String str : map.keySet()) {
            if (!z2) {
                sb.append(",");
            }
            String str2 = map.get(str);
            StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, str, "\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, str2, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
            }
            z2 = false;
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
    }
}
