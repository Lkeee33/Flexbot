package com.amazon.rabbit.activityhub.standingsV3.model;

import a.D$$ExternalSyntheticOutline1;
import a.V$$ExternalSyntheticOutline0;
import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: PerformanceInsight.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006("}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/model/PerformanceInsight;", "", "titleKey", "", "titlePlaceholderValues", "", "descriptionKey", "descriptionPlaceholderValues", ExtendedNewsfeedRow.ICON, "learningRecommendations", "Lcom/amazon/rabbit/activityhub/standingsV3/model/LearningRecommendation;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getTitleKey", "()Ljava/lang/String;", "getTitlePlaceholderValues", "()Ljava/util/List;", "getDescriptionKey", "getDescriptionPlaceholderValues", "getIcon", "getLearningRecommendations", "titleCount", "", "getTitleCount", "()Ljava/lang/Long;", "descriptionCount", "getDescriptionCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformanceInsight {
    public static final int $stable = 8;
    private final String descriptionKey;
    private final List<String> descriptionPlaceholderValues;
    private final String icon;
    private final List<LearningRecommendation> learningRecommendations;
    private final String titleKey;
    private final List<String> titlePlaceholderValues;

    public PerformanceInsight(String titleKey, List<String> list, String descriptionKey, List<String> list2, String icon, List<LearningRecommendation> list3) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.titleKey = titleKey;
        this.titlePlaceholderValues = list;
        this.descriptionKey = descriptionKey;
        this.descriptionPlaceholderValues = list2;
        this.icon = icon;
        this.learningRecommendations = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PerformanceInsight copy$default(PerformanceInsight performanceInsight, String str, List list, String str2, List list2, String str3, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = performanceInsight.titleKey;
        }
        if ((i2 & 2) != 0) {
            list = performanceInsight.titlePlaceholderValues;
        }
        if ((i2 & 4) != 0) {
            str2 = performanceInsight.descriptionKey;
        }
        if ((i2 & 8) != 0) {
            list2 = performanceInsight.descriptionPlaceholderValues;
        }
        if ((i2 & 16) != 0) {
            str3 = performanceInsight.icon;
        }
        if ((i2 & 32) != 0) {
            list3 = performanceInsight.learningRecommendations;
        }
        String str4 = str3;
        List list4 = list3;
        return performanceInsight.copy(str, list, str2, list2, str4, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    public final List<String> component2() {
        return this.titlePlaceholderValues;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final List<String> component4() {
        return this.descriptionPlaceholderValues;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public final List<LearningRecommendation> component6() {
        return this.learningRecommendations;
    }

    public final PerformanceInsight copy(String titleKey, List<String> titlePlaceholderValues, String descriptionKey, List<String> descriptionPlaceholderValues, String icon, List<LearningRecommendation> learningRecommendations) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new PerformanceInsight(titleKey, titlePlaceholderValues, descriptionKey, descriptionPlaceholderValues, icon, learningRecommendations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformanceInsight)) {
            return false;
        }
        PerformanceInsight performanceInsight = (PerformanceInsight) other;
        return Intrinsics.areEqual(this.titleKey, performanceInsight.titleKey) && Intrinsics.areEqual(this.titlePlaceholderValues, performanceInsight.titlePlaceholderValues) && Intrinsics.areEqual(this.descriptionKey, performanceInsight.descriptionKey) && Intrinsics.areEqual(this.descriptionPlaceholderValues, performanceInsight.descriptionPlaceholderValues) && Intrinsics.areEqual(this.icon, performanceInsight.icon) && Intrinsics.areEqual(this.learningRecommendations, performanceInsight.learningRecommendations);
    }

    public final Long getDescriptionCount() {
        String str;
        List<String> list = this.descriptionPlaceholderValues;
        if (list == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toLongOrNull(str);
    }

    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final List<String> getDescriptionPlaceholderValues() {
        return this.descriptionPlaceholderValues;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final List<LearningRecommendation> getLearningRecommendations() {
        return this.learningRecommendations;
    }

    public final Long getTitleCount() {
        String str;
        List<String> list = this.titlePlaceholderValues;
        if (list == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toLongOrNull(str);
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public final List<String> getTitlePlaceholderValues() {
        return this.titlePlaceholderValues;
    }

    public int hashCode() {
        int iHashCode = this.titleKey.hashCode() * 31;
        List<String> list = this.titlePlaceholderValues;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31, this.descriptionKey);
        List<String> list2 = this.descriptionPlaceholderValues;
        int iM2 = c$$ExternalSyntheticOutline0.m((iM + (list2 == null ? 0 : list2.hashCode())) * 31, 31, this.icon);
        List<LearningRecommendation> list3 = this.learningRecommendations;
        return iM2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        String str = this.titleKey;
        List<String> list = this.titlePlaceholderValues;
        String str2 = this.descriptionKey;
        List<String> list2 = this.descriptionPlaceholderValues;
        String str3 = this.icon;
        List<LearningRecommendation> list3 = this.learningRecommendations;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("PerformanceInsight(titleKey=", str, ", titlePlaceholderValues=", ", descriptionKey=", list);
        D$$ExternalSyntheticOutline1.m(str2, ", descriptionPlaceholderValues=", ", icon=", sbM, list2);
        return Z$$ExternalSyntheticOutline0.m(str3, ", learningRecommendations=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, list3);
    }
}
