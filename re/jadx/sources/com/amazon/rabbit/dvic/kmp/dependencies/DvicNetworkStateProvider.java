package com.amazon.rabbit.dvic.kmp.dependencies;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DvicNetworkStateProvider.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\nJ\b\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicNetworkStateProvider;", "", "cellularDataState", "Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicNetworkStateProvider$NetworkState;", "getCellularDataState", "()Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicNetworkStateProvider$NetworkState;", "wifiState", "getWifiState", "hasDataConnectivity", "", "NetworkState", "dvic-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DvicNetworkStateProvider {

    /* JADX INFO: compiled from: DvicNetworkStateProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/dependencies/DvicNetworkStateProvider$NetworkState;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "UNKNOWN", "dvic-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum NetworkState {
        ENABLED,
        DISABLED,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<NetworkState> getEntries() {
            return $ENTRIES;
        }
    }

    NetworkState getCellularDataState();

    NetworkState getWifiState();

    boolean hasDataConnectivity();
}
