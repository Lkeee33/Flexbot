package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InformationalLabelsViewFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0011¨\u0006\""}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/InformationalLabelsViewFragment;", "", "", "headerText", "subHeaderPrimaryText", "subHeaderSecondaryText", "subHeaderTertiaryText", "", "informational", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/InformationalLabelsViewFragment;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeaderText", "getSubHeaderPrimaryText", "getSubHeaderSecondaryText", "getSubHeaderTertiaryText", "Z", "getInformational", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InformationalLabelsViewFragment {
    private final String headerText;
    private final boolean informational;
    private final String subHeaderPrimaryText;
    private final String subHeaderSecondaryText;
    private final String subHeaderTertiaryText;

    public InformationalLabelsViewFragment(String headerText, String subHeaderPrimaryText, String str, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(subHeaderPrimaryText, "subHeaderPrimaryText");
        this.headerText = headerText;
        this.subHeaderPrimaryText = subHeaderPrimaryText;
        this.subHeaderSecondaryText = str;
        this.subHeaderTertiaryText = str2;
        this.informational = z2;
    }

    public static /* synthetic */ InformationalLabelsViewFragment copy$default(InformationalLabelsViewFragment informationalLabelsViewFragment, String str, String str2, String str3, String str4, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = informationalLabelsViewFragment.headerText;
        }
        if ((i2 & 2) != 0) {
            str2 = informationalLabelsViewFragment.subHeaderPrimaryText;
        }
        if ((i2 & 4) != 0) {
            str3 = informationalLabelsViewFragment.subHeaderSecondaryText;
        }
        if ((i2 & 8) != 0) {
            str4 = informationalLabelsViewFragment.subHeaderTertiaryText;
        }
        if ((i2 & 16) != 0) {
            z2 = informationalLabelsViewFragment.informational;
        }
        boolean z3 = z2;
        String str5 = str3;
        return informationalLabelsViewFragment.copy(str, str2, str5, str4, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubHeaderPrimaryText() {
        return this.subHeaderPrimaryText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubHeaderSecondaryText() {
        return this.subHeaderSecondaryText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubHeaderTertiaryText() {
        return this.subHeaderTertiaryText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getInformational() {
        return this.informational;
    }

    public final InformationalLabelsViewFragment copy(String headerText, String subHeaderPrimaryText, String subHeaderSecondaryText, String subHeaderTertiaryText, boolean informational) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(subHeaderPrimaryText, "subHeaderPrimaryText");
        return new InformationalLabelsViewFragment(headerText, subHeaderPrimaryText, subHeaderSecondaryText, subHeaderTertiaryText, informational);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InformationalLabelsViewFragment)) {
            return false;
        }
        InformationalLabelsViewFragment informationalLabelsViewFragment = (InformationalLabelsViewFragment) other;
        return Intrinsics.areEqual(this.headerText, informationalLabelsViewFragment.headerText) && Intrinsics.areEqual(this.subHeaderPrimaryText, informationalLabelsViewFragment.subHeaderPrimaryText) && Intrinsics.areEqual(this.subHeaderSecondaryText, informationalLabelsViewFragment.subHeaderSecondaryText) && Intrinsics.areEqual(this.subHeaderTertiaryText, informationalLabelsViewFragment.subHeaderTertiaryText) && this.informational == informationalLabelsViewFragment.informational;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final boolean getInformational() {
        return this.informational;
    }

    public final String getSubHeaderPrimaryText() {
        return this.subHeaderPrimaryText;
    }

    public final String getSubHeaderSecondaryText() {
        return this.subHeaderSecondaryText;
    }

    public final String getSubHeaderTertiaryText() {
        return this.subHeaderTertiaryText;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.headerText.hashCode() * 31, 31, this.subHeaderPrimaryText);
        String str = this.subHeaderSecondaryText;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subHeaderTertiaryText;
        return Boolean.hashCode(this.informational) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.headerText;
        String str2 = this.subHeaderPrimaryText;
        String str3 = this.subHeaderSecondaryText;
        String str4 = this.subHeaderTertiaryText;
        boolean z2 = this.informational;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("InformationalLabelsViewFragment(headerText=", str, ", subHeaderPrimaryText=", str2, ", subHeaderSecondaryText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", subHeaderTertiaryText=", str4, ", informational=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
