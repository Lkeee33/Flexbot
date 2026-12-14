package com.amazon.rabbit.android.app.platform;

import com.amazon.lastmile.itinerary.models.sql.ItineraryDatabase;
import com.amazon.lastmile.mobile.data.driver.DatabaseConfig;
import com.amazon.rabbit.android.data.simpleData.dao.RabbitEncryptedDatabase;
import com.amazon.rabbit.android.data.simpleData.dao.SimpleStoreSchema;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: DatabaseComponent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0017J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/DatabaseComponent;", "", "provideItineraryDatabaseConfig", "Lkotlin/Pair;", "", "Lcom/amazon/lastmile/mobile/data/driver/DatabaseConfig;", "provideSimpleStoreDatabaseConfig", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DatabaseComponent {

    /* JADX INFO: compiled from: DatabaseComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Pair<String, DatabaseConfig> provideItineraryDatabaseConfig(DatabaseComponent databaseComponent) {
            return DatabaseComponent.super.provideItineraryDatabaseConfig();
        }

        @Deprecated
        public static Pair<String, DatabaseConfig> provideSimpleStoreDatabaseConfig(DatabaseComponent databaseComponent) {
            return DatabaseComponent.super.provideSimpleStoreDatabaseConfig();
        }
    }

    default Pair<String, DatabaseConfig> provideItineraryDatabaseConfig() {
        return TuplesKt.to("ItineraryDatabase", new DatabaseConfig(ItineraryDatabase.INSTANCE.getSchema(), true));
    }

    default Pair<String, DatabaseConfig> provideSimpleStoreDatabaseConfig() {
        return TuplesKt.to(RabbitEncryptedDatabase.DATABASE_NAME, new DatabaseConfig(SimpleStoreSchema.INSTANCE, true));
    }
}
