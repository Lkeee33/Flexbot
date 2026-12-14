package com.amazon.location.interfaces.provider;

import com.amazon.location.model.Location;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: LocationProviderSource.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0012\u0013R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/provider/LocationProviderSource;", "", "providerName", "", "getProviderName", "()Ljava/lang/String;", "providerQuality", "Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;", "getProviderQuality", "()Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;", "locationFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/location/model/Location;", "getLocationFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "status", "Lcom/amazon/location/interfaces/provider/LocationProviderSource$Status;", "getStatus", "Quality", "Status", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationProviderSource {

    /* JADX INFO: compiled from: LocationProviderSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;", "", "<init>", "(Ljava/lang/String;I)V", "LOWEST", "LOW", "MED", EarningsConstants.PRIORITY_HIGH, "HIGHEST", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Quality {
        LOWEST,
        LOW,
        MED,
        HIGH,
        HIGHEST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Quality> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: LocationProviderSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/location/interfaces/provider/LocationProviderSource$Status;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Status {
        ENABLED,
        DISABLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    SharedFlow<Location> getLocationFlow();

    String getProviderName();

    Quality getProviderQuality();

    SharedFlow<Status> getStatus();
}
