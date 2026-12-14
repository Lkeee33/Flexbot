package com.amazon.rabbit.remoteconfig.di;

import com.amazon.lastmile.mobile.data.driver.DatabaseConfig;
import com.amazon.rabbit.remoteconfig.dao.AppConfigCache;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: RemoteConfigProviders.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/di/RemoteConfigDatabaseRegistration;", "", "provideAppConfigCacheDatabaseConfig", "Lkotlin/Pair;", "", "Lcom/amazon/lastmile/mobile/data/driver/DatabaseConfig;", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RemoteConfigDatabaseRegistration {

    /* JADX INFO: compiled from: RemoteConfigProviders.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Pair<String, DatabaseConfig> provideAppConfigCacheDatabaseConfig(RemoteConfigDatabaseRegistration remoteConfigDatabaseRegistration) {
            return RemoteConfigDatabaseRegistration.super.provideAppConfigCacheDatabaseConfig();
        }
    }

    default Pair<String, DatabaseConfig> provideAppConfigCacheDatabaseConfig() {
        return TuplesKt.to("AppConfigCache", new DatabaseConfig(AppConfigCache.INSTANCE.getSchema(), false));
    }
}
