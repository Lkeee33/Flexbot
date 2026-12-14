package com.amazon.rabbit.dvic.kmp.impl.util;

import com.amazon.lastmile.mobile.http.config.Country;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CountryProvider.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/util/CountryProvider;", "", "country", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/lastmile/mobile/http/config/Country;", "getCountry", "()Lkotlinx/coroutines/flow/StateFlow;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CountryProvider {
    StateFlow<Country> getCountry();
}
