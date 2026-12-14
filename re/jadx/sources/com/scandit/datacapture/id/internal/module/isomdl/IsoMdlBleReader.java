package com.scandit.datacapture.id.internal.module.isomdl;

import android.os.Handler;
import androidx.annotation.WorkerThread;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxSdkWrapperImpl;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.google.firebase.messaging.MessagingAnalytics$$ExternalSyntheticLambda0;
import com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleError;
import com.scandit.datacapture.id.internal.module.iso_mdl.NativeIsoMdlBleListener;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: IsoMdlBleReader.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class IsoMdlBleReader {
    public static final Companion Companion = new Companion(0);
    public final Handler handler;
    public final NativeIsoMdlBleListener listener;
    public int mtu;
    public ByteArrayOutputStream pendingWrite;
    public final ArrayBlockingQueue<WriteResult> writeResults;

    /* JADX INFO: compiled from: IsoMdlBleReader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$BluetoothDisabledException;", "Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$ConnectionException;", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class BluetoothDisabledException extends ConnectionException {
        public BluetoothDisabledException() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: IsoMdlBleReader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$Companion;", "", "<init>", "()V", "Descriptors", "MDocReaderServiceCharacteristics", "MDocServiceCharacteristics", CitiboxSdkWrapperImpl.TIMEOUT_REASON, "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: IsoMdlBleReader.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$Companion$Descriptors;", "", "()V", "cccd", "Ljava/util/UUID;", "getCccd", "()Ljava/util/UUID;", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Descriptors {
            public static final Descriptors INSTANCE = new Descriptors();
            private static final UUID cccd = IsoMdlBleBackendKt.asUuid("00002902-0000-1000-8000-00805F9B34FB");

            private Descriptors() {
            }

            public static UUID getCccd() {
                return cccd;
            }
        }

        /* JADX INFO: compiled from: IsoMdlBleReader.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$Companion$MDocReaderServiceCharacteristics;", "", "()V", "client2Server", "Ljava/util/UUID;", "getClient2Server", "()Ljava/util/UUID;", "ident", "getIdent", "server2Client", "getServer2Client", "state", "getState", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class MDocReaderServiceCharacteristics {
            public static final MDocReaderServiceCharacteristics INSTANCE = new MDocReaderServiceCharacteristics();
            private static final UUID state = IsoMdlBleBackendKt.asUuid("00000005-A123-48CE-896B-4C76973373E6");
            private static final UUID client2Server = IsoMdlBleBackendKt.asUuid("00000006-A123-48CE-896B-4C76973373E6");
            private static final UUID server2Client = IsoMdlBleBackendKt.asUuid("00000007-A123-48CE-896B-4C76973373E6");
            private static final UUID ident = IsoMdlBleBackendKt.asUuid("00000008-A123-48CE-896B-4C76973373E6");

            private MDocReaderServiceCharacteristics() {
            }

            public static UUID getClient2Server() {
                return client2Server;
            }

            public static UUID getIdent() {
                return ident;
            }

            public static UUID getServer2Client() {
                return server2Client;
            }

            public static UUID getState() {
                return state;
            }
        }

        /* JADX INFO: compiled from: IsoMdlBleReader.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$Companion$MDocServiceCharacteristics;", "", "()V", "client2Server", "Ljava/util/UUID;", "getClient2Server", "()Ljava/util/UUID;", "server2Client", "getServer2Client", "state", "getState", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class MDocServiceCharacteristics {
            public static final MDocServiceCharacteristics INSTANCE = new MDocServiceCharacteristics();
            private static final UUID state = IsoMdlBleBackendKt.asUuid("00000001-A123-48CE-896B-4C76973373E6");
            private static final UUID client2Server = IsoMdlBleBackendKt.asUuid("00000002-A123-48CE-896B-4C76973373E6");
            private static final UUID server2Client = IsoMdlBleBackendKt.asUuid("00000003-A123-48CE-896B-4C76973373E6");

            private MDocServiceCharacteristics() {
            }

            public static UUID getClient2Server() {
                return client2Server;
            }

            public static UUID getServer2Client() {
                return server2Client;
            }

            public static UUID getState() {
                return state;
            }
        }

        /* JADX INFO: compiled from: IsoMdlBleReader.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$Companion$Timeout;", "", "()V", "AMOUNT", "", "UNIT", "Ljava/util/concurrent/TimeUnit;", "getUNIT", "()Ljava/util/concurrent/TimeUnit;", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Timeout {
            public static final long AMOUNT = 5;
            public static final Timeout INSTANCE = new Timeout();
            private static final TimeUnit UNIT = TimeUnit.SECONDS;

            private Timeout() {
            }

            public static TimeUnit getUNIT() {
                return UNIT;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: IsoMdlBleReader.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0014\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$ConnectionException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static class ConnectionException extends Exception {
        public ConnectionException() {
            this(0);
        }

        public /* synthetic */ ConnectionException(int i2) {
            this("");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectionException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: IsoMdlBleReader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$ConnectionTimeoutException;", "Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$ConnectionException;", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ConnectionTimeoutException extends ConnectionException {
        public ConnectionTimeoutException() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: IsoMdlBleReader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$DisconnectedException;", "Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$ConnectionException;", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DisconnectedException extends ConnectionException {
        public DisconnectedException() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: IsoMdlBleReader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b4\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$WriteResult;", "", "()V", "Failure", CommunicationMetricFailedReason.SUCCESS, "Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$WriteResult$Failure;", "Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$WriteResult$Success;", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class WriteResult {

        /* JADX INFO: compiled from: IsoMdlBleReader.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$WriteResult$Failure;", "Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$WriteResult;", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Failure extends WriteResult {
            public static final Failure INSTANCE = new Failure();

            private Failure() {
                super(0);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Failure);
            }

            public final int hashCode() {
                return -339113341;
            }

            public final String toString() {
                return "Failure";
            }
        }

        /* JADX INFO: compiled from: IsoMdlBleReader.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$WriteResult$Success;", "Lcom/scandit/datacapture/id/internal/module/isomdl/IsoMdlBleReader$WriteResult;", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Success extends WriteResult {
            public static final Success INSTANCE = new Success();

            private Success() {
                super(0);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Success);
            }

            public final int hashCode() {
                return -1119708932;
            }

            public final String toString() {
                return CommunicationMetricFailedReason.SUCCESS;
            }
        }

        private WriteResult() {
        }

        public /* synthetic */ WriteResult(int i2) {
            this();
        }
    }

    public IsoMdlBleReader(Handler handler, NativeIsoMdlBleListener listener) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.handler = handler;
        this.listener = listener;
        this.mtu = 23;
        this.writeResults = new ArrayBlockingQueue<>(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onIncomingChunk$lambda$4(IsoMdlBleReader this$0, byte[] value) throws IOException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(value, "$value");
        NativeIsoMdlBleListener nativeIsoMdlBleListener = this$0.listener;
        IsoMdlBleBackendKt.logJourneyStep(nativeIsoMdlBleListener, "receive_chunk", (Pair<String, ? extends Object>) TuplesKt.to(MetricsConfigurationConstants.SIZE_KEY, Integer.valueOf(value.length)));
        if (value.length == 0) {
            return;
        }
        byte b2 = value[0];
        byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(value, 1, value.length);
        if (this$0.pendingWrite == null) {
            this$0.pendingWrite = new ByteArrayOutputStream();
        }
        ByteArrayOutputStream byteArrayOutputStream = this$0.pendingWrite;
        Intrinsics.checkNotNull(byteArrayOutputStream);
        byteArrayOutputStream.write(bArrCopyOfRange);
        if (b2 == 0) {
            ByteArrayOutputStream byteArrayOutputStream2 = this$0.pendingWrite;
            Intrinsics.checkNotNull(byteArrayOutputStream2);
            nativeIsoMdlBleListener.onDataReceived(byteArrayOutputStream2.toByteArray());
            this$0.pendingWrite = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessage$lambda$2(IsoMdlBleReader this$0, byte[] data) throws InterruptedException {
        List<byte[]> listEmptyList;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "$data");
        this$0.getClass();
        NativeIsoMdlBleListener nativeIsoMdlBleListener = this$0.listener;
        if (data.length == 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            int i2 = this$0.mtu - 6;
            int iM = MessagingAnalytics$$ExternalSyntheticLambda0.m(data.length, i2, 1, i2);
            List listChunked = CollectionsKt___CollectionsKt.chunked(ArraysKt___ArraysJvmKt.asList(data), i2);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
            int i3 = 0;
            for (Object obj : listChunked) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(ArraysKt___ArraysJvmKt.plus(new byte[]{(i3 == iM + (-1) ? (byte) 1 : (byte) 0) ^ 1}, CollectionsKt___CollectionsKt.toByteArray((List) obj)));
                i3 = i4;
            }
            listEmptyList = arrayList;
        }
        for (byte[] bArr : listEmptyList) {
            IsoMdlBleBackendKt.logJourneyStep(nativeIsoMdlBleListener, "send_chunk", (Pair<String, ? extends Object>) TuplesKt.to(MetricsConfigurationConstants.SIZE_KEY, Integer.valueOf(bArr.length)));
            if (!this$0.sendChunk(bArr)) {
                NativeIsoMdlBleError nativeIsoMdlBleError = NativeIsoMdlBleError.WRITE_FAILED;
                IsoMdlBleBackendKt.logError(nativeIsoMdlBleListener, nativeIsoMdlBleError, "sendChunk failed");
                nativeIsoMdlBleListener.onError(nativeIsoMdlBleError);
                return;
            }
            ArrayBlockingQueue<WriteResult> arrayBlockingQueue = this$0.writeResults;
            Companion.Timeout.INSTANCE.getClass();
            WriteResult writeResultPoll = arrayBlockingQueue.poll(5L, Companion.Timeout.getUNIT());
            if (writeResultPoll == null || (writeResultPoll instanceof WriteResult.Failure)) {
                NativeIsoMdlBleError nativeIsoMdlBleError2 = NativeIsoMdlBleError.WRITE_FAILED;
                IsoMdlBleBackendKt.logError(nativeIsoMdlBleListener, nativeIsoMdlBleError2, "Write result polling failed");
                nativeIsoMdlBleListener.onError(nativeIsoMdlBleError2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(IsoMdlBleReader this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.connect();
            this$0.listener.onConnected();
        } catch (ConnectionException e2) {
            SdcLog.INSTANCE.getClass();
            SdcLog.d("Connection failed: " + e2);
            this$0.disconnect();
            NativeIsoMdlBleListener nativeIsoMdlBleListener = this$0.listener;
            NativeIsoMdlBleError nativeIsoMdlBleError = NativeIsoMdlBleError.CONNECTION_FAILED;
            IsoMdlBleBackendKt.logError(nativeIsoMdlBleListener, nativeIsoMdlBleError, e2.toString());
            nativeIsoMdlBleListener.onError(nativeIsoMdlBleError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$5(IsoMdlBleReader this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.disconnect();
        this$0.listener.onDisconnected();
    }

    @WorkerThread
    public abstract void connect();

    @WorkerThread
    public abstract void disconnect();

    @WorkerThread
    public abstract boolean sendChunk(byte[] bArr);

    public final void setMtu(int i2) {
        this.mtu = RangesKt___RangesKt.coerceAtMost(i2, 517);
        if (i2 > 517) {
            SdcLog sdcLog = SdcLog.INSTANCE;
            String message = "Requested MTU (" + this.mtu + ") exceeds maximum allowed size (517). Using 517 instead.";
            sdcLog.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }
}
