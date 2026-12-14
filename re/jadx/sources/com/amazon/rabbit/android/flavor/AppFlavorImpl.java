package com.amazon.rabbit.android.flavor;

import android.app.Application;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import com.amazon.lastmile.mobile.analytics.AppAnalyticsFlavorProvider;
import com.amazon.rabbit.android.RabbitFlavor;
import com.amazon.rabbit.platform.properties.AppProperties;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: AppFlavorImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\nH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/flavor/AppFlavorImpl;", "Lcom/amazon/rabbit/android/flavor/AppFlavor;", "Lcom/amazon/lastmile/mobile/analytics/AppAnalyticsFlavorProvider;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "appProperties", "Lcom/amazon/rabbit/platform/properties/AppProperties;", "<init>", "(Landroid/app/Application;Lcom/amazon/rabbit/platform/properties/AppProperties;)V", "value", "Lcom/amazon/rabbit/android/RabbitFlavor;", "currentFlavor", "getCurrentFlavor", "()Lcom/amazon/rabbit/android/RabbitFlavor;", "isProdFlavor", "", "restoreCurrentFlavor", "", "setCurrentFlavor", "flavor", "getDefaultFlavor", "Lcom/amazon/lastmile/mobile/analytics/AppAnalyticsFlavorProvider$Flavor;", "getFlavor", "()Lcom/amazon/lastmile/mobile/analytics/AppAnalyticsFlavorProvider$Flavor;", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppFlavorImpl implements AppFlavor, AppAnalyticsFlavorProvider {
    private static final String FLAVOR_ORDINAL = "flavorOrdinal";
    private static final String RABBIT_FLAVOR = "RabbitFlavor";
    private final AppProperties appProperties;
    private final Application application;
    private RabbitFlavor currentFlavor;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AppFlavorImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RabbitFlavor.values().length];
            try {
                iArr[RabbitFlavor.PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RabbitFlavor.GAMMA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RabbitFlavor.BETA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RabbitFlavor.DEVICEFARM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public AppFlavorImpl(Application application, AppProperties appProperties) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appProperties, "appProperties");
        this.application = application;
        this.appProperties = appProperties;
        this.currentFlavor = getDefaultFlavor();
    }

    private final RabbitFlavor getDefaultFlavor() {
        return StringsKt__StringsJVMKt.endsWith$default(this.appProperties.getFlavor(), "All", false, 2, null) ? RabbitFlavor.GAMMA : RabbitFlavor.PROD;
    }

    @Override // com.amazon.rabbit.android.flavor.AppFlavor
    public RabbitFlavor getCurrentFlavor() {
        return this.currentFlavor;
    }

    @Override // com.amazon.lastmile.mobile.analytics.AppAnalyticsFlavorProvider
    public AppAnalyticsFlavorProvider.Flavor getFlavor() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[getCurrentFlavor().ordinal()];
        if (i2 == 1) {
            return AppAnalyticsFlavorProvider.Flavor.PROD;
        }
        if (i2 != 2 && i2 != 3 && i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return AppAnalyticsFlavorProvider.Flavor.GAMMA;
    }

    @Override // com.amazon.rabbit.android.flavor.AppFlavor
    public boolean isProdFlavor() {
        return getCurrentFlavor() == RabbitFlavor.PROD;
    }

    @Override // com.amazon.rabbit.android.flavor.AppFlavor
    public void restoreCurrentFlavor() {
        this.currentFlavor = RabbitFlavor.values()[this.application.getSharedPreferences(RABBIT_FLAVOR, 0).getInt(FLAVOR_ORDINAL, getCurrentFlavor().ordinal())];
    }

    @Override // com.amazon.rabbit.android.flavor.AppFlavor
    public void setCurrentFlavor(RabbitFlavor flavor) {
        Intrinsics.checkNotNullParameter(flavor, "flavor");
        this.application.getSharedPreferences(RABBIT_FLAVOR, 0).edit().putInt(FLAVOR_ORDINAL, flavor.ordinal()).apply();
        this.currentFlavor = flavor;
    }
}
