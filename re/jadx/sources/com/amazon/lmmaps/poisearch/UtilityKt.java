package com.amazon.lmmaps.poisearch;

import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import com.amazon.geospatial.ui.MapViewExpandableWidget$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Utility.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LOG_TAG", "", "", "getLOG_TAG", "(Ljava/lang/Object;)Ljava/lang/String;", "LMMapsPoiSearch-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class UtilityKt {
    public static final String getLOG_TAG(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj.getClass().isAnonymousClass()) {
            String name = obj.getClass().getName();
            if (name.length() > 23) {
                return UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3.m(MapViewExpandableWidget$$ExternalSyntheticOutline0.m(23, name), name, "substring(...)");
            }
            Intrinsics.checkNotNull(name);
            return name;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() > 23) {
            return MarqueeAnimationMode$$ExternalSyntheticOutline0.m(0, 23, simpleName, "substring(...)");
        }
        Intrinsics.checkNotNull(simpleName);
        return simpleName;
    }
}
