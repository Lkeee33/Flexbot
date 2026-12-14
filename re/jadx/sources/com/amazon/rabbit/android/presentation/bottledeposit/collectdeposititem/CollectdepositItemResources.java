package com.amazon.rabbit.android.presentation.bottledeposit.collectdeposititem;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CollectDepositItemContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/bottledeposit/collectdeposititem/CollectdepositItemResources;", "", "titleText", "", "subtitleText", "primaryButtonPlural", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitleText$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getSubtitleText$app_StandaloneDefaultPermProdRelease", "getPrimaryButtonPlural$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CollectdepositItemResources {
    public static final int $stable = 0;
    private final String primaryButtonPlural;
    private final String subtitleText;
    private final String titleText;

    public CollectdepositItemResources(String titleText, String subtitleText, String primaryButtonPlural) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        Intrinsics.checkNotNullParameter(primaryButtonPlural, "primaryButtonPlural");
        this.titleText = titleText;
        this.subtitleText = subtitleText;
        this.primaryButtonPlural = primaryButtonPlural;
    }

    public static /* synthetic */ CollectdepositItemResources copy$default(CollectdepositItemResources collectdepositItemResources, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = collectdepositItemResources.titleText;
        }
        if ((i2 & 2) != 0) {
            str2 = collectdepositItemResources.subtitleText;
        }
        if ((i2 & 4) != 0) {
            str3 = collectdepositItemResources.primaryButtonPlural;
        }
        return collectdepositItemResources.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getPrimaryButtonPlural() {
        return this.primaryButtonPlural;
    }

    public final CollectdepositItemResources copy(String titleText, String subtitleText, String primaryButtonPlural) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        Intrinsics.checkNotNullParameter(primaryButtonPlural, "primaryButtonPlural");
        return new CollectdepositItemResources(titleText, subtitleText, primaryButtonPlural);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectdepositItemResources)) {
            return false;
        }
        CollectdepositItemResources collectdepositItemResources = (CollectdepositItemResources) other;
        return Intrinsics.areEqual(this.titleText, collectdepositItemResources.titleText) && Intrinsics.areEqual(this.subtitleText, collectdepositItemResources.subtitleText) && Intrinsics.areEqual(this.primaryButtonPlural, collectdepositItemResources.primaryButtonPlural);
    }

    public final String getPrimaryButtonPlural$app_StandaloneDefaultPermProdRelease() {
        return this.primaryButtonPlural;
    }

    public final String getSubtitleText$app_StandaloneDefaultPermProdRelease() {
        return this.subtitleText;
    }

    public final String getTitleText$app_StandaloneDefaultPermProdRelease() {
        return this.titleText;
    }

    public int hashCode() {
        return this.primaryButtonPlural.hashCode() + c$$ExternalSyntheticOutline0.m(this.titleText.hashCode() * 31, 31, this.subtitleText);
    }

    public String toString() {
        String str = this.titleText;
        String str2 = this.subtitleText;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("CollectdepositItemResources(titleText=", str, ", subtitleText=", str2, ", primaryButtonPlural="), this.primaryButtonPlural, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
