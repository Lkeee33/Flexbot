package com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalHome;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.LearningPortalArticleDetails;
import com.amazon.rabbit.androidPokedexLibrary.model.LearningPortalContentContainer;
import com.amazon.rabbit.androidPokedexLibrary.model.PersonalizedContentSection;
import com.amazon.rabbit.androidPokedexLibrary.model.PersonalizedLearningContent;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.AndroidPokedexLibraryStateMachineSynchronizer;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.LearningPortalSession;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.ViewState;
import com.amazon.rabbit.lapin.metric.LapinMetric;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalHomeInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Ja\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001a¨\u0006."}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalHome/LearningPortalHomeViewState;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/ViewState;", "session", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalSession;", "content", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalContentContainer;", "transporterId", "", "transporterName", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "domain", AndroidPokedexLibraryStateMachineSynchronizer.IS_PLP_ON_AEM_FEATURE_ENABLED, "", "pageMetric", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalSession;Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalContentContainer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/amazon/rabbit/lapin/metric/LapinMetric;)V", "getSession", "()Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalSession;", "getContent", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalContentContainer;", "getTransporterId", "()Ljava/lang/String;", "getTransporterName", "getTransporterType", "getDomain", "()Z", "getPageMetric", "()Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "shouldShowPersonalizedSections", "getShouldShowPersonalizedSections", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningPortalHomeViewState implements ViewState {
    private final LearningPortalContentContainer content;
    private final String domain;
    private final boolean isPLPOnAEMFeatureEnabled;
    private final LapinMetric pageMetric;
    private final LearningPortalSession session;
    private final String transporterId;
    private final String transporterName;
    private final String transporterType;

    public LearningPortalHomeViewState(LearningPortalSession session, LearningPortalContentContainer content, String str, String str2, String str3, String str4, boolean z2, LapinMetric pageMetric) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pageMetric, "pageMetric");
        this.session = session;
        this.content = content;
        this.transporterId = str;
        this.transporterName = str2;
        this.transporterType = str3;
        this.domain = str4;
        this.isPLPOnAEMFeatureEnabled = z2;
        this.pageMetric = pageMetric;
    }

    public static /* synthetic */ LearningPortalHomeViewState copy$default(LearningPortalHomeViewState learningPortalHomeViewState, LearningPortalSession learningPortalSession, LearningPortalContentContainer learningPortalContentContainer, String str, String str2, String str3, String str4, boolean z2, LapinMetric lapinMetric, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            learningPortalSession = learningPortalHomeViewState.session;
        }
        if ((i2 & 2) != 0) {
            learningPortalContentContainer = learningPortalHomeViewState.content;
        }
        if ((i2 & 4) != 0) {
            str = learningPortalHomeViewState.transporterId;
        }
        if ((i2 & 8) != 0) {
            str2 = learningPortalHomeViewState.transporterName;
        }
        if ((i2 & 16) != 0) {
            str3 = learningPortalHomeViewState.transporterType;
        }
        if ((i2 & 32) != 0) {
            str4 = learningPortalHomeViewState.domain;
        }
        if ((i2 & 64) != 0) {
            z2 = learningPortalHomeViewState.isPLPOnAEMFeatureEnabled;
        }
        if ((i2 & 128) != 0) {
            lapinMetric = learningPortalHomeViewState.pageMetric;
        }
        boolean z3 = z2;
        LapinMetric lapinMetric2 = lapinMetric;
        String str5 = str3;
        String str6 = str4;
        return learningPortalHomeViewState.copy(learningPortalSession, learningPortalContentContainer, str, str2, str5, str6, z3, lapinMetric2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LearningPortalSession getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LearningPortalContentContainer getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterName() {
        return this.transporterName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsPLPOnAEMFeatureEnabled() {
        return this.isPLPOnAEMFeatureEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LapinMetric getPageMetric() {
        return this.pageMetric;
    }

    public final LearningPortalHomeViewState copy(LearningPortalSession session, LearningPortalContentContainer content, String transporterId, String transporterName, String transporterType, String domain, boolean isPLPOnAEMFeatureEnabled, LapinMetric pageMetric) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pageMetric, "pageMetric");
        return new LearningPortalHomeViewState(session, content, transporterId, transporterName, transporterType, domain, isPLPOnAEMFeatureEnabled, pageMetric);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningPortalHomeViewState)) {
            return false;
        }
        LearningPortalHomeViewState learningPortalHomeViewState = (LearningPortalHomeViewState) other;
        return Intrinsics.areEqual(this.session, learningPortalHomeViewState.session) && Intrinsics.areEqual(this.content, learningPortalHomeViewState.content) && Intrinsics.areEqual(this.transporterId, learningPortalHomeViewState.transporterId) && Intrinsics.areEqual(this.transporterName, learningPortalHomeViewState.transporterName) && Intrinsics.areEqual(this.transporterType, learningPortalHomeViewState.transporterType) && Intrinsics.areEqual(this.domain, learningPortalHomeViewState.domain) && this.isPLPOnAEMFeatureEnabled == learningPortalHomeViewState.isPLPOnAEMFeatureEnabled && Intrinsics.areEqual(this.pageMetric, learningPortalHomeViewState.pageMetric);
    }

    public final LearningPortalContentContainer getContent() {
        return this.content;
    }

    public final String getDomain() {
        return this.domain;
    }

    @Override // com.amazon.rabbit.lapin.metric.PageMetricProvider
    public LapinMetric getPageMetric() {
        return this.pageMetric;
    }

    public final LearningPortalSession getSession() {
        return this.session;
    }

    public final boolean getShouldShowPersonalizedSections() {
        PersonalizedLearningContent personalizedLearningContent;
        List<PersonalizedContentSection> personalizedContentSections;
        if (this.isPLPOnAEMFeatureEnabled && (personalizedLearningContent = this.content.getPersonalizedLearningContent()) != null && (personalizedContentSections = personalizedLearningContent.getPersonalizedContentSections()) != null) {
            List<PersonalizedContentSection> list = personalizedContentSections;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<LearningPortalArticleDetails> content = ((PersonalizedContentSection) it.next()).getContent();
                    if (!(content == null || content.isEmpty())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getTransporterName() {
        return this.transporterName;
    }

    public final String getTransporterType() {
        return this.transporterType;
    }

    public int hashCode() {
        int iHashCode = (this.content.hashCode() + (this.session.hashCode() * 31)) * 31;
        String str = this.transporterId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.transporterName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.transporterType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.domain;
        return this.pageMetric.hashCode() + J$$ExternalSyntheticOutline0.m((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.isPLPOnAEMFeatureEnabled);
    }

    public final boolean isPLPOnAEMFeatureEnabled() {
        return this.isPLPOnAEMFeatureEnabled;
    }

    public String toString() {
        LearningPortalSession learningPortalSession = this.session;
        LearningPortalContentContainer learningPortalContentContainer = this.content;
        String str = this.transporterId;
        String str2 = this.transporterName;
        String str3 = this.transporterType;
        String str4 = this.domain;
        boolean z2 = this.isPLPOnAEMFeatureEnabled;
        LapinMetric lapinMetric = this.pageMetric;
        StringBuilder sb = new StringBuilder("LearningPortalHomeViewState(session=");
        sb.append(learningPortalSession);
        sb.append(", content=");
        sb.append(learningPortalContentContainer);
        sb.append(", transporterId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str, ", transporterName=", str2, ", transporterType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", domain=", str4, ", isPLPOnAEMFeatureEnabled=");
        sb.append(z2);
        sb.append(", pageMetric=");
        sb.append(lapinMetric);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
