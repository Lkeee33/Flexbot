package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.apollo.flex.scheduling.graphql.models.type.NavigationButtonDestination;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationButtonRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/NavigationButtonRowFragment;", "", "", "imageID", "primaryText", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/NavigationButtonDestination;", "navigationButtonDestination", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/type/NavigationButtonDestination;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/type/NavigationButtonDestination;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/apollo/flex/scheduling/graphql/models/type/NavigationButtonDestination;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/NavigationButtonRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageID", "getPrimaryText", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/NavigationButtonDestination;", "getNavigationButtonDestination", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigationButtonRowFragment {
    private final String imageID;
    private final NavigationButtonDestination navigationButtonDestination;
    private final String primaryText;

    public NavigationButtonRowFragment(String imageID, String primaryText, NavigationButtonDestination navigationButtonDestination) {
        Intrinsics.checkNotNullParameter(imageID, "imageID");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(navigationButtonDestination, "navigationButtonDestination");
        this.imageID = imageID;
        this.primaryText = primaryText;
        this.navigationButtonDestination = navigationButtonDestination;
    }

    public static /* synthetic */ NavigationButtonRowFragment copy$default(NavigationButtonRowFragment navigationButtonRowFragment, String str, String str2, NavigationButtonDestination navigationButtonDestination, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = navigationButtonRowFragment.imageID;
        }
        if ((i2 & 2) != 0) {
            str2 = navigationButtonRowFragment.primaryText;
        }
        if ((i2 & 4) != 0) {
            navigationButtonDestination = navigationButtonRowFragment.navigationButtonDestination;
        }
        return navigationButtonRowFragment.copy(str, str2, navigationButtonDestination);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageID() {
        return this.imageID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NavigationButtonDestination getNavigationButtonDestination() {
        return this.navigationButtonDestination;
    }

    public final NavigationButtonRowFragment copy(String imageID, String primaryText, NavigationButtonDestination navigationButtonDestination) {
        Intrinsics.checkNotNullParameter(imageID, "imageID");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(navigationButtonDestination, "navigationButtonDestination");
        return new NavigationButtonRowFragment(imageID, primaryText, navigationButtonDestination);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationButtonRowFragment)) {
            return false;
        }
        NavigationButtonRowFragment navigationButtonRowFragment = (NavigationButtonRowFragment) other;
        return Intrinsics.areEqual(this.imageID, navigationButtonRowFragment.imageID) && Intrinsics.areEqual(this.primaryText, navigationButtonRowFragment.primaryText) && this.navigationButtonDestination == navigationButtonRowFragment.navigationButtonDestination;
    }

    public final String getImageID() {
        return this.imageID;
    }

    public final NavigationButtonDestination getNavigationButtonDestination() {
        return this.navigationButtonDestination;
    }

    public final String getPrimaryText() {
        return this.primaryText;
    }

    public int hashCode() {
        return this.navigationButtonDestination.hashCode() + c$$ExternalSyntheticOutline0.m(this.imageID.hashCode() * 31, 31, this.primaryText);
    }

    public String toString() {
        String str = this.imageID;
        String str2 = this.primaryText;
        NavigationButtonDestination navigationButtonDestination = this.navigationButtonDestination;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("NavigationButtonRowFragment(imageID=", str, ", primaryText=", str2, ", navigationButtonDestination=");
        sbM.append(navigationButtonDestination);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
