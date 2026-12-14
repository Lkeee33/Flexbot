package com.amazon.rabbitjj.locationProvider;

import com.amazon.location.interfaces.provider.LocationProviderSource;
import com.amazon.rabbitjj.jackjack.JackJackConnectionRepositoryImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LocationProviderSourceType.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbitjj/locationProvider/LocationProviderSourceType;", "", "providerName", "", "providerQuality", "Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;)V", "getProviderName", "()Ljava/lang/String;", "getProviderQuality", "()Lcom/amazon/location/interfaces/provider/LocationProviderSource$Quality;", "JACKJACK", "BUNNY", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LocationProviderSourceType {
    JACKJACK(JackJackConnectionRepositoryImpl.deviceType, LocationProviderSource.Quality.HIGH),
    BUNNY("Bunny", LocationProviderSource.Quality.MED);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String providerName;
    private final LocationProviderSource.Quality providerQuality;

    LocationProviderSourceType(String str, LocationProviderSource.Quality quality) {
        this.providerName = str;
        this.providerQuality = quality;
    }

    public static EnumEntries<LocationProviderSourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final LocationProviderSource.Quality getProviderQuality() {
        return this.providerQuality;
    }
}
