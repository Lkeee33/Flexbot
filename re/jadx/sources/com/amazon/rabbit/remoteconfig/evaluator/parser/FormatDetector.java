package com.amazon.rabbit.remoteconfig.evaluator.parser;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormatDetector.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/parser/FormatDetector;", "", "<init>", "()V", "detect", "Lcom/amazon/rabbit/remoteconfig/evaluator/parser/ConfigFormat;", "json", "", "", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FormatDetector {
    public static final FormatDetector INSTANCE = new FormatDetector();

    private FormatDetector() {
    }

    public final ConfigFormat detect(Map<String, ? extends Object> json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.get("configs") instanceof List) {
            return ConfigFormat.SRECON;
        }
        if ((json.get("flags") instanceof Map) || ((json.get("values") instanceof Map) && json.containsKey("version"))) {
            return ConfigFormat.APPCONFIG_CLOUD;
        }
        if (json.isEmpty()) {
            return null;
        }
        Collection<? extends Object> collectionValues = json.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof List)) {
                    return null;
                }
            }
        }
        return ConfigFormat.APPCONFIG_LOCAL;
    }
}
