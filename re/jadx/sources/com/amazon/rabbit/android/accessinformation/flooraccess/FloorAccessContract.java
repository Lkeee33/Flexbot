package com.amazon.rabbit.android.accessinformation.flooraccess;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.accessdialog.AccessPointUnlockInfo;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessConfig;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloorAccessContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessContract;", "", "accessPointUnlockInfo", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessPointUnlockInfo;", "amazonAccessConfig", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;", "buildingKey", "", "primaryStopKey", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessPointUnlockInfo;Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;Ljava/lang/String;Ljava/lang/String;)V", "getAccessPointUnlockInfo", "()Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessPointUnlockInfo;", "getAmazonAccessConfig", "()Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;", "getBuildingKey", "()Ljava/lang/String;", "getPrimaryStopKey", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FloorAccessContract {
    public static final int $stable = 8;
    private final AccessPointUnlockInfo accessPointUnlockInfo;
    private final AmazonAccessConfig amazonAccessConfig;
    private final String buildingKey;
    private final String primaryStopKey;

    public FloorAccessContract(AccessPointUnlockInfo accessPointUnlockInfo, AmazonAccessConfig amazonAccessConfig, String buildingKey, String primaryStopKey) {
        Intrinsics.checkNotNullParameter(accessPointUnlockInfo, "accessPointUnlockInfo");
        Intrinsics.checkNotNullParameter(amazonAccessConfig, "amazonAccessConfig");
        Intrinsics.checkNotNullParameter(buildingKey, "buildingKey");
        Intrinsics.checkNotNullParameter(primaryStopKey, "primaryStopKey");
        this.accessPointUnlockInfo = accessPointUnlockInfo;
        this.amazonAccessConfig = amazonAccessConfig;
        this.buildingKey = buildingKey;
        this.primaryStopKey = primaryStopKey;
    }

    public static /* synthetic */ FloorAccessContract copy$default(FloorAccessContract floorAccessContract, AccessPointUnlockInfo accessPointUnlockInfo, AmazonAccessConfig amazonAccessConfig, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            accessPointUnlockInfo = floorAccessContract.accessPointUnlockInfo;
        }
        if ((i2 & 2) != 0) {
            amazonAccessConfig = floorAccessContract.amazonAccessConfig;
        }
        if ((i2 & 4) != 0) {
            str = floorAccessContract.buildingKey;
        }
        if ((i2 & 8) != 0) {
            str2 = floorAccessContract.primaryStopKey;
        }
        return floorAccessContract.copy(accessPointUnlockInfo, amazonAccessConfig, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccessPointUnlockInfo getAccessPointUnlockInfo() {
        return this.accessPointUnlockInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AmazonAccessConfig getAmazonAccessConfig() {
        return this.amazonAccessConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBuildingKey() {
        return this.buildingKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryStopKey() {
        return this.primaryStopKey;
    }

    public final FloorAccessContract copy(AccessPointUnlockInfo accessPointUnlockInfo, AmazonAccessConfig amazonAccessConfig, String buildingKey, String primaryStopKey) {
        Intrinsics.checkNotNullParameter(accessPointUnlockInfo, "accessPointUnlockInfo");
        Intrinsics.checkNotNullParameter(amazonAccessConfig, "amazonAccessConfig");
        Intrinsics.checkNotNullParameter(buildingKey, "buildingKey");
        Intrinsics.checkNotNullParameter(primaryStopKey, "primaryStopKey");
        return new FloorAccessContract(accessPointUnlockInfo, amazonAccessConfig, buildingKey, primaryStopKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloorAccessContract)) {
            return false;
        }
        FloorAccessContract floorAccessContract = (FloorAccessContract) other;
        return Intrinsics.areEqual(this.accessPointUnlockInfo, floorAccessContract.accessPointUnlockInfo) && Intrinsics.areEqual(this.amazonAccessConfig, floorAccessContract.amazonAccessConfig) && Intrinsics.areEqual(this.buildingKey, floorAccessContract.buildingKey) && Intrinsics.areEqual(this.primaryStopKey, floorAccessContract.primaryStopKey);
    }

    public final AccessPointUnlockInfo getAccessPointUnlockInfo() {
        return this.accessPointUnlockInfo;
    }

    public final AmazonAccessConfig getAmazonAccessConfig() {
        return this.amazonAccessConfig;
    }

    public final String getBuildingKey() {
        return this.buildingKey;
    }

    public final String getPrimaryStopKey() {
        return this.primaryStopKey;
    }

    public int hashCode() {
        return this.primaryStopKey.hashCode() + c$$ExternalSyntheticOutline0.m((this.amazonAccessConfig.hashCode() + (this.accessPointUnlockInfo.hashCode() * 31)) * 31, 31, this.buildingKey);
    }

    public String toString() {
        AccessPointUnlockInfo accessPointUnlockInfo = this.accessPointUnlockInfo;
        AmazonAccessConfig amazonAccessConfig = this.amazonAccessConfig;
        String str = this.buildingKey;
        String str2 = this.primaryStopKey;
        StringBuilder sb = new StringBuilder("FloorAccessContract(accessPointUnlockInfo=");
        sb.append(accessPointUnlockInfo);
        sb.append(", amazonAccessConfig=");
        sb.append(amazonAccessConfig);
        sb.append(", buildingKey=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", primaryStopKey=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
