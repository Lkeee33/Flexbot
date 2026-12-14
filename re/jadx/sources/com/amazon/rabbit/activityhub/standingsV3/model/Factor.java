package com.amazon.rabbit.activityhub.standingsV3.model;

import a.D$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Factor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0015HÆ\u0003J®\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010:J\u0014\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010>\u001a\u00020\tHÖ\u0081\u0004J\n\u0010?\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006@"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/model/Factor;", "", "titleKey", "", "descriptionKey", ExtendedNewsfeedRow.ICON, "severity", "Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "issuesCount", "", "issues", "", "Lcom/amazon/rabbit/activityhub/standingsV3/model/Issue;", "tagsHeaderKey", "tagKeys", "ctaUrl", "ctaDescriptionKey", "ctaType", "Lcom/amazon/rabbit/activityhub/standingsV3/model/CtaType;", "issueListTitleKey", "learningRecommendation", "Lcom/amazon/rabbit/activityhub/standingsV3/model/LearningRecommendation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/CtaType;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/LearningRecommendation;)V", "getTitleKey", "()Ljava/lang/String;", "getDescriptionKey", "getIcon", "getSeverity", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "getIssuesCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIssues", "()Ljava/util/List;", "getTagsHeaderKey", "getTagKeys", "getCtaUrl", "getCtaDescriptionKey", "getCtaType", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/CtaType;", "getIssueListTitleKey", "getLearningRecommendation", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/LearningRecommendation;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/CtaType;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/LearningRecommendation;)Lcom/amazon/rabbit/activityhub/standingsV3/model/Factor;", "equals", "", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Factor {
    public static final int $stable = 8;
    private final String ctaDescriptionKey;
    private final CtaType ctaType;
    private final String ctaUrl;
    private final String descriptionKey;
    private final String icon;
    private final String issueListTitleKey;
    private final List<Issue> issues;
    private final Integer issuesCount;
    private final LearningRecommendation learningRecommendation;
    private final Severity severity;
    private final List<String> tagKeys;
    private final String tagsHeaderKey;
    private final String titleKey;

    public Factor(String titleKey, String descriptionKey, String icon, Severity severity, Integer num, List<Issue> list, String str, List<String> list2, String str2, String str3, CtaType ctaType, String str4, LearningRecommendation learningRecommendation) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.titleKey = titleKey;
        this.descriptionKey = descriptionKey;
        this.icon = icon;
        this.severity = severity;
        this.issuesCount = num;
        this.issues = list;
        this.tagsHeaderKey = str;
        this.tagKeys = list2;
        this.ctaUrl = str2;
        this.ctaDescriptionKey = str3;
        this.ctaType = ctaType;
        this.issueListTitleKey = str4;
        this.learningRecommendation = learningRecommendation;
    }

    public /* synthetic */ Factor(String str, String str2, String str3, Severity severity, Integer num, List list, String str4, List list2, String str5, String str6, CtaType ctaType, String str7, LearningRecommendation learningRecommendation, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, severity, num, list, str4, list2, str5, str6, ctaType, str7, (i2 & 4096) != 0 ? null : learningRecommendation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Factor copy$default(Factor factor, String str, String str2, String str3, Severity severity, Integer num, List list, String str4, List list2, String str5, String str6, CtaType ctaType, String str7, LearningRecommendation learningRecommendation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = factor.titleKey;
        }
        return factor.copy(str, (i2 & 2) != 0 ? factor.descriptionKey : str2, (i2 & 4) != 0 ? factor.icon : str3, (i2 & 8) != 0 ? factor.severity : severity, (i2 & 16) != 0 ? factor.issuesCount : num, (i2 & 32) != 0 ? factor.issues : list, (i2 & 64) != 0 ? factor.tagsHeaderKey : str4, (i2 & 128) != 0 ? factor.tagKeys : list2, (i2 & 256) != 0 ? factor.ctaUrl : str5, (i2 & 512) != 0 ? factor.ctaDescriptionKey : str6, (i2 & 1024) != 0 ? factor.ctaType : ctaType, (i2 & 2048) != 0 ? factor.issueListTitleKey : str7, (i2 & 4096) != 0 ? factor.learningRecommendation : learningRecommendation);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCtaDescriptionKey() {
        return this.ctaDescriptionKey;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CtaType getCtaType() {
        return this.ctaType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIssueListTitleKey() {
        return this.issueListTitleKey;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LearningRecommendation getLearningRecommendation() {
        return this.learningRecommendation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Severity getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getIssuesCount() {
        return this.issuesCount;
    }

    public final List<Issue> component6() {
        return this.issues;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTagsHeaderKey() {
        return this.tagsHeaderKey;
    }

    public final List<String> component8() {
        return this.tagKeys;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCtaUrl() {
        return this.ctaUrl;
    }

    public final Factor copy(String titleKey, String descriptionKey, String icon, Severity severity, Integer issuesCount, List<Issue> issues, String tagsHeaderKey, List<String> tagKeys, String ctaUrl, String ctaDescriptionKey, CtaType ctaType, String issueListTitleKey, LearningRecommendation learningRecommendation) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(severity, "severity");
        return new Factor(titleKey, descriptionKey, icon, severity, issuesCount, issues, tagsHeaderKey, tagKeys, ctaUrl, ctaDescriptionKey, ctaType, issueListTitleKey, learningRecommendation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Factor)) {
            return false;
        }
        Factor factor = (Factor) other;
        return Intrinsics.areEqual(this.titleKey, factor.titleKey) && Intrinsics.areEqual(this.descriptionKey, factor.descriptionKey) && Intrinsics.areEqual(this.icon, factor.icon) && this.severity == factor.severity && Intrinsics.areEqual(this.issuesCount, factor.issuesCount) && Intrinsics.areEqual(this.issues, factor.issues) && Intrinsics.areEqual(this.tagsHeaderKey, factor.tagsHeaderKey) && Intrinsics.areEqual(this.tagKeys, factor.tagKeys) && Intrinsics.areEqual(this.ctaUrl, factor.ctaUrl) && Intrinsics.areEqual(this.ctaDescriptionKey, factor.ctaDescriptionKey) && this.ctaType == factor.ctaType && Intrinsics.areEqual(this.issueListTitleKey, factor.issueListTitleKey) && Intrinsics.areEqual(this.learningRecommendation, factor.learningRecommendation);
    }

    public final String getCtaDescriptionKey() {
        return this.ctaDescriptionKey;
    }

    public final CtaType getCtaType() {
        return this.ctaType;
    }

    public final String getCtaUrl() {
        return this.ctaUrl;
    }

    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getIssueListTitleKey() {
        return this.issueListTitleKey;
    }

    public final List<Issue> getIssues() {
        return this.issues;
    }

    public final Integer getIssuesCount() {
        return this.issuesCount;
    }

    public final LearningRecommendation getLearningRecommendation() {
        return this.learningRecommendation;
    }

    public final Severity getSeverity() {
        return this.severity;
    }

    public final List<String> getTagKeys() {
        return this.tagKeys;
    }

    public final String getTagsHeaderKey() {
        return this.tagsHeaderKey;
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public int hashCode() {
        int iHashCode = (this.severity.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.titleKey.hashCode() * 31, 31, this.descriptionKey), 31, this.icon)) * 31;
        Integer num = this.issuesCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<Issue> list = this.issues;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.tagsHeaderKey;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.tagKeys;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.ctaUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaDescriptionKey;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CtaType ctaType = this.ctaType;
        int iHashCode8 = (iHashCode7 + (ctaType == null ? 0 : ctaType.hashCode())) * 31;
        String str4 = this.issueListTitleKey;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LearningRecommendation learningRecommendation = this.learningRecommendation;
        return iHashCode9 + (learningRecommendation != null ? learningRecommendation.hashCode() : 0);
    }

    public String toString() {
        String str = this.titleKey;
        String str2 = this.descriptionKey;
        String str3 = this.icon;
        Severity severity = this.severity;
        Integer num = this.issuesCount;
        List<Issue> list = this.issues;
        String str4 = this.tagsHeaderKey;
        List<String> list2 = this.tagKeys;
        String str5 = this.ctaUrl;
        String str6 = this.ctaDescriptionKey;
        CtaType ctaType = this.ctaType;
        String str7 = this.issueListTitleKey;
        LearningRecommendation learningRecommendation = this.learningRecommendation;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Factor(titleKey=", str, ", descriptionKey=", str2, ", icon=");
        sbM.append(str3);
        sbM.append(", severity=");
        sbM.append(severity);
        sbM.append(", issuesCount=");
        sbM.append(num);
        sbM.append(", issues=");
        sbM.append(list);
        sbM.append(", tagsHeaderKey=");
        D$$ExternalSyntheticOutline1.m(str4, ", tagKeys=", ", ctaUrl=", sbM, list2);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", ctaDescriptionKey=", str6, ", ctaType=");
        sbM.append(ctaType);
        sbM.append(", issueListTitleKey=");
        sbM.append(str7);
        sbM.append(", learningRecommendation=");
        sbM.append(learningRecommendation);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
