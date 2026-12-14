package com.amazon.lux.api.model.gate;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GateConditions.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/lux/api/model/gate/GateConditions;", "", "sessionTypes", "", "", "events", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getSessionTypes", "()Ljava/util/List;", "getEvents", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GateConditions {
    private final List<String> events;
    private final List<String> sessionTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public GateConditions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public GateConditions(List<String> sessionTypes, List<String> events) {
        Intrinsics.checkNotNullParameter(sessionTypes, "sessionTypes");
        Intrinsics.checkNotNullParameter(events, "events");
        this.sessionTypes = sessionTypes;
        this.events = events;
    }

    public /* synthetic */ GateConditions(List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GateConditions copy$default(GateConditions gateConditions, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gateConditions.sessionTypes;
        }
        if ((i2 & 2) != 0) {
            list2 = gateConditions.events;
        }
        return gateConditions.copy(list, list2);
    }

    public final List<String> component1() {
        return this.sessionTypes;
    }

    public final List<String> component2() {
        return this.events;
    }

    public final GateConditions copy(List<String> sessionTypes, List<String> events) {
        Intrinsics.checkNotNullParameter(sessionTypes, "sessionTypes");
        Intrinsics.checkNotNullParameter(events, "events");
        return new GateConditions(sessionTypes, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GateConditions)) {
            return false;
        }
        GateConditions gateConditions = (GateConditions) other;
        return Intrinsics.areEqual(this.sessionTypes, gateConditions.sessionTypes) && Intrinsics.areEqual(this.events, gateConditions.events);
    }

    public final List<String> getEvents() {
        return this.events;
    }

    public final List<String> getSessionTypes() {
        return this.sessionTypes;
    }

    public int hashCode() {
        return this.events.hashCode() + (this.sessionTypes.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("GateConditions(sessionTypes=", ", events=", CrashDetailKeys.CLOSED_PARENTHESIS, this.sessionTypes, this.events);
    }
}
