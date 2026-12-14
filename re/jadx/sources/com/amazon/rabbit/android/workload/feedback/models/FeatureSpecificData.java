package com.amazon.rabbit.android.workload.feedback.models;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureSpecificData.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/workload/feedback/models/FeatureSpecificData;", "", "regionId", "", "stationId", "responseIdToScoreMap", "", "", "questionText", "surveyVersion", "routeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRegionId", "()Ljava/lang/String;", "getStationId", "getResponseIdToScoreMap", "()Ljava/util/Map;", "getQuestionText", "getSurveyVersion", "getRouteId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "RabbitWorkloadFeedback-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeatureSpecificData {

    @SerializedName("questionText")
    private final String questionText;

    @SerializedName("regionId")
    private final String regionId;

    @SerializedName("responseIdToScoreMap")
    private final Map<String, Integer> responseIdToScoreMap;

    @SerializedName("routeId")
    private final String routeId;

    @SerializedName("stationId")
    private final String stationId;

    @SerializedName("surveyVersion")
    private final String surveyVersion;

    public FeatureSpecificData(String regionId, String stationId, Map<String, Integer> responseIdToScoreMap, String questionText, String str, String str2) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(stationId, "stationId");
        Intrinsics.checkNotNullParameter(responseIdToScoreMap, "responseIdToScoreMap");
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        this.regionId = regionId;
        this.stationId = stationId;
        this.responseIdToScoreMap = responseIdToScoreMap;
        this.questionText = questionText;
        this.surveyVersion = str;
        this.routeId = str2;
    }

    public /* synthetic */ FeatureSpecificData(String str, String str2, Map map, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map, str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeatureSpecificData copy$default(FeatureSpecificData featureSpecificData, String str, String str2, Map map, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = featureSpecificData.regionId;
        }
        if ((i2 & 2) != 0) {
            str2 = featureSpecificData.stationId;
        }
        if ((i2 & 4) != 0) {
            map = featureSpecificData.responseIdToScoreMap;
        }
        if ((i2 & 8) != 0) {
            str3 = featureSpecificData.questionText;
        }
        if ((i2 & 16) != 0) {
            str4 = featureSpecificData.surveyVersion;
        }
        if ((i2 & 32) != 0) {
            str5 = featureSpecificData.routeId;
        }
        String str6 = str4;
        String str7 = str5;
        return featureSpecificData.copy(str, str2, map, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStationId() {
        return this.stationId;
    }

    public final Map<String, Integer> component3() {
        return this.responseIdToScoreMap;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSurveyVersion() {
        return this.surveyVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    public final FeatureSpecificData copy(String regionId, String stationId, Map<String, Integer> responseIdToScoreMap, String questionText, String surveyVersion, String routeId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(stationId, "stationId");
        Intrinsics.checkNotNullParameter(responseIdToScoreMap, "responseIdToScoreMap");
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        return new FeatureSpecificData(regionId, stationId, responseIdToScoreMap, questionText, surveyVersion, routeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureSpecificData)) {
            return false;
        }
        FeatureSpecificData featureSpecificData = (FeatureSpecificData) other;
        return Intrinsics.areEqual(this.regionId, featureSpecificData.regionId) && Intrinsics.areEqual(this.stationId, featureSpecificData.stationId) && Intrinsics.areEqual(this.responseIdToScoreMap, featureSpecificData.responseIdToScoreMap) && Intrinsics.areEqual(this.questionText, featureSpecificData.questionText) && Intrinsics.areEqual(this.surveyVersion, featureSpecificData.surveyVersion) && Intrinsics.areEqual(this.routeId, featureSpecificData.routeId);
    }

    public final String getQuestionText() {
        return this.questionText;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final Map<String, Integer> getResponseIdToScoreMap() {
        return this.responseIdToScoreMap;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getStationId() {
        return this.stationId;
    }

    public final String getSurveyVersion() {
        return this.surveyVersion;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(DoubleList$$ExternalSyntheticOutline0.m(this.responseIdToScoreMap, c$$ExternalSyntheticOutline0.m(this.regionId.hashCode() * 31, 31, this.stationId), 31), 31, this.questionText);
        String str = this.surveyVersion;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.routeId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.regionId;
        String str2 = this.stationId;
        Map<String, Integer> map = this.responseIdToScoreMap;
        String str3 = this.questionText;
        String str4 = this.surveyVersion;
        String str5 = this.routeId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("FeatureSpecificData(regionId=", str, ", stationId=", str2, ", responseIdToScoreMap=");
        sbM.append(map);
        sbM.append(", questionText=");
        sbM.append(str3);
        sbM.append(", surveyVersion=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str4, ", routeId=", str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
