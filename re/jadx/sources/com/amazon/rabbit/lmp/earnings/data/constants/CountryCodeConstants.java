package com.amazon.rabbit.lmp.earnings.data.constants;

import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CountryCodeConstants.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/data/constants/CountryCodeConstants;", "", "<init>", "()V", "CountryCode", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountryCodeConstants {

    /* JADX INFO: compiled from: CountryCodeConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/data/constants/CountryCodeConstants$CountryCode;", "", "<init>", "(Ljava/lang/String;I)V", "US", "GB", "MX", "JP", IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE, "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CountryCode {
        US,
        GB,
        MX,
        JP,
        IN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CountryCode> getEntries() {
            return $ENTRIES;
        }
    }
}
