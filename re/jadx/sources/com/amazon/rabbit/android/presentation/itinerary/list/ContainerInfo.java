package com.amazon.rabbit.android.presentation.itinerary.list;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerGroup.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerInfo;", "", "id", "", "name", "color", "Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerColor;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerColor;)V", "getId", "()Ljava/lang/String;", "getName", "getColor", "()Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerColor;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContainerInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ContainerColor color;
    private final String id;
    private final String name;

    /* JADX INFO: compiled from: ContainerGroup.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerInfo$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/android/presentation/itinerary/list/ContainerInfo;", "id", "", "name", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ContainerInfo from(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new ContainerInfo(id, name, ContainerColor.INSTANCE.fromContainerName(name));
        }
    }

    public ContainerInfo(String id, String name, ContainerColor containerColor) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.color = containerColor;
    }

    public static /* synthetic */ ContainerInfo copy$default(ContainerInfo containerInfo, String str, String str2, ContainerColor containerColor, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = containerInfo.id;
        }
        if ((i2 & 2) != 0) {
            str2 = containerInfo.name;
        }
        if ((i2 & 4) != 0) {
            containerColor = containerInfo.color;
        }
        return containerInfo.copy(str, str2, containerColor);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContainerColor getColor() {
        return this.color;
    }

    public final ContainerInfo copy(String id, String name, ContainerColor color) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        return new ContainerInfo(id, name, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerInfo)) {
            return false;
        }
        ContainerInfo containerInfo = (ContainerInfo) other;
        return Intrinsics.areEqual(this.id, containerInfo.id) && Intrinsics.areEqual(this.name, containerInfo.name) && this.color == containerInfo.color;
    }

    public final ContainerColor getColor() {
        return this.color;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name);
        ContainerColor containerColor = this.color;
        return iM + (containerColor == null ? 0 : containerColor.hashCode());
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        ContainerColor containerColor = this.color;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ContainerInfo(id=", str, ", name=", str2, ", color=");
        sbM.append(containerColor);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
