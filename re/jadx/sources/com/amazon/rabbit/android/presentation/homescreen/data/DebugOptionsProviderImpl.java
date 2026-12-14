package com.amazon.rabbit.android.presentation.homescreen.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.platform.properties.AppProperties;
import com.amazon.rabbit.widgets.homescreen.data.DebugOptionsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugOptionsProviderImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/homescreen/data/DebugOptionsProviderImpl;", "Lcom/amazon/rabbit/widgets/homescreen/data/DebugOptionsProvider;", "appProperties", "Lcom/amazon/rabbit/platform/properties/AppProperties;", "<init>", "(Lcom/amazon/rabbit/platform/properties/AppProperties;)V", "shouldShowDebugOptionWidget", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DebugOptionsProviderImpl implements DebugOptionsProvider {
    public static final int $stable = 8;
    private final AppProperties appProperties;

    public DebugOptionsProviderImpl(AppProperties appProperties) {
        Intrinsics.checkNotNullParameter(appProperties, "appProperties");
        this.appProperties = appProperties;
    }

    @Override // com.amazon.rabbit.widgets.homescreen.data.DebugOptionsProvider
    public boolean shouldShowDebugOptionWidget() {
        return this.appProperties.getSupportsDebugOptions();
    }
}
