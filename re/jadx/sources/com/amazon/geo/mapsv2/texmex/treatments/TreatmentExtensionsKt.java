package com.amazon.geo.mapsv2.texmex.treatments;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.texmexconfig.models.Treatment;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreatmentExtensions.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u001a\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007\u001a\u001a\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\t\u001a\u001a\u0010\n\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000b\u001a\u001a\u0010\f\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\r\u001a\u001a\u0010\u000e\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u001a&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¨\u0006\u0011"}, d2 = {"getValueAsBoolean", "", "Lcom/amazon/texmexconfig/models/Treatment;", "key", "", "defaultValue", "getValueAsInt", "", "getValueAsLong", "", "getValueAsFloat", "", "getValueAsDouble", "", "getValueAsString", "getValueAsIntList", "", "MajixAndroidPlatform_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TreatmentExtensionsKt {
    public static final boolean getValueAsBoolean(Treatment treatment, String key, boolean z2) {
        Intrinsics.checkNotNullParameter(treatment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String str = treatment.getVariables().get(key);
        if (str != null) {
            Boolean boolStringValAsBoolean = TexMexDataConversions.INSTANCE.stringValAsBoolean(str);
            if (boolStringValAsBoolean != null) {
                return boolStringValAsBoolean.booleanValue();
            }
            MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(treatment), G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Treatment '", treatment.getName(), "': invalid Boolean value '", str, "' for value '"), key, "'"), null, null, 12, null);
        }
        return z2;
    }

    public static final double getValueAsDouble(Treatment treatment, String key, double d2) {
        Intrinsics.checkNotNullParameter(treatment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String str = treatment.getVariables().get(key);
        if (str != null) {
            Double dStringValAsDouble = TexMexDataConversions.INSTANCE.stringValAsDouble(str);
            if (dStringValAsDouble != null) {
                return dStringValAsDouble.doubleValue();
            }
            MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(treatment), G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Treatment '", treatment.getName(), "': invalid Double value '", str, "' for value '"), key, "'"), null, null, 12, null);
        }
        return d2;
    }

    public static final float getValueAsFloat(Treatment treatment, String key, float f2) {
        Intrinsics.checkNotNullParameter(treatment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String str = treatment.getVariables().get(key);
        if (str != null) {
            Float fStringValAsFloat = TexMexDataConversions.INSTANCE.stringValAsFloat(str);
            if (fStringValAsFloat != null) {
                return fStringValAsFloat.floatValue();
            }
            MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(treatment), G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Treatment '", treatment.getName(), "': invalid Float value '", str, "' for value '"), key, "'"), null, null, 12, null);
        }
        return f2;
    }

    public static final int getValueAsInt(Treatment treatment, String key, int i2) {
        Intrinsics.checkNotNullParameter(treatment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String str = treatment.getVariables().get(key);
        if (str != null) {
            Integer numStringValAsInt = TexMexDataConversions.INSTANCE.stringValAsInt(str);
            if (numStringValAsInt != null) {
                return numStringValAsInt.intValue();
            }
            MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(treatment), G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Treatment '", treatment.getName(), "': invalid Int value '", str, "' for value '"), key, "'"), null, null, 12, null);
        }
        return i2;
    }

    public static final List<Integer> getValueAsIntList(Treatment treatment, String key, List<Integer> defaultValue) {
        Intrinsics.checkNotNullParameter(treatment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String str = treatment.getVariables().get(key);
        if (str != null) {
            List<Integer> listStringValAsIntList = TexMexDataConversions.INSTANCE.stringValAsIntList(str);
            if (listStringValAsIntList != null) {
                return listStringValAsIntList;
            }
            MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(treatment), G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Treatment '", treatment.getName(), "': invalid List value '", str, "' for value '"), key, "'"), null, null, 12, null);
        }
        return defaultValue;
    }

    public static final long getValueAsLong(Treatment treatment, String key, long j2) {
        Intrinsics.checkNotNullParameter(treatment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String str = treatment.getVariables().get(key);
        if (str != null) {
            Long lStringValAsLong = TexMexDataConversions.INSTANCE.stringValAsLong(str);
            if (lStringValAsLong != null) {
                return lStringValAsLong.longValue();
            }
            MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(treatment), G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Treatment '", treatment.getName(), "': invalid Long value '", str, "' for value '"), key, "'"), null, null, 12, null);
        }
        return j2;
    }

    public static final String getValueAsString(Treatment treatment, String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(treatment, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String str = treatment.getVariables().get(key);
        return str == null ? defaultValue : str;
    }
}
