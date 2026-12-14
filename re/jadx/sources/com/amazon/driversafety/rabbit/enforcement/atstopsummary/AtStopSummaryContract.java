package com.amazon.driversafety.rabbit.enforcement.atstopsummary;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.driversafety.safetyenforcement.enforcement.DriverSafetyEnforcementType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtStopSummaryBuilder.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryContract;", "", "enforcementCells", "", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementType;", "listener", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryListener;", "uuid", "", "<init>", "(Ljava/util/List;Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryListener;Ljava/lang/String;)V", "getEnforcementCells", "()Ljava/util/List;", "getListener", "()Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryListener;", "getUuid", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AtStopSummaryContract {
    private final List<DriverSafetyEnforcementType> enforcementCells;
    private final AtStopSummaryListener listener;
    private final String uuid;

    /* JADX WARN: Multi-variable type inference failed */
    public AtStopSummaryContract(List<? extends DriverSafetyEnforcementType> enforcementCells, AtStopSummaryListener listener, String uuid) {
        Intrinsics.checkNotNullParameter(enforcementCells, "enforcementCells");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.enforcementCells = enforcementCells;
        this.listener = listener;
        this.uuid = uuid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AtStopSummaryContract copy$default(AtStopSummaryContract atStopSummaryContract, List list, AtStopSummaryListener atStopSummaryListener, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = atStopSummaryContract.enforcementCells;
        }
        if ((i2 & 2) != 0) {
            atStopSummaryListener = atStopSummaryContract.listener;
        }
        if ((i2 & 4) != 0) {
            str = atStopSummaryContract.uuid;
        }
        return atStopSummaryContract.copy(list, atStopSummaryListener, str);
    }

    public final List<DriverSafetyEnforcementType> component1() {
        return this.enforcementCells;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AtStopSummaryListener getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public final AtStopSummaryContract copy(List<? extends DriverSafetyEnforcementType> enforcementCells, AtStopSummaryListener listener, String uuid) {
        Intrinsics.checkNotNullParameter(enforcementCells, "enforcementCells");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new AtStopSummaryContract(enforcementCells, listener, uuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AtStopSummaryContract)) {
            return false;
        }
        AtStopSummaryContract atStopSummaryContract = (AtStopSummaryContract) other;
        return Intrinsics.areEqual(this.enforcementCells, atStopSummaryContract.enforcementCells) && Intrinsics.areEqual(this.listener, atStopSummaryContract.listener) && Intrinsics.areEqual(this.uuid, atStopSummaryContract.uuid);
    }

    public final List<DriverSafetyEnforcementType> getEnforcementCells() {
        return this.enforcementCells;
    }

    public final AtStopSummaryListener getListener() {
        return this.listener;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.uuid.hashCode() + ((this.listener.hashCode() + (this.enforcementCells.hashCode() * 31)) * 31);
    }

    public String toString() {
        List<DriverSafetyEnforcementType> list = this.enforcementCells;
        AtStopSummaryListener atStopSummaryListener = this.listener;
        String str = this.uuid;
        StringBuilder sb = new StringBuilder("AtStopSummaryContract(enforcementCells=");
        sb.append(list);
        sb.append(", listener=");
        sb.append(atStopSummaryListener);
        sb.append(", uuid=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
