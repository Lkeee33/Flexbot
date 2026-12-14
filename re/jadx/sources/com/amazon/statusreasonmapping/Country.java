package com.amazon.statusreasonmapping;

import com.amazon.rabbit.android.accessinformation.citibox.CitiboxBleTimeline;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Country.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/amazon/statusreasonmapping/Country;", "", "<init>", "(Ljava/lang/String;I)V", "AE", "AT", "AU", "BE", CitiboxBleTimeline.BLE_READY, "CA", "DE", "EG", "ES", "FR", "GB", "IE", IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, "IT", "JP", "MX", "NL", "PR", "PT", "SA", "SG", "TR", "US", "ZA", "ReasonCodeMappingLibJava"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum Country {
    AE,
    AT,
    AU,
    BE,
    BR,
    CA,
    DE,
    EG,
    ES,
    FR,
    GB,
    IE,
    IN,
    IT,
    JP,
    MX,
    NL,
    PR,
    PT,
    SA,
    SG,
    TR,
    US,
    ZA;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<Country> getEntries() {
        return $ENTRIES;
    }
}
