package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevisedPayDetailRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJH\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RevisedPayDetailRowFragment;", "", "", "payText", "revisedPayText", "tipsText", "revisedTipsText", "descriptionText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/RevisedPayDetailRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPayText", "getRevisedPayText", "getTipsText", "getRevisedTipsText", "getDescriptionText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RevisedPayDetailRowFragment {
    private final String descriptionText;
    private final String payText;
    private final String revisedPayText;
    private final String revisedTipsText;
    private final String tipsText;

    public RevisedPayDetailRowFragment(String payText, String revisedPayText, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(payText, "payText");
        Intrinsics.checkNotNullParameter(revisedPayText, "revisedPayText");
        this.payText = payText;
        this.revisedPayText = revisedPayText;
        this.tipsText = str;
        this.revisedTipsText = str2;
        this.descriptionText = str3;
    }

    public static /* synthetic */ RevisedPayDetailRowFragment copy$default(RevisedPayDetailRowFragment revisedPayDetailRowFragment, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = revisedPayDetailRowFragment.payText;
        }
        if ((i2 & 2) != 0) {
            str2 = revisedPayDetailRowFragment.revisedPayText;
        }
        if ((i2 & 4) != 0) {
            str3 = revisedPayDetailRowFragment.tipsText;
        }
        if ((i2 & 8) != 0) {
            str4 = revisedPayDetailRowFragment.revisedTipsText;
        }
        if ((i2 & 16) != 0) {
            str5 = revisedPayDetailRowFragment.descriptionText;
        }
        String str6 = str5;
        String str7 = str3;
        return revisedPayDetailRowFragment.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayText() {
        return this.payText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRevisedPayText() {
        return this.revisedPayText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTipsText() {
        return this.tipsText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRevisedTipsText() {
        return this.revisedTipsText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final RevisedPayDetailRowFragment copy(String payText, String revisedPayText, String tipsText, String revisedTipsText, String descriptionText) {
        Intrinsics.checkNotNullParameter(payText, "payText");
        Intrinsics.checkNotNullParameter(revisedPayText, "revisedPayText");
        return new RevisedPayDetailRowFragment(payText, revisedPayText, tipsText, revisedTipsText, descriptionText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RevisedPayDetailRowFragment)) {
            return false;
        }
        RevisedPayDetailRowFragment revisedPayDetailRowFragment = (RevisedPayDetailRowFragment) other;
        return Intrinsics.areEqual(this.payText, revisedPayDetailRowFragment.payText) && Intrinsics.areEqual(this.revisedPayText, revisedPayDetailRowFragment.revisedPayText) && Intrinsics.areEqual(this.tipsText, revisedPayDetailRowFragment.tipsText) && Intrinsics.areEqual(this.revisedTipsText, revisedPayDetailRowFragment.revisedTipsText) && Intrinsics.areEqual(this.descriptionText, revisedPayDetailRowFragment.descriptionText);
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final String getPayText() {
        return this.payText;
    }

    public final String getRevisedPayText() {
        return this.revisedPayText;
    }

    public final String getRevisedTipsText() {
        return this.revisedTipsText;
    }

    public final String getTipsText() {
        return this.tipsText;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.payText.hashCode() * 31, 31, this.revisedPayText);
        String str = this.tipsText;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.revisedTipsText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.descriptionText;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.payText;
        String str2 = this.revisedPayText;
        String str3 = this.tipsText;
        String str4 = this.revisedTipsText;
        String str5 = this.descriptionText;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RevisedPayDetailRowFragment(payText=", str, ", revisedPayText=", str2, ", tipsText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", revisedTipsText=", str4, ", descriptionText=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
