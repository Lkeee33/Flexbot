package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Parcel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ParcelServices;", "", "location", "Lcom/amazon/rabbit/lasthundredyards/models/ServiceLocation;", "services", "", "Lcom/amazon/rabbit/lasthundredyards/models/Service;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/ServiceLocation;Ljava/util/List;)V", "getLocation", "()Lcom/amazon/rabbit/lasthundredyards/models/ServiceLocation;", "getServices", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ParcelServices {
    private final ServiceLocation location;
    private final List<Service> services;

    public ParcelServices(ServiceLocation serviceLocation, List<Service> services) {
        Intrinsics.checkNotNullParameter(services, "services");
        this.location = serviceLocation;
        this.services = services;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParcelServices copy$default(ParcelServices parcelServices, ServiceLocation serviceLocation, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            serviceLocation = parcelServices.location;
        }
        if ((i2 & 2) != 0) {
            list = parcelServices.services;
        }
        return parcelServices.copy(serviceLocation, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ServiceLocation getLocation() {
        return this.location;
    }

    public final List<Service> component2() {
        return this.services;
    }

    public final ParcelServices copy(ServiceLocation location, List<Service> services) {
        Intrinsics.checkNotNullParameter(services, "services");
        return new ParcelServices(location, services);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParcelServices)) {
            return false;
        }
        ParcelServices parcelServices = (ParcelServices) other;
        return this.location == parcelServices.location && Intrinsics.areEqual(this.services, parcelServices.services);
    }

    public final ServiceLocation getLocation() {
        return this.location;
    }

    public final List<Service> getServices() {
        return this.services;
    }

    public int hashCode() {
        ServiceLocation serviceLocation = this.location;
        return this.services.hashCode() + ((serviceLocation == null ? 0 : serviceLocation.hashCode()) * 31);
    }

    public String toString() {
        return "ParcelServices(location=" + this.location + ", services=" + this.services + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
