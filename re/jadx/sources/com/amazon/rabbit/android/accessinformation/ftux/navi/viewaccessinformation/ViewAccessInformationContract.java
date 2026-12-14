package com.amazon.rabbit.android.accessinformation.ftux.navi.viewaccessinformation;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAccessInformationContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/ftux/navi/viewaccessinformation/ViewAccessInformationContract;", "", "stopId", "", "substopKeys", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getStopId", "()Ljava/lang/String;", "getSubstopKeys", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewAccessInformationContract {
    public static final int $stable = 8;
    private final String stopId;
    private final List<String> substopKeys;

    public ViewAccessInformationContract(String stopId, List<String> substopKeys) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        this.stopId = stopId;
        this.substopKeys = substopKeys;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ViewAccessInformationContract copy$default(ViewAccessInformationContract viewAccessInformationContract, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = viewAccessInformationContract.stopId;
        }
        if ((i2 & 2) != 0) {
            list = viewAccessInformationContract.substopKeys;
        }
        return viewAccessInformationContract.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component2() {
        return this.substopKeys;
    }

    public final ViewAccessInformationContract copy(String stopId, List<String> substopKeys) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        return new ViewAccessInformationContract(stopId, substopKeys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewAccessInformationContract)) {
            return false;
        }
        ViewAccessInformationContract viewAccessInformationContract = (ViewAccessInformationContract) other;
        return Intrinsics.areEqual(this.stopId, viewAccessInformationContract.stopId) && Intrinsics.areEqual(this.substopKeys, viewAccessInformationContract.substopKeys);
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getSubstopKeys() {
        return this.substopKeys;
    }

    public int hashCode() {
        return this.substopKeys.hashCode() + (this.stopId.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("ViewAccessInformationContract(stopId=", this.stopId, ", substopKeys=", CrashDetailKeys.CLOSED_PARENTHESIS, this.substopKeys);
    }
}
