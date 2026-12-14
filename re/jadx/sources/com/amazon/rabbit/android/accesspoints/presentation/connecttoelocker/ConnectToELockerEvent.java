package com.amazon.rabbit.android.accesspoints.presentation.connecttoelocker;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToELockerInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent;", "", "<init>", "()V", "OnConnecting", "OnTroubleshoot", "PrimaryButtonClicked", "OnConnected", "Complete", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$Complete;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$OnConnected;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$OnConnecting;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$OnTroubleshoot;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$PrimaryButtonClicked;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConnectToELockerEvent {

    /* JADX INFO: compiled from: ConnectToELockerInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$Complete;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent;", "result", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResult;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResult;)V", "getResult", "()Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ConnectToELockerEvent {
        private final ConnectToELockerResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ConnectToELockerResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ConnectToELockerResult connectToELockerResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                connectToELockerResult = complete.result;
            }
            return complete.copy(connectToELockerResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConnectToELockerResult getResult() {
            return this.result;
        }

        public final Complete copy(ConnectToELockerResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ConnectToELockerResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ConnectToELockerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$OnConnected;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConnected extends ConnectToELockerEvent {
        public static final OnConnected INSTANCE = new OnConnected();

        private OnConnected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToELockerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$OnConnecting;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConnecting extends ConnectToELockerEvent {
        public static final OnConnecting INSTANCE = new OnConnecting();

        private OnConnecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToELockerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$OnTroubleshoot;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnTroubleshoot extends ConnectToELockerEvent {
        public static final OnTroubleshoot INSTANCE = new OnTroubleshoot();

        private OnTroubleshoot() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToELockerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends ConnectToELockerEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    private ConnectToELockerEvent() {
    }

    public /* synthetic */ ConnectToELockerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
