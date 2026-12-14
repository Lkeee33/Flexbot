package com.amazon.rabbit.android.motivation.data.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.core.app.FrameMetricsAggregator;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterMotivationalContentDataModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00106\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010*J|\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00108J\u0014\u00109\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020\rHÖ\u0081\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\u000e\u0010#\"\u0004\b$\u0010%R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006="}, d2 = {"Lcom/amazon/rabbit/android/motivation/data/model/TransporterMotivationalContentDataModel;", "", "version", "", "sessionId", "screenElements", "", "Lcom/amazon/rabbit/android/motivation/data/model/ScreenElement;", "screenType", "Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "conditions", "Lcom/amazon/rabbit/android/motivation/data/model/Conditions;", "retryCount", "", "isContentAvailable", "", "stopNumber", "stopPercentage", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;Lcom/amazon/rabbit/android/motivation/data/model/Conditions;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Double;)V", "getVersion", "()Ljava/lang/String;", "getSessionId", "getScreenElements", "()Ljava/util/List;", "getScreenType", "()Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "getConditions", "()Lcom/amazon/rabbit/android/motivation/data/model/Conditions;", "getRetryCount", "()Ljava/lang/Integer;", "setRetryCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "setContentAvailable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getStopNumber", "setStopNumber", "getStopPercentage", "()Ljava/lang/Double;", "setStopPercentage", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;Lcom/amazon/rabbit/android/motivation/data/model/Conditions;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Double;)Lcom/amazon/rabbit/android/motivation/data/model/TransporterMotivationalContentDataModel;", "equals", "other", "hashCode", "toString", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TransporterMotivationalContentDataModel {
    private final Conditions conditions;
    private Boolean isContentAvailable;
    private Integer retryCount;
    private final List<ScreenElement> screenElements;
    private final MotivationalScreenType screenType;
    private final String sessionId;
    private Integer stopNumber;
    private Double stopPercentage;
    private final String version;

    public TransporterMotivationalContentDataModel() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public TransporterMotivationalContentDataModel(String version, String sessionId, List<ScreenElement> list, MotivationalScreenType motivationalScreenType, Conditions conditions, Integer num, Boolean bool, Integer num2, Double d2) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.version = version;
        this.sessionId = sessionId;
        this.screenElements = list;
        this.screenType = motivationalScreenType;
        this.conditions = conditions;
        this.retryCount = num;
        this.isContentAvailable = bool;
        this.stopNumber = num2;
        this.stopPercentage = d2;
    }

    public /* synthetic */ TransporterMotivationalContentDataModel(String str, String str2, List list, MotivationalScreenType motivationalScreenType, Conditions conditions, Integer num, Boolean bool, Integer num2, Double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? null : motivationalScreenType, (i2 & 16) != 0 ? null : conditions, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : bool, (i2 & 128) != 0 ? null : num2, (i2 & 256) != 0 ? null : d2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransporterMotivationalContentDataModel copy$default(TransporterMotivationalContentDataModel transporterMotivationalContentDataModel, String str, String str2, List list, MotivationalScreenType motivationalScreenType, Conditions conditions, Integer num, Boolean bool, Integer num2, Double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = transporterMotivationalContentDataModel.version;
        }
        if ((i2 & 2) != 0) {
            str2 = transporterMotivationalContentDataModel.sessionId;
        }
        if ((i2 & 4) != 0) {
            list = transporterMotivationalContentDataModel.screenElements;
        }
        if ((i2 & 8) != 0) {
            motivationalScreenType = transporterMotivationalContentDataModel.screenType;
        }
        if ((i2 & 16) != 0) {
            conditions = transporterMotivationalContentDataModel.conditions;
        }
        if ((i2 & 32) != 0) {
            num = transporterMotivationalContentDataModel.retryCount;
        }
        if ((i2 & 64) != 0) {
            bool = transporterMotivationalContentDataModel.isContentAvailable;
        }
        if ((i2 & 128) != 0) {
            num2 = transporterMotivationalContentDataModel.stopNumber;
        }
        if ((i2 & 256) != 0) {
            d2 = transporterMotivationalContentDataModel.stopPercentage;
        }
        Integer num3 = num2;
        Double d3 = d2;
        Integer num4 = num;
        Boolean bool2 = bool;
        Conditions conditions2 = conditions;
        List list2 = list;
        return transporterMotivationalContentDataModel.copy(str, str2, list2, motivationalScreenType, conditions2, num4, bool2, num3, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final List<ScreenElement> component3() {
        return this.screenElements;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MotivationalScreenType getScreenType() {
        return this.screenType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Conditions getConditions() {
        return this.conditions;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getRetryCount() {
        return this.retryCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsContentAvailable() {
        return this.isContentAvailable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getStopNumber() {
        return this.stopNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getStopPercentage() {
        return this.stopPercentage;
    }

    public final TransporterMotivationalContentDataModel copy(String version, String sessionId, List<ScreenElement> screenElements, MotivationalScreenType screenType, Conditions conditions, Integer retryCount, Boolean isContentAvailable, Integer stopNumber, Double stopPercentage) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new TransporterMotivationalContentDataModel(version, sessionId, screenElements, screenType, conditions, retryCount, isContentAvailable, stopNumber, stopPercentage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransporterMotivationalContentDataModel)) {
            return false;
        }
        TransporterMotivationalContentDataModel transporterMotivationalContentDataModel = (TransporterMotivationalContentDataModel) other;
        return Intrinsics.areEqual(this.version, transporterMotivationalContentDataModel.version) && Intrinsics.areEqual(this.sessionId, transporterMotivationalContentDataModel.sessionId) && Intrinsics.areEqual(this.screenElements, transporterMotivationalContentDataModel.screenElements) && this.screenType == transporterMotivationalContentDataModel.screenType && Intrinsics.areEqual(this.conditions, transporterMotivationalContentDataModel.conditions) && Intrinsics.areEqual(this.retryCount, transporterMotivationalContentDataModel.retryCount) && Intrinsics.areEqual(this.isContentAvailable, transporterMotivationalContentDataModel.isContentAvailable) && Intrinsics.areEqual(this.stopNumber, transporterMotivationalContentDataModel.stopNumber) && Intrinsics.areEqual((Object) this.stopPercentage, (Object) transporterMotivationalContentDataModel.stopPercentage);
    }

    public final Conditions getConditions() {
        return this.conditions;
    }

    public final Integer getRetryCount() {
        return this.retryCount;
    }

    public final List<ScreenElement> getScreenElements() {
        return this.screenElements;
    }

    public final MotivationalScreenType getScreenType() {
        return this.screenType;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Integer getStopNumber() {
        return this.stopNumber;
    }

    public final Double getStopPercentage() {
        return this.stopPercentage;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.version.hashCode() * 31, 31, this.sessionId);
        List<ScreenElement> list = this.screenElements;
        int iHashCode = (iM + (list == null ? 0 : list.hashCode())) * 31;
        MotivationalScreenType motivationalScreenType = this.screenType;
        int iHashCode2 = (iHashCode + (motivationalScreenType == null ? 0 : motivationalScreenType.hashCode())) * 31;
        Conditions conditions = this.conditions;
        int iHashCode3 = (iHashCode2 + (conditions == null ? 0 : conditions.hashCode())) * 31;
        Integer num = this.retryCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isContentAvailable;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.stopNumber;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d2 = this.stopPercentage;
        return iHashCode6 + (d2 != null ? d2.hashCode() : 0);
    }

    public final Boolean isContentAvailable() {
        return this.isContentAvailable;
    }

    public final void setContentAvailable(Boolean bool) {
        this.isContentAvailable = bool;
    }

    public final void setRetryCount(Integer num) {
        this.retryCount = num;
    }

    public final void setStopNumber(Integer num) {
        this.stopNumber = num;
    }

    public final void setStopPercentage(Double d2) {
        this.stopPercentage = d2;
    }

    public String toString() {
        String str = this.version;
        String str2 = this.sessionId;
        List<ScreenElement> list = this.screenElements;
        MotivationalScreenType motivationalScreenType = this.screenType;
        Conditions conditions = this.conditions;
        Integer num = this.retryCount;
        Boolean bool = this.isContentAvailable;
        Integer num2 = this.stopNumber;
        Double d2 = this.stopPercentage;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TransporterMotivationalContentDataModel(version=", str, ", sessionId=", str2, ", screenElements=");
        sbM.append(list);
        sbM.append(", screenType=");
        sbM.append(motivationalScreenType);
        sbM.append(", conditions=");
        sbM.append(conditions);
        sbM.append(", retryCount=");
        sbM.append(num);
        sbM.append(", isContentAvailable=");
        sbM.append(bool);
        sbM.append(", stopNumber=");
        sbM.append(num2);
        sbM.append(", stopPercentage=");
        sbM.append(d2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
