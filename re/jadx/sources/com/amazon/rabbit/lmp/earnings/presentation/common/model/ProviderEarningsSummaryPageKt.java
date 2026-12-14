package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import com.amazon.rabbit.lmp.earnings.data.constants.CountryCodeConstants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: ProviderEarningsSummaryPage.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"COUNTRIES_PREFERING_CURRENT_BALANCE_NAMING", "", "", "getCOUNTRIES_PREFERING_CURRENT_BALANCE_NAMING", "()Ljava/util/Set;", "COUNTRIES_PREFERRING_AVAILABLE_BALANCE_NAMING", "getCOUNTRIES_PREFERRING_AVAILABLE_BALANCE_NAMING", "LMPEarningsViewAndroidLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ProviderEarningsSummaryPageKt {
    private static final Set<String> COUNTRIES_PREFERING_CURRENT_BALANCE_NAMING = SetsKt__SetsJVMKt.setOf(CountryCodeConstants.CountryCode.US.toString());
    private static final Set<String> COUNTRIES_PREFERRING_AVAILABLE_BALANCE_NAMING = SetsKt__SetsKt.setOf((Object[]) new String[]{CountryCodeConstants.CountryCode.IN.toString(), CountryCodeConstants.CountryCode.GB.toString()});

    public static final Set<String> getCOUNTRIES_PREFERING_CURRENT_BALANCE_NAMING() {
        return COUNTRIES_PREFERING_CURRENT_BALANCE_NAMING;
    }

    public static final Set<String> getCOUNTRIES_PREFERRING_AVAILABLE_BALANCE_NAMING() {
        return COUNTRIES_PREFERRING_AVAILABLE_BALANCE_NAMING;
    }
}
