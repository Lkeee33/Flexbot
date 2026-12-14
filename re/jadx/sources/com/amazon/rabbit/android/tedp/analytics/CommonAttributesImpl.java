package com.amazon.rabbit.android.tedp.analytics;

import android.app.Application;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import com.amazon.lastmile.mobile.analytics.common.CommonAttributes;
import com.amazon.lastmile.mobile.analytics.common.CommonEvent;
import com.amazon.rabbit.platform.properties.AppProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonAttributesImpl.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/tedp/analytics/CommonAttributesImpl;", "Lcom/amazon/lastmile/mobile/analytics/common/CommonAttributes;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "appProperties", "Lcom/amazon/rabbit/platform/properties/AppProperties;", "<init>", "(Landroid/app/Application;Lcom/amazon/rabbit/platform/properties/AppProperties;)V", "commonEvent", "Lcom/amazon/lastmile/mobile/analytics/common/CommonEvent;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CommonAttributesImpl implements CommonAttributes {
    public static final int $stable = 8;
    private final AppProperties appProperties;
    private final Application application;

    public CommonAttributesImpl(Application application, AppProperties appProperties) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appProperties, "appProperties");
        this.application = application;
        this.appProperties = appProperties;
    }

    @Override // com.amazon.lastmile.mobile.analytics.common.CommonAttributes
    public CommonEvent commonEvent() {
        String packageName = this.application.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return new CommonEvent(packageName, this.appProperties.getVersionName(), (String) null, 4, (DefaultConstructorMarker) null);
    }
}
