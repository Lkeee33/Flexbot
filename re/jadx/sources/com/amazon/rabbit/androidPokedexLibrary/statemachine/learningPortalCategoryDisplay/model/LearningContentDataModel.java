package com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalCategoryDisplay.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.LearningPortalArticleDetails;
import com.amazon.rabbit.androidPokedexLibrary.model.LearningPortalArticleType;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: LearningContentDataModel.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\f¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalCategoryDisplay/model/LearningContentDataModel;", "", "domain", "", "transporterId", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "content", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleDetails;", "recommendationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleDetails;Ljava/lang/String;)V", "getDomain", "()Ljava/lang/String;", "getTransporterId", "getTransporterType", "getContent", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleDetails;", "getRecommendationId", "duration", "getDuration", "durationSuffix", "getDurationSuffix", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningContentDataModel {
    private final LearningPortalArticleDetails content;
    private final String domain;
    private final String recommendationId;
    private final String transporterId;
    private final String transporterType;

    /* JADX INFO: compiled from: LearningContentDataModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LearningPortalArticleType.values().length];
            try {
                iArr[LearningPortalArticleType.PRACTICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LearningPortalArticleType.READ_AND_WATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LearningPortalArticleType.WATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LearningContentDataModel(String domain, String transporterId, String transporterType, LearningPortalArticleDetails content, String str) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(content, "content");
        this.domain = domain;
        this.transporterId = transporterId;
        this.transporterType = transporterType;
        this.content = content;
        this.recommendationId = str;
    }

    public static /* synthetic */ LearningContentDataModel copy$default(LearningContentDataModel learningContentDataModel, String str, String str2, String str3, LearningPortalArticleDetails learningPortalArticleDetails, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningContentDataModel.domain;
        }
        if ((i2 & 2) != 0) {
            str2 = learningContentDataModel.transporterId;
        }
        if ((i2 & 4) != 0) {
            str3 = learningContentDataModel.transporterType;
        }
        if ((i2 & 8) != 0) {
            learningPortalArticleDetails = learningContentDataModel.content;
        }
        if ((i2 & 16) != 0) {
            str4 = learningContentDataModel.recommendationId;
        }
        String str5 = str4;
        String str6 = str3;
        return learningContentDataModel.copy(str, str2, str6, learningPortalArticleDetails, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LearningPortalArticleDetails getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final LearningContentDataModel copy(String domain, String transporterId, String transporterType, LearningPortalArticleDetails content, String recommendationId) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(content, "content");
        return new LearningContentDataModel(domain, transporterId, transporterType, content, recommendationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningContentDataModel)) {
            return false;
        }
        LearningContentDataModel learningContentDataModel = (LearningContentDataModel) other;
        return Intrinsics.areEqual(this.domain, learningContentDataModel.domain) && Intrinsics.areEqual(this.transporterId, learningContentDataModel.transporterId) && Intrinsics.areEqual(this.transporterType, learningContentDataModel.transporterType) && Intrinsics.areEqual(this.content, learningContentDataModel.content) && Intrinsics.areEqual(this.recommendationId, learningContentDataModel.recommendationId);
    }

    public final LearningPortalArticleDetails getContent() {
        return this.content;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getDuration() {
        if (this.content.getArticleDuration() != null) {
            return String.valueOf(MathKt__MathJVMKt.roundToInt(this.content.getArticleDuration().doubleValue()));
        }
        return null;
    }

    public final String getDurationSuffix() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.content.getArticleType().ordinal()];
        if (i2 == 1) {
            return "PRACTICE";
        }
        if (i2 != 2) {
            return i2 != 3 ? "READ" : "WATCH";
        }
        return "READ_AND_WATCH";
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getTransporterType() {
        return this.transporterType;
    }

    public int hashCode() {
        int iHashCode = (this.content.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.domain.hashCode() * 31, 31, this.transporterId), 31, this.transporterType)) * 31;
        String str = this.recommendationId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.domain;
        String str2 = this.transporterId;
        String str3 = this.transporterType;
        LearningPortalArticleDetails learningPortalArticleDetails = this.content;
        String str4 = this.recommendationId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningContentDataModel(domain=", str, ", transporterId=", str2, ", transporterType=");
        sbM.append(str3);
        sbM.append(", content=");
        sbM.append(learningPortalArticleDetails);
        sbM.append(", recommendationId=");
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
