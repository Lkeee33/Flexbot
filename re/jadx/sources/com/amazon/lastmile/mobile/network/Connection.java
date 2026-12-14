package com.amazon.lastmile.mobile.network;

import a.F$$ExternalSyntheticOutline2;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.lastmile.mobile.network.io.Sink;
import com.amazon.lastmile.mobile.network.io.Source;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: Connection.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0017J8\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH¦@¢\u0006\u0002\u0010\u0012J2\u0010\u0013\u001a\u00020\u00142\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH¦@¢\u0006\u0002\u0010\u0012R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Connection;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "maximumTransmissionUnit", "Lkotlinx/coroutines/flow/StateFlow;", "", "getMaximumTransmissionUnit", "()Lkotlinx/coroutines/flow/StateFlow;", "status", "Lcom/amazon/lastmile/mobile/network/Connection$ConnectionStatus;", "getStatus", "readPacket", ExifInterface.GPS_DIRECTION_TRUE, "read", "Lkotlin/Function2;", "Lcom/amazon/lastmile/mobile/network/io/Source;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writePacket", "", "write", "Lcom/amazon/lastmile/mobile/network/io/Sink;", "ConnectionStatus", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Connection extends AutoCloseable {

    /* JADX INFO: compiled from: Connection.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Connection$ConnectionStatus;", "", "Connected", "Disconnected", "Lcom/amazon/lastmile/mobile/network/Connection$ConnectionStatus$Connected;", "Lcom/amazon/lastmile/mobile/network/Connection$ConnectionStatus$Disconnected;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ConnectionStatus {

        /* JADX INFO: compiled from: Connection.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Connection$ConnectionStatus$Connected;", "Lcom/amazon/lastmile/mobile/network/Connection$ConnectionStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Connected implements ConnectionStatus {
            public static final Connected INSTANCE = new Connected();

            private Connected() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Connected);
            }

            public int hashCode() {
                return -1183527883;
            }

            public String toString() {
                return "Connected";
            }
        }

        /* JADX INFO: compiled from: Connection.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Connection$ConnectionStatus$Disconnected;", "Lcom/amazon/lastmile/mobile/network/Connection$ConnectionStatus;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Disconnected implements ConnectionStatus {
            private final Throwable error;

            /* JADX WARN: Multi-variable type inference failed */
            public Disconnected() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public Disconnected(Throwable th) {
                this.error = th;
            }

            public /* synthetic */ Disconnected(Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : th);
            }

            public static /* synthetic */ Disconnected copy$default(Disconnected disconnected, Throwable th, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    th = disconnected.error;
                }
                return disconnected.copy(th);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Throwable getError() {
                return this.error;
            }

            public final Disconnected copy(Throwable error) {
                return new Disconnected(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Disconnected) && Intrinsics.areEqual(this.error, ((Disconnected) other).error);
            }

            public final Throwable getError() {
                return this.error;
            }

            public int hashCode() {
                Throwable th = this.error;
                if (th == null) {
                    return 0;
                }
                return th.hashCode();
            }

            public String toString() {
                return F$$ExternalSyntheticOutline2.m("Disconnected(error=", this.error, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }
    }

    StateFlow<Integer> getMaximumTransmissionUnit();

    StateFlow<ConnectionStatus> getStatus();

    <T> Object readPacket(Function2<? super Source, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation);

    Object writePacket(Function2<? super Sink, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation);
}
