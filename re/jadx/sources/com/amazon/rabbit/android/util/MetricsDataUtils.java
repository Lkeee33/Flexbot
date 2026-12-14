package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricsDataUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/util/MetricsDataUtils;", "", "<init>", "()V", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetricsDataUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_ATTRIBUTE_LENGTH = 200;

    /* JADX INFO: compiled from: MetricsDataUtils.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/util/MetricsDataUtils$Companion;", "", "<init>", "()V", "MAX_ATTRIBUTE_LENGTH", "", "createBatchedAttributeValues", "", "", "attributeTokens", "separator", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ List createBatchedAttributeValues$default(Companion companion, List list, String str, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str = ",";
            }
            return companion.createBatchedAttributeValues(list, str);
        }

        public final List<String> createBatchedAttributeValues(List<String> attributeTokens, String separator) {
            Intrinsics.checkNotNullParameter(attributeTokens, "attributeTokens");
            Intrinsics.checkNotNullParameter(separator, "separator");
            ArrayList arrayList = new ArrayList();
            String strValueOf = null;
            for (String str : attributeTokens) {
                if (strValueOf == null) {
                    strValueOf = String.valueOf(str);
                } else {
                    if (separator.length() + str.length() + strValueOf.length() < 200) {
                        strValueOf = ((Object) strValueOf) + separator + str;
                    } else {
                        arrayList.add(strValueOf);
                        strValueOf = str;
                    }
                }
            }
            if (strValueOf != null) {
                arrayList.add(strValueOf);
            }
            return arrayList;
        }
    }
}
