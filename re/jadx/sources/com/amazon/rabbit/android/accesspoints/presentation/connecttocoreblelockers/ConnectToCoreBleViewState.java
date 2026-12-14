package com.amazon.rabbit.android.accesspoints.presentation.connecttocoreblelockers;

import com.amazon.rabbit.android.accesspoints.data.coreblelockers.CoreBleConnectionStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleViewState;", "", "<init>", "()V", "Idle", "Render", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleViewState$Idle;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleViewState$Render;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConnectToCoreBleViewState {

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleViewState$Idle;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleViewState;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ConnectToCoreBleViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectToCoreBleInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleViewState$Render;", "Lcom/amazon/rabbit/android/accesspoints/presentation/connecttocoreblelockers/ConnectToCoreBleViewState;", "status", "Lcom/amazon/rabbit/android/accesspoints/data/coreblelockers/CoreBleConnectionStatus;", "lockerName", "", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/coreblelockers/CoreBleConnectionStatus;Ljava/lang/String;)V", "getStatus", "()Lcom/amazon/rabbit/android/accesspoints/data/coreblelockers/CoreBleConnectionStatus;", "getLockerName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Render extends ConnectToCoreBleViewState {
        private final String lockerName;
        private final CoreBleConnectionStatus status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Render(CoreBleConnectionStatus status, String lockerName) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(lockerName, "lockerName");
            this.status = status;
            this.lockerName = lockerName;
        }

        public static /* synthetic */ Render copy$default(Render render, CoreBleConnectionStatus coreBleConnectionStatus, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                coreBleConnectionStatus = render.status;
            }
            if ((i2 & 2) != 0) {
                str = render.lockerName;
            }
            return render.copy(coreBleConnectionStatus, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CoreBleConnectionStatus getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLockerName() {
            return this.lockerName;
        }

        public final Render copy(CoreBleConnectionStatus status, String lockerName) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(lockerName, "lockerName");
            return new Render(status, lockerName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Render)) {
                return false;
            }
            Render render = (Render) other;
            return this.status == render.status && Intrinsics.areEqual(this.lockerName, render.lockerName);
        }

        public final String getLockerName() {
            return this.lockerName;
        }

        public final CoreBleConnectionStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.lockerName.hashCode() + (this.status.hashCode() * 31);
        }

        public String toString() {
            return "Render(status=" + this.status + ", lockerName=" + this.lockerName + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ConnectToCoreBleViewState() {
    }

    public /* synthetic */ ConnectToCoreBleViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
