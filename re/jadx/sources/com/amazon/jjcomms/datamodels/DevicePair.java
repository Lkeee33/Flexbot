package com.amazon.jjcomms.datamodels;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Devices.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DevicePair;", "", "server", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "client", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "<init>", "(Lcom/amazon/jjcomms/datamodels/DeviceType$Server;Lcom/amazon/jjcomms/datamodels/DeviceType$Client;)V", "getServer", "()Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "getClient", "()Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "toString", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DevicePair {
    private final DeviceType.Client client;
    private final DeviceType.Server server;

    public DevicePair(DeviceType.Server server, DeviceType.Client client) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(client, "client");
        this.server = server;
        this.client = client;
    }

    public static /* synthetic */ DevicePair copy$default(DevicePair devicePair, DeviceType.Server server, DeviceType.Client client, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            server = devicePair.server;
        }
        if ((i2 & 2) != 0) {
            client = devicePair.client;
        }
        return devicePair.copy(server, client);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeviceType.Server getServer() {
        return this.server;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceType.Client getClient() {
        return this.client;
    }

    public final DevicePair copy(DeviceType.Server server, DeviceType.Client client) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(client, "client");
        return new DevicePair(server, client);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevicePair)) {
            return false;
        }
        DevicePair devicePair = (DevicePair) other;
        return Intrinsics.areEqual(this.server, devicePair.server) && Intrinsics.areEqual(this.client, devicePair.client);
    }

    public final DeviceType.Client getClient() {
        return this.client;
    }

    public final DeviceType.Server getServer() {
        return this.server;
    }

    public int hashCode() {
        return this.client.hashCode() + (this.server.hashCode() * 31);
    }

    public String toString() {
        return Exif$$ExternalSyntheticOutline0.m(this.server.getName(), "<->", this.client.getName());
    }
}
