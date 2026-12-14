package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Parcel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/Service;", "", "type", "Lcom/amazon/rabbit/lasthundredyards/models/ServiceType;", "complexityLevel", "", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ServiceType;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rabbit/lasthundredyards/models/ServiceType;", "getComplexityLevel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Service {
    private final String complexityLevel;
    private final ServiceType type;

    public Service(ServiceType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.complexityLevel = str;
    }

    public static /* synthetic */ Service copy$default(Service service, ServiceType serviceType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            serviceType = service.type;
        }
        if ((i2 & 2) != 0) {
            str = service.complexityLevel;
        }
        return service.copy(serviceType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ServiceType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComplexityLevel() {
        return this.complexityLevel;
    }

    public final Service copy(ServiceType type, String complexityLevel) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new Service(type, complexityLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Service)) {
            return false;
        }
        Service service = (Service) other;
        return this.type == service.type && Intrinsics.areEqual(this.complexityLevel, service.complexityLevel);
    }

    public final String getComplexityLevel() {
        return this.complexityLevel;
    }

    public final ServiceType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.complexityLevel;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Service(type=" + this.type + ", complexityLevel=" + this.complexityLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
