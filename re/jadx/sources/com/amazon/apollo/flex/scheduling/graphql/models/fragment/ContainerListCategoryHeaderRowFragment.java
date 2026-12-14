package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerListCategoryHeaderRowFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerListCategoryHeaderRowFragment;", "", "", "primaryText", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/ContainerListCategoryHeaderRowFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimaryText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContainerListCategoryHeaderRowFragment {
    private final String primaryText;

    public ContainerListCategoryHeaderRowFragment(String primaryText) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        this.primaryText = primaryText;
    }

    public static /* synthetic */ ContainerListCategoryHeaderRowFragment copy$default(ContainerListCategoryHeaderRowFragment containerListCategoryHeaderRowFragment, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = containerListCategoryHeaderRowFragment.primaryText;
        }
        return containerListCategoryHeaderRowFragment.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    public final ContainerListCategoryHeaderRowFragment copy(String primaryText) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        return new ContainerListCategoryHeaderRowFragment(primaryText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ContainerListCategoryHeaderRowFragment) && Intrinsics.areEqual(this.primaryText, ((ContainerListCategoryHeaderRowFragment) other).primaryText);
    }

    public final String getPrimaryText() {
        return this.primaryText;
    }

    public int hashCode() {
        return this.primaryText.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ContainerListCategoryHeaderRowFragment(primaryText=", this.primaryText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
