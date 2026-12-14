package com.amazon.rabbit.android.accessinformation.accessdialog.adapter;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessAdapter.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/adapter/UnlockClickInfo;", "", "RegularClick", "PendingClick", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/adapter/UnlockClickInfo$PendingClick;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/adapter/UnlockClickInfo$RegularClick;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnlockClickInfo {

    /* JADX INFO: compiled from: AccessAdapter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/adapter/UnlockClickInfo$PendingClick;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/adapter/UnlockClickInfo;", "buildingKey", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "consumed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getBuildingKey", "()Ljava/lang/String;", "getAccessPointId", "getConsumed", "()Z", "setConsumed", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PendingClick implements UnlockClickInfo {
        public static final int $stable = 8;
        private final String accessPointId;
        private final String buildingKey;
        private volatile boolean consumed;

        public PendingClick(String buildingKey, String accessPointId, boolean z2) {
            Intrinsics.checkNotNullParameter(buildingKey, "buildingKey");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            this.buildingKey = buildingKey;
            this.accessPointId = accessPointId;
            this.consumed = z2;
        }

        public /* synthetic */ PendingClick(String str, String str2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? false : z2);
        }

        public static /* synthetic */ PendingClick copy$default(PendingClick pendingClick, String str, String str2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pendingClick.buildingKey;
            }
            if ((i2 & 2) != 0) {
                str2 = pendingClick.accessPointId;
            }
            if ((i2 & 4) != 0) {
                z2 = pendingClick.consumed;
            }
            return pendingClick.copy(str, str2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBuildingKey() {
            return this.buildingKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessPointId() {
            return this.accessPointId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getConsumed() {
            return this.consumed;
        }

        public final PendingClick copy(String buildingKey, String accessPointId, boolean consumed) {
            Intrinsics.checkNotNullParameter(buildingKey, "buildingKey");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            return new PendingClick(buildingKey, accessPointId, consumed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingClick)) {
                return false;
            }
            PendingClick pendingClick = (PendingClick) other;
            return Intrinsics.areEqual(this.buildingKey, pendingClick.buildingKey) && Intrinsics.areEqual(this.accessPointId, pendingClick.accessPointId) && this.consumed == pendingClick.consumed;
        }

        public final String getAccessPointId() {
            return this.accessPointId;
        }

        public final String getBuildingKey() {
            return this.buildingKey;
        }

        public final boolean getConsumed() {
            return this.consumed;
        }

        public int hashCode() {
            return Boolean.hashCode(this.consumed) + c$$ExternalSyntheticOutline0.m(this.buildingKey.hashCode() * 31, 31, this.accessPointId);
        }

        public final void setConsumed(boolean z2) {
            this.consumed = z2;
        }

        public String toString() {
            String str = this.buildingKey;
            String str2 = this.accessPointId;
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("PendingClick(buildingKey=", str, ", accessPointId=", str2, ", consumed="), this.consumed, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AccessAdapter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/adapter/UnlockClickInfo$RegularClick;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/adapter/UnlockClickInfo;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RegularClick implements UnlockClickInfo {
        public static final int $stable = 0;
        public static final RegularClick INSTANCE = new RegularClick();

        private RegularClick() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RegularClick);
        }

        public int hashCode() {
            return 527930061;
        }

        public String toString() {
            return "RegularClick";
        }
    }
}
