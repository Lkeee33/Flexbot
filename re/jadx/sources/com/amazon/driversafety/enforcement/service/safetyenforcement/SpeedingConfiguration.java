package com.amazon.driversafety.enforcement.service.safetyenforcement;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedingConfiguration;", "", "speedRangeAndSeverityList", "", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SpeedRangeAndSeverityList;", "version", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getSpeedRangeAndSeverityList", "()Ljava/util/List;", "getVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpeedingConfiguration {
    private final List<SpeedRangeAndSeverityList> speedRangeAndSeverityList;
    private final String version;

    public SpeedingConfiguration(List<SpeedRangeAndSeverityList> speedRangeAndSeverityList, String version) {
        Intrinsics.checkNotNullParameter(speedRangeAndSeverityList, "speedRangeAndSeverityList");
        Intrinsics.checkNotNullParameter(version, "version");
        this.speedRangeAndSeverityList = speedRangeAndSeverityList;
        this.version = version;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpeedingConfiguration copy$default(SpeedingConfiguration speedingConfiguration, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = speedingConfiguration.speedRangeAndSeverityList;
        }
        if ((i2 & 2) != 0) {
            str = speedingConfiguration.version;
        }
        return speedingConfiguration.copy(list, str);
    }

    public final List<SpeedRangeAndSeverityList> component1() {
        return this.speedRangeAndSeverityList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final SpeedingConfiguration copy(List<SpeedRangeAndSeverityList> speedRangeAndSeverityList, String version) {
        Intrinsics.checkNotNullParameter(speedRangeAndSeverityList, "speedRangeAndSeverityList");
        Intrinsics.checkNotNullParameter(version, "version");
        return new SpeedingConfiguration(speedRangeAndSeverityList, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedingConfiguration)) {
            return false;
        }
        SpeedingConfiguration speedingConfiguration = (SpeedingConfiguration) other;
        return Intrinsics.areEqual(this.speedRangeAndSeverityList, speedingConfiguration.speedRangeAndSeverityList) && Intrinsics.areEqual(this.version, speedingConfiguration.version);
    }

    public final List<SpeedRangeAndSeverityList> getSpeedRangeAndSeverityList() {
        return this.speedRangeAndSeverityList;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.version.hashCode() + (this.speedRangeAndSeverityList.hashCode() * 31);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("SpeedingConfiguration(speedRangeAndSeverityList=", ", version=", this.version, CrashDetailKeys.CLOSED_PARENTHESIS, this.speedRangeAndSeverityList);
    }
}
