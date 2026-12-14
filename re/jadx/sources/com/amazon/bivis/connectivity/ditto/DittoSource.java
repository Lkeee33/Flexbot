package com.amazon.bivis.connectivity.ditto;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DittoSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoSource;", "", RabbitGeoStudioLaunchContext.MEDIA_BACKEND_HOST, "Lcom/amazon/bivis/connectivity/ditto/DittoSource$Host;", "getHost", "()Lcom/amazon/bivis/connectivity/ditto/DittoSource$Host;", "Host", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DittoSource {

    /* JADX INFO: compiled from: DittoSource.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/DittoSource$Host;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BUNNY", "RABBIT", "bivis-connectivity-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Host {
        BUNNY("bunny"),
        RABBIT("rabbit");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        Host(String str) {
            this.value = str;
        }

        public static EnumEntries<Host> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    Host getHost();
}
