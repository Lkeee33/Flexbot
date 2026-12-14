package com.amazon.lastmile.mobile.data.driver;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.amazon.lastmile.mobile.security.KeyManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SqlDriverFactoryComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0017¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/data/driver/SqlDriverFactoryComponent;", "", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Lcom/amazon/lastmile/mobile/security/KeyManager;", "keyManager", "", "", "Lcom/amazon/lastmile/mobile/data/driver/DatabaseConfig;", "schemaRegistry", "Lcom/amazon/lastmile/mobile/data/driver/SqlDriverFactory;", "providesSqlDriverFactory", "(Landroid/app/Application;Lcom/amazon/lastmile/mobile/security/KeyManager;Ljava/util/Map;)Lcom/amazon/lastmile/mobile/data/driver/SqlDriverFactory;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SqlDriverFactoryComponent {

    /* JADX INFO: compiled from: SqlDriverFactoryComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static SqlDriverFactory providesSqlDriverFactory(SqlDriverFactoryComponent sqlDriverFactoryComponent, Application application, KeyManager keyManager, Map<String, DatabaseConfig> schemaRegistry) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(keyManager, "keyManager");
            Intrinsics.checkNotNullParameter(schemaRegistry, "schemaRegistry");
            return SqlDriverFactoryComponent.super.providesSqlDriverFactory(application, keyManager, schemaRegistry);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ SqlDriverFactory providesSqlDriverFactory$default(SqlDriverFactoryComponent sqlDriverFactoryComponent, Application application, KeyManager keyManager, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: providesSqlDriverFactory");
        }
        if ((i2 & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        return sqlDriverFactoryComponent.providesSqlDriverFactory(application, keyManager, map);
    }

    default SqlDriverFactory providesSqlDriverFactory(Application application, KeyManager keyManager, Map<String, DatabaseConfig> schemaRegistry) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(keyManager, "keyManager");
        Intrinsics.checkNotNullParameter(schemaRegistry, "schemaRegistry");
        return new SqlDriverFactoryAndroid(application, keyManager, schemaRegistry);
    }
}
