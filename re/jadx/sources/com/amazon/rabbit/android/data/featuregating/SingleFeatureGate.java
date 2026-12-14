package com.amazon.rabbit.android.data.featuregating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureGateTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Deprecated
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u000b\u0010\fB/\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "Lcom/amazon/rabbit/android/data/featuregating/FeatureGate;", "pilotSrecon", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;", "weblab", "Lcom/amazon/rabbit/android/business/weblabs/Weblab;", "pilotTreatment", "", "marketWideTreatment", "additionalMarketwideTreatments", "", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;Lcom/amazon/rabbit/android/business/weblabs/Weblab;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;Lcom/amazon/rabbit/android/business/weblabs/Weblab;Ljava/lang/String;Ljava/lang/String;)V", "isEnabled", "", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SingleFeatureGate implements FeatureGate {
    public static final int $stable = 8;
    private final List<String> additionalMarketwideTreatments;
    private final String marketWideTreatment;
    private final RemoteFeature pilotSrecon;
    private final String pilotTreatment;
    private final Weblab weblab;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SingleFeatureGate(RemoteFeature remoteFeature, Weblab weblab, String pilotTreatment, String marketWideTreatment) {
        this(remoteFeature, weblab, pilotTreatment, marketWideTreatment, CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(pilotTreatment, "pilotTreatment");
        Intrinsics.checkNotNullParameter(marketWideTreatment, "marketWideTreatment");
    }

    public /* synthetic */ SingleFeatureGate(RemoteFeature remoteFeature, Weblab weblab, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteFeature, weblab, (i2 & 4) != 0 ? "T1" : str, (i2 & 8) != 0 ? "T2" : str2);
    }

    public SingleFeatureGate(RemoteFeature remoteFeature, Weblab weblab, String pilotTreatment, String marketWideTreatment, List<String> additionalMarketwideTreatments) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(pilotTreatment, "pilotTreatment");
        Intrinsics.checkNotNullParameter(marketWideTreatment, "marketWideTreatment");
        Intrinsics.checkNotNullParameter(additionalMarketwideTreatments, "additionalMarketwideTreatments");
        this.pilotSrecon = remoteFeature;
        this.weblab = weblab;
        this.pilotTreatment = pilotTreatment;
        this.marketWideTreatment = marketWideTreatment;
        this.additionalMarketwideTreatments = additionalMarketwideTreatments;
    }

    public /* synthetic */ SingleFeatureGate(RemoteFeature remoteFeature, Weblab weblab, String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteFeature, weblab, (i2 & 4) != 0 ? "T1" : str, (i2 & 8) != 0 ? "T2" : str2, (i2 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    @Override // com.amazon.rabbit.android.data.featuregating.FeatureGate
    public boolean isEnabled(RemoteConfigFacade remoteConfigFacade, WeblabManager weblabManager) {
        RemoteFeature remoteFeature;
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        String treatment = weblabManager.getTreatment(this.weblab);
        if (Intrinsics.areEqual(treatment, this.marketWideTreatment) || this.additionalMarketwideTreatments.contains(treatment)) {
            return true;
        }
        if (!Intrinsics.areEqual(treatment, this.pilotTreatment) || (remoteFeature = this.pilotSrecon) == null) {
            return false;
        }
        return remoteConfigFacade.isFeatureEnabled(remoteFeature);
    }
}
