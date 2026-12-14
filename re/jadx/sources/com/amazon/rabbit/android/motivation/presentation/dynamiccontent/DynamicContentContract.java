package com.amazon.rabbit.android.motivation.presentation.dynamiccontent;

import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.data.model.MotivationalScreenType;
import com.amazon.rabbit.android.motivation.data.model.ScreenElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicContentContract.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0006HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/motivation/presentation/dynamiccontent/DynamicContentContract;", "", "screenElements", "", "Lcom/amazon/rabbit/android/motivation/data/model/ScreenElement;", "transporterFirstName", "", "backgroundColorHex", "screenType", "Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;)V", "getScreenElements", "()Ljava/util/List;", "getTransporterFirstName", "()Ljava/lang/String;", "getBackgroundColorHex", "getScreenType", "()Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DynamicContentContract {
    private final String backgroundColorHex;
    private final List<ScreenElement> screenElements;
    private final MotivationalScreenType screenType;
    private final String transporterFirstName;

    public DynamicContentContract(List<ScreenElement> screenElements, String str, String str2, MotivationalScreenType motivationalScreenType) {
        Intrinsics.checkNotNullParameter(screenElements, "screenElements");
        this.screenElements = screenElements;
        this.transporterFirstName = str;
        this.backgroundColorHex = str2;
        this.screenType = motivationalScreenType;
    }

    public /* synthetic */ DynamicContentContract(List list, String str, String str2, MotivationalScreenType motivationalScreenType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : motivationalScreenType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DynamicContentContract copy$default(DynamicContentContract dynamicContentContract, List list, String str, String str2, MotivationalScreenType motivationalScreenType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = dynamicContentContract.screenElements;
        }
        if ((i2 & 2) != 0) {
            str = dynamicContentContract.transporterFirstName;
        }
        if ((i2 & 4) != 0) {
            str2 = dynamicContentContract.backgroundColorHex;
        }
        if ((i2 & 8) != 0) {
            motivationalScreenType = dynamicContentContract.screenType;
        }
        return dynamicContentContract.copy(list, str, str2, motivationalScreenType);
    }

    public final List<ScreenElement> component1() {
        return this.screenElements;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransporterFirstName() {
        return this.transporterFirstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MotivationalScreenType getScreenType() {
        return this.screenType;
    }

    public final DynamicContentContract copy(List<ScreenElement> screenElements, String transporterFirstName, String backgroundColorHex, MotivationalScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenElements, "screenElements");
        return new DynamicContentContract(screenElements, transporterFirstName, backgroundColorHex, screenType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicContentContract)) {
            return false;
        }
        DynamicContentContract dynamicContentContract = (DynamicContentContract) other;
        return Intrinsics.areEqual(this.screenElements, dynamicContentContract.screenElements) && Intrinsics.areEqual(this.transporterFirstName, dynamicContentContract.transporterFirstName) && Intrinsics.areEqual(this.backgroundColorHex, dynamicContentContract.backgroundColorHex) && this.screenType == dynamicContentContract.screenType;
    }

    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    public final List<ScreenElement> getScreenElements() {
        return this.screenElements;
    }

    public final MotivationalScreenType getScreenType() {
        return this.screenType;
    }

    public final String getTransporterFirstName() {
        return this.transporterFirstName;
    }

    public int hashCode() {
        int iHashCode = this.screenElements.hashCode() * 31;
        String str = this.transporterFirstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundColorHex;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MotivationalScreenType motivationalScreenType = this.screenType;
        return iHashCode3 + (motivationalScreenType != null ? motivationalScreenType.hashCode() : 0);
    }

    public String toString() {
        List<ScreenElement> list = this.screenElements;
        String str = this.transporterFirstName;
        String str2 = this.backgroundColorHex;
        MotivationalScreenType motivationalScreenType = this.screenType;
        StringBuilder sbM = DeviceSetting$Builder$$ExternalSyntheticOutline0.m("DynamicContentContract(screenElements=", ", transporterFirstName=", str, ", backgroundColorHex=", list);
        sbM.append(str2);
        sbM.append(", screenType=");
        sbM.append(motivationalScreenType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
