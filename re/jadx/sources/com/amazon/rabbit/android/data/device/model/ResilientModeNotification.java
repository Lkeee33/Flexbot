package com.amazon.rabbit.android.data.device.model;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResilientModeNotification.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/data/device/model/ResilientModeNotification;", "", "<init>", "()V", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Lcom/amazon/rabbit/android/data/device/model/ResilientModeNotification$V1;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ResilientModeNotification {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ResilientModeNotification.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/device/model/ResilientModeNotification$V1;", "Lcom/amazon/rabbit/android/data/device/model/ResilientModeNotification;", "lse", "", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLse", "()Ljava/lang/String;", "getAction", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class V1 extends ResilientModeNotification {
        public static final int $stable = 0;
        private final String action;
        private final String lse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public V1(String lse, String action) {
            super(null);
            Intrinsics.checkNotNullParameter(lse, "lse");
            Intrinsics.checkNotNullParameter(action, "action");
            this.lse = lse;
            this.action = action;
        }

        public static /* synthetic */ V1 copy$default(V1 v1, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = v1.lse;
            }
            if ((i2 & 2) != 0) {
                str2 = v1.action;
            }
            return v1.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLse() {
            return this.lse;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        public final V1 copy(String lse, String action) {
            Intrinsics.checkNotNullParameter(lse, "lse");
            Intrinsics.checkNotNullParameter(action, "action");
            return new V1(lse, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof V1)) {
                return false;
            }
            V1 v1 = (V1) other;
            return Intrinsics.areEqual(this.lse, v1.lse) && Intrinsics.areEqual(this.action, v1.action);
        }

        public final String getAction() {
            return this.action;
        }

        public final String getLse() {
            return this.lse;
        }

        public int hashCode() {
            return this.action.hashCode() + (this.lse.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("V1(lse=", this.lse, ", action=", this.action, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ResilientModeNotification() {
    }

    public /* synthetic */ ResilientModeNotification(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
