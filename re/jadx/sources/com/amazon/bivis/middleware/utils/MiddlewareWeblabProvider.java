package com.amazon.bivis.middleware.utils;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MiddlewareWeblabProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0005\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/utils/MiddlewareWeblabProvider;", "", "getValue", "", "weblabName", "Weblabs", "RabbitWeblabs", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MiddlewareWeblabProvider {

    /* JADX INFO: compiled from: MiddlewareWeblabProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/bivis/middleware/utils/MiddlewareWeblabProvider$RabbitWeblabs;", "", "weblabName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWeblabName", "()Ljava/lang/String;", "BUNNY_RABBIT_BLUETOOTH_CONNECTION_PRIORITY_HIGH", "RABBIT_RESET_BLUETOOTH_SCANNER_NO_RESULTS", "RABBIT_BUNNY_TRANSMISSION_SPEEDUP", "RABBIT_BUNNY_NON_CONTEMPORARY_SCAN_FILTERING", "TEDP_COMMUNICATIONS_INTEGRATION", "RABBIT_BUNNY_REORDER_MTU_SERVICE_DISCOVERY", "BUNNY_RABBIT_SECURITY_CERTIFICATION", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RabbitWeblabs {
        BUNNY_RABBIT_BLUETOOTH_CONNECTION_PRIORITY_HIGH("BUNNY_RABBIT_BLUETOOTH_CONNECTION_PRIORITY_HIGH_784119"),
        RABBIT_RESET_BLUETOOTH_SCANNER_NO_RESULTS("RABBIT_RESET_BLUETOOTH_SCANNER_NO_RESULTS_663393"),
        RABBIT_BUNNY_TRANSMISSION_SPEEDUP("RABBIT_BUNNY_TRANSMISSION_SPEEDUP_899450"),
        RABBIT_BUNNY_NON_CONTEMPORARY_SCAN_FILTERING("RABBIT_BUNNY_NON_CONTEMPORARY_SCAN_FILTERING_921150"),
        TEDP_COMMUNICATIONS_INTEGRATION("TEDP_RABBIT_BUNNY_INTEGRATION_988550"),
        RABBIT_BUNNY_REORDER_MTU_SERVICE_DISCOVERY("RABBIT_BUNNY_REORDER_MTU_SERVICE_DISCOVERY_1048984"),
        BUNNY_RABBIT_SECURITY_CERTIFICATION("BUNNY_RABBIT_SECURITY_CERTIFICATION_1464963");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String weblabName;

        RabbitWeblabs(String str) {
            this.weblabName = str;
        }

        public static EnumEntries<RabbitWeblabs> getEntries() {
            return $ENTRIES;
        }

        public final String getWeblabName() {
            return this.weblabName;
        }
    }

    /* JADX INFO: compiled from: MiddlewareWeblabProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/bivis/middleware/utils/MiddlewareWeblabProvider$Weblabs;", "", "weblabName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWeblabName", "()Ljava/lang/String;", "Companion", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Weblabs {
        ;

        private static final String[] all;
        private final String weblabName;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MiddlewareWeblabProvider.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/amazon/bivis/middleware/utils/MiddlewareWeblabProvider$Weblabs$Companion;", "", "<init>", "()V", "all", "", "", "getAll", "()[Ljava/lang/String;", "[Ljava/lang/String;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String[] getAll() {
                return Weblabs.all;
            }
        }

        static {
            Weblabs[] weblabsArrValues = values();
            ArrayList arrayList = new ArrayList(weblabsArrValues.length);
            for (Weblabs weblabs : weblabsArrValues) {
                arrayList.add(weblabs.weblabName);
            }
            all = (String[]) arrayList.toArray(new String[0]);
        }

        Weblabs(String str) {
            this.weblabName = str;
        }

        public static EnumEntries<Weblabs> getEntries() {
            return $ENTRIES;
        }

        public final String getWeblabName() {
            return this.weblabName;
        }
    }

    String getValue(String weblabName);
}
