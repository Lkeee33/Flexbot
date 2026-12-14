package com.amazon.rabbit.android.accessinformation.ftux;

import androidx.annotation.DrawableRes;
import androidx.compose.material3.ColorSchemeKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: FtuxIllustrationProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058AX\u0080\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/ftux/FtuxIllustrationProvider;", "", "<init>", "()V", "defaultAccessPointIllustration", "", "getDefaultAccessPointIllustration$RabbitAndroidAccessInformation_release", "()I", "defaultAccessPointIllustration$delegate", "Lkotlin/Lazy;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FtuxIllustrationProvider {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: defaultAccessPointIllustration$delegate, reason: from kotlin metadata */
    private final Lazy defaultAccessPointIllustration;

    public FtuxIllustrationProvider() {
        DaggerAndroid.inject(this);
        this.defaultAccessPointIllustration = LazyKt.lazy(new ColorSchemeKt$$ExternalSyntheticLambda1(5));
    }

    @DrawableRes
    public final int getDefaultAccessPointIllustration$RabbitAndroidAccessInformation_release() {
        return ((Number) this.defaultAccessPointIllustration.getValue()).intValue();
    }
}
