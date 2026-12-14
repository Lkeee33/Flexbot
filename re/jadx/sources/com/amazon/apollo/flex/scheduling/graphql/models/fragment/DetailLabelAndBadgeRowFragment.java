package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.apollo.flex.scheduling.graphql.models.type.TypographyPresentation;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailLabelAndBadgeRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ8\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/DetailLabelAndBadgeRowFragment;", "", "", "primaryText", "badgeText", "", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/TypographyPresentation;", "presentations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/DetailLabelAndBadgeRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimaryText", "getBadgeText", "Ljava/util/List;", "getPresentations", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetailLabelAndBadgeRowFragment {
    private final String badgeText;
    private final List<TypographyPresentation> presentations;
    private final String primaryText;

    /* JADX WARN: Multi-variable type inference failed */
    public DetailLabelAndBadgeRowFragment(String primaryText, String str, List<? extends TypographyPresentation> list) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        this.primaryText = primaryText;
        this.badgeText = str;
        this.presentations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailLabelAndBadgeRowFragment copy$default(DetailLabelAndBadgeRowFragment detailLabelAndBadgeRowFragment, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = detailLabelAndBadgeRowFragment.primaryText;
        }
        if ((i2 & 2) != 0) {
            str2 = detailLabelAndBadgeRowFragment.badgeText;
        }
        if ((i2 & 4) != 0) {
            list = detailLabelAndBadgeRowFragment.presentations;
        }
        return detailLabelAndBadgeRowFragment.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBadgeText() {
        return this.badgeText;
    }

    public final List<TypographyPresentation> component3() {
        return this.presentations;
    }

    public final DetailLabelAndBadgeRowFragment copy(String primaryText, String badgeText, List<? extends TypographyPresentation> presentations) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        return new DetailLabelAndBadgeRowFragment(primaryText, badgeText, presentations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailLabelAndBadgeRowFragment)) {
            return false;
        }
        DetailLabelAndBadgeRowFragment detailLabelAndBadgeRowFragment = (DetailLabelAndBadgeRowFragment) other;
        return Intrinsics.areEqual(this.primaryText, detailLabelAndBadgeRowFragment.primaryText) && Intrinsics.areEqual(this.badgeText, detailLabelAndBadgeRowFragment.badgeText) && Intrinsics.areEqual(this.presentations, detailLabelAndBadgeRowFragment.presentations);
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    public final List<TypographyPresentation> getPresentations() {
        return this.presentations;
    }

    public final String getPrimaryText() {
        return this.primaryText;
    }

    public int hashCode() {
        int iHashCode = this.primaryText.hashCode() * 31;
        String str = this.badgeText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<TypographyPresentation> list = this.presentations;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.primaryText;
        String str2 = this.badgeText;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("DetailLabelAndBadgeRowFragment(primaryText=", str, ", badgeText=", str2, ", presentations="), this.presentations, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
