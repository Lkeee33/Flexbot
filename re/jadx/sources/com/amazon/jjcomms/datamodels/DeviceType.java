package com.amazon.jjcomms.datamodels;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Devices.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceType;", "", "name", "", "getName", "()Ljava/lang/String;", "Server", "Client", "Companion", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeviceType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Devices.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0007\bR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "connectableDevices", "", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "getConnectableDevices", "()Ljava/util/List;", "JACKJACK", "RABBIT", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client$JACKJACK;", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client$RABBIT;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Client extends DeviceType {

        /* JADX INFO: compiled from: Devices.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceType$Client$JACKJACK;", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "<init>", "()V", "connectableDevices", "", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "getConnectableDevices", "()Ljava/util/List;", "name", "", "getName", "()Ljava/lang/String;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class JACKJACK implements Client {
            public static final JACKJACK INSTANCE = new JACKJACK();
            private static final List<Server> connectableDevices = CollectionsKt__CollectionsJVMKt.listOf(Server.RABBIT.INSTANCE);
            private static final String name = "JACKJACK";

            private JACKJACK() {
            }

            @Override // com.amazon.jjcomms.datamodels.DeviceType.Client
            public List<Server> getConnectableDevices() {
                return connectableDevices;
            }

            @Override // com.amazon.jjcomms.datamodels.DeviceType
            public String getName() {
                return name;
            }
        }

        /* JADX INFO: compiled from: Devices.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceType$Client$RABBIT;", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "<init>", "()V", "connectableDevices", "", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "getConnectableDevices", "()Ljava/util/List;", "name", "", "getName", "()Ljava/lang/String;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class RABBIT implements Client {
            public static final RABBIT INSTANCE = new RABBIT();
            private static final List<Server> connectableDevices = CollectionsKt__CollectionsJVMKt.listOf(Server.FLEETEDGE.INSTANCE);
            private static final String name = "RABBIT";

            private RABBIT() {
            }

            @Override // com.amazon.jjcomms.datamodels.DeviceType.Client
            public List<Server> getConnectableDevices() {
                return connectableDevices;
            }

            @Override // com.amazon.jjcomms.datamodels.DeviceType
            public String getName() {
                return name;
            }
        }

        List<Server> getConnectableDevices();
    }

    /* JADX INFO: compiled from: Devices.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceType$Companion;", "", "<init>", "()V", "jjRabbitPair", "Lcom/amazon/jjcomms/datamodels/DevicePair;", "rabbitFEPair", "serviceUUIDs", "", "", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "heartbeatConfigs", "Lcom/amazon/jjcomms/datamodels/HeartbeatConfig;", "getServiceUUID", "devicePair", "getHeartbeatConfig", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<String, HeartbeatConfig> heartbeatConfigs;
        private static final DevicePair jjRabbitPair;
        private static final DevicePair rabbitFEPair;
        private static final Map<String, UUID> serviceUUIDs;

        static {
            DevicePair devicePair = new DevicePair(Server.RABBIT.INSTANCE, Client.JACKJACK.INSTANCE);
            jjRabbitPair = devicePair;
            DevicePair devicePair2 = new DevicePair(Server.FLEETEDGE.INSTANCE, Client.RABBIT.INSTANCE);
            rabbitFEPair = devicePair2;
            serviceUUIDs = MapsKt__MapsKt.mapOf(TuplesKt.to(devicePair.toString(), UUID.fromString("f47ac10b-58cc-4372-a567-0e02b2c3d479")), TuplesKt.to(devicePair2.toString(), UUID.fromString("88c25dcc-84c3-4214-ba08-ea9ef3ff6d53")));
            heartbeatConfigs = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(devicePair.toString(), new HeartbeatConfig(3000L, 1000L, 3)));
        }

        private Companion() {
        }

        public final HeartbeatConfig getHeartbeatConfig(DevicePair devicePair) {
            Intrinsics.checkNotNullParameter(devicePair, "devicePair");
            return heartbeatConfigs.get(devicePair.toString());
        }

        public final UUID getServiceUUID(DevicePair devicePair) {
            Intrinsics.checkNotNullParameter(devicePair, "devicePair");
            Object value = MapsKt__MapsKt.getValue(serviceUUIDs, devicePair.toString());
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (UUID) value;
        }
    }

    /* JADX INFO: compiled from: Devices.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0007\bR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "acceptableDevices", "", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "getAcceptableDevices", "()Ljava/util/List;", "RABBIT", "FLEETEDGE", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server$FLEETEDGE;", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server$RABBIT;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Server extends DeviceType {

        /* JADX INFO: compiled from: Devices.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceType$Server$FLEETEDGE;", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "<init>", "()V", "acceptableDevices", "", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "getAcceptableDevices", "()Ljava/util/List;", "name", "", "getName", "()Ljava/lang/String;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class FLEETEDGE implements Server {
            public static final FLEETEDGE INSTANCE = new FLEETEDGE();
            private static final List<Client> acceptableDevices = CollectionsKt__CollectionsJVMKt.listOf(Client.RABBIT.INSTANCE);
            private static final String name = "FLEETEDGE";

            private FLEETEDGE() {
            }

            @Override // com.amazon.jjcomms.datamodels.DeviceType.Server
            public List<Client> getAcceptableDevices() {
                return acceptableDevices;
            }

            @Override // com.amazon.jjcomms.datamodels.DeviceType
            public String getName() {
                return name;
            }
        }

        /* JADX INFO: compiled from: Devices.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/jjcomms/datamodels/DeviceType$Server$RABBIT;", "Lcom/amazon/jjcomms/datamodels/DeviceType$Server;", "<init>", "()V", "acceptableDevices", "", "Lcom/amazon/jjcomms/datamodels/DeviceType$Client;", "getAcceptableDevices", "()Ljava/util/List;", "name", "", "getName", "()Ljava/lang/String;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class RABBIT implements Server {
            public static final RABBIT INSTANCE = new RABBIT();
            private static final List<Client> acceptableDevices = CollectionsKt__CollectionsJVMKt.listOf(Client.JACKJACK.INSTANCE);
            private static final String name = "RABBIT";

            private RABBIT() {
            }

            @Override // com.amazon.jjcomms.datamodels.DeviceType.Server
            public List<Client> getAcceptableDevices() {
                return acceptableDevices;
            }

            @Override // com.amazon.jjcomms.datamodels.DeviceType
            public String getName() {
                return name;
            }
        }

        List<Client> getAcceptableDevices();
    }

    String getName();
}
