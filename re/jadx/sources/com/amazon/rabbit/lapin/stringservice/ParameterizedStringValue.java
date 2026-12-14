package com.amazon.rabbit.lapin.stringservice;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lapin.utils.DateUtils;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParameterizedStringValue.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J/\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/lapin/stringservice/ParameterizedStringValue;", "", "type", "Lcom/amazon/rabbit/lapin/stringservice/ParameterizedStringValueType;", "value", "", "modifiers", "", "<init>", "(Lcom/amazon/rabbit/lapin/stringservice/ParameterizedStringValueType;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Lcom/amazon/rabbit/lapin/stringservice/ParameterizedStringValueType;", "getValue", "()Ljava/lang/String;", "getModifiers", "()Ljava/util/List;", "valueAsLocalTime", "Ljava/time/LocalTime;", "getValueAsLocalTime", "()Ljava/time/LocalTime;", "valueAsLocalZonedDateTime", "Ljava/time/ZonedDateTime;", "getValueAsLocalZonedDateTime", "()Ljava/time/ZonedDateTime;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ParameterizedStringValue {
    public static final String DEFAULT_DATETIME_SKELETON = "MMMdhmma";
    private final List<String> modifiers;
    private final ParameterizedStringValueType type;
    private final String value;
    public static final int $stable = 8;

    public ParameterizedStringValue(ParameterizedStringValueType type, String value, List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        this.type = type;
        this.value = value;
        this.modifiers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParameterizedStringValue copy$default(ParameterizedStringValue parameterizedStringValue, ParameterizedStringValueType parameterizedStringValueType, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            parameterizedStringValueType = parameterizedStringValue.type;
        }
        if ((i2 & 2) != 0) {
            str = parameterizedStringValue.value;
        }
        if ((i2 & 4) != 0) {
            list = parameterizedStringValue.modifiers;
        }
        return parameterizedStringValue.copy(parameterizedStringValueType, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ParameterizedStringValueType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final List<String> component3() {
        return this.modifiers;
    }

    public final ParameterizedStringValue copy(ParameterizedStringValueType type, String value, List<String> modifiers) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        return new ParameterizedStringValue(type, value, modifiers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParameterizedStringValue)) {
            return false;
        }
        ParameterizedStringValue parameterizedStringValue = (ParameterizedStringValue) other;
        return this.type == parameterizedStringValue.type && Intrinsics.areEqual(this.value, parameterizedStringValue.value) && Intrinsics.areEqual(this.modifiers, parameterizedStringValue.modifiers);
    }

    public final List<String> getModifiers() {
        return this.modifiers;
    }

    public final ParameterizedStringValueType getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public final LocalTime getValueAsLocalTime() {
        return DateUtils.INSTANCE.parseTime(this.value);
    }

    public final ZonedDateTime getValueAsLocalZonedDateTime() {
        return DateUtils.INSTANCE.parsedDateWithUTCTimeZoneAsLocalTimeZone(this.value);
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.value);
        List<String> list = this.modifiers;
        return iM + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        ParameterizedStringValueType parameterizedStringValueType = this.type;
        String str = this.value;
        List<String> list = this.modifiers;
        StringBuilder sb = new StringBuilder("ParameterizedStringValue(type=");
        sb.append(parameterizedStringValueType);
        sb.append(", value=");
        sb.append(str);
        sb.append(", modifiers=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
