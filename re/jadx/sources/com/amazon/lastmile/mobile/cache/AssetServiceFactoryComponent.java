package com.amazon.lastmile.mobile.cache;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.amazon.lastmile.mobile.data.driver.SqlDriverFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.files.PathsJvmKt;

/* JADX INFO: compiled from: AssetServiceFactoryComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0017¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/cache/AssetServiceFactoryComponent;", "", "providesAssetServiceFactory", "Lcom/amazon/lastmile/mobile/cache/AssetServiceFactory;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "driverFactory", "Lcom/amazon/lastmile/mobile/data/driver/SqlDriverFactory;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AssetServiceFactoryComponent {

    /* JADX INFO: compiled from: AssetServiceFactoryComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AssetServiceFactory providesAssetServiceFactory(AssetServiceFactoryComponent assetServiceFactoryComponent, Application application, SqlDriverFactory driverFactory) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(driverFactory, "driverFactory");
            return AssetServiceFactoryComponent.super.providesAssetServiceFactory(application, driverFactory);
        }
    }

    default AssetServiceFactory providesAssetServiceFactory(Application application, SqlDriverFactory driverFactory) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(driverFactory, "driverFactory");
        String path = application.getFilesDir().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return new RealAssetServiceFactory(PathsJvmKt.Path(path), driverFactory, null, 4, null);
    }
}
