package com.citibox.ble.data.datasources.device;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.citibox.ble.log.LogMessage;
import com.citibox.ble.models.ConnectionState;
import com.citibox.ble.models.Priority;
import com.citibox.ble.models.WriteType;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: DeviceResource.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 +2\u00020\u0001:\u0001+J\u0018\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J\u0018\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ:\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJN\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\r\u001a\u00020\u000e2\u001e\b\u0002\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0#\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H¦@¢\u0006\u0002\u0010$J \u0010%\u001a\u00020&2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(H¦@¢\u0006\u0002\u0010)J:\u0010*\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u001cR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006,"}, d2 = {"Lcom/citibox/ble/data/datasources/device/DeviceResource;", "", "logs", "Lkotlinx/coroutines/channels/Channel;", "Lcom/citibox/ble/log/LogMessage;", "getLogs", "()Lkotlinx/coroutines/channels/Channel;", "mtu", "", "getMtu", "()I", "connect", "", "timeout", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectionState", "Lkotlinx/coroutines/flow/Flow;", "Lcom/citibox/ble/models/ConnectionState;", "disconnect", "rawWrite", "service", "Ljava/util/UUID;", "characteristic", "data", "", "writeType", "Lcom/citibox/ble/models/WriteType;", "(Ljava/util/UUID;Ljava/util/UUID;[BLcom/citibox/ble/models/WriteType;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "(Ljava/util/UUID;Ljava/util/UUID;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readRssi", "receiveNotifications", "onSubscription", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/util/UUID;Ljava/util/UUID;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestConnectionPriority", "", ExtendedNewsfeedRow.PRIORITY, "Lcom/citibox/ble/models/Priority;", "(JLcom/citibox/ble/models/Priority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "write", "Companion", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface DeviceResource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final long DEFAULT_CONNECTION_TIMEOUT = 30000;
    public static final long DEFAULT_OPERATION_TIMEOUT = 15000;

    /* JADX INFO: compiled from: DeviceResource.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/citibox/ble/data/datasources/device/DeviceResource$Companion;", "", "()V", "DEFAULT_CONNECTION_TIMEOUT", "", "DEFAULT_OPERATION_TIMEOUT", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final long DEFAULT_CONNECTION_TIMEOUT = 30000;
        public static final long DEFAULT_OPERATION_TIMEOUT = 15000;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DeviceResource.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object connect$default(DeviceResource deviceResource, long j2, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
            }
            if ((i2 & 1) != 0) {
                j2 = 30000;
            }
            return deviceResource.connect(j2, continuation);
        }

        public static /* synthetic */ Object disconnect$default(DeviceResource deviceResource, long j2, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disconnect");
            }
            if ((i2 & 1) != 0) {
                j2 = 15000;
            }
            return deviceResource.disconnect(j2, continuation);
        }

        public static /* synthetic */ Object rawWrite$default(DeviceResource deviceResource, UUID uuid, UUID uuid2, byte[] bArr, WriteType writeType, long j2, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rawWrite");
            }
            if ((i2 & 8) != 0) {
                writeType = WriteType.WithResponse;
            }
            WriteType writeType2 = writeType;
            if ((i2 & 16) != 0) {
                j2 = 15000;
            }
            return deviceResource.rawWrite(uuid, uuid2, bArr, writeType2, j2, continuation);
        }

        public static /* synthetic */ Object read$default(DeviceResource deviceResource, UUID uuid, UUID uuid2, long j2, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: read");
            }
            if ((i2 & 4) != 0) {
                j2 = 15000;
            }
            return deviceResource.read(uuid, uuid2, j2, continuation);
        }

        public static /* synthetic */ Object readRssi$default(DeviceResource deviceResource, long j2, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readRssi");
            }
            if ((i2 & 1) != 0) {
                j2 = 15000;
            }
            return deviceResource.readRssi(j2, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static Object receiveNotifications$default(DeviceResource deviceResource, UUID uuid, UUID uuid2, long j2, Function1 function1, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: receiveNotifications");
            }
            if ((i2 & 4) != 0) {
                j2 = 15000;
            }
            long j3 = j2;
            if ((i2 & 8) != 0) {
                function1 = new AnonymousClass1(1, null);
            }
            return deviceResource.receiveNotifications(uuid, uuid2, j3, function1, continuation);
        }

        public static /* synthetic */ Object requestConnectionPriority$default(DeviceResource deviceResource, long j2, Priority priority, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestConnectionPriority");
            }
            if ((i2 & 1) != 0) {
                j2 = 15000;
            }
            return deviceResource.requestConnectionPriority(j2, priority, continuation);
        }

        public static /* synthetic */ Object write$default(DeviceResource deviceResource, UUID uuid, UUID uuid2, byte[] bArr, WriteType writeType, long j2, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
            }
            if ((i2 & 8) != 0) {
                writeType = WriteType.WithResponse;
            }
            WriteType writeType2 = writeType;
            if ((i2 & 16) != 0) {
                j2 = 15000;
            }
            return deviceResource.write(uuid, uuid2, bArr, writeType2, j2, continuation);
        }
    }

    /* JADX INFO: renamed from: com.citibox.ble.data.datasources.device.DeviceResource$receiveNotifications$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceResource.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.citibox.ble.data.datasources.device.DeviceResource$receiveNotifications$1", f = "DeviceResource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public AnonymousClass1() {
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(1, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    Object connect(long j2, Continuation<? super Unit> continuation);

    Flow<ConnectionState> connectionState();

    Object disconnect(long j2, Continuation<? super Unit> continuation);

    Channel<LogMessage> getLogs();

    int getMtu();

    Object rawWrite(UUID uuid, UUID uuid2, byte[] bArr, WriteType writeType, long j2, Continuation<? super Unit> continuation);

    Object read(UUID uuid, UUID uuid2, long j2, Continuation<? super byte[]> continuation);

    Object readRssi(long j2, Continuation<? super Integer> continuation);

    Object receiveNotifications(UUID uuid, UUID uuid2, long j2, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Flow<byte[]>> continuation);

    Object requestConnectionPriority(long j2, Priority priority, Continuation<? super Boolean> continuation);

    Object write(UUID uuid, UUID uuid2, byte[] bArr, WriteType writeType, long j2, Continuation<? super Unit> continuation);
}
