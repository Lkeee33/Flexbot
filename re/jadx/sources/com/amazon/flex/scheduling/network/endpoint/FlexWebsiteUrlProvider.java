package com.amazon.flex.scheduling.network.endpoint;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlexWebsiteUrlProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/flex/scheduling/network/endpoint/FlexWebsiteUrlProvider;", "", "<init>", "()V", "getFlexFaqUrl", "", "countryCode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FlexWebsiteUrlProvider {
    public static final int $stable = 0;
    public static final FlexWebsiteUrlProvider INSTANCE = new FlexWebsiteUrlProvider();

    private FlexWebsiteUrlProvider() {
    }

    public final String getFlexFaqUrl(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        int iHashCode = countryCode.hashCode();
        if (iHashCode != 2100) {
            if (iHashCode != 2142) {
                if (iHashCode != 2267) {
                    if (iHashCode != 2341) {
                        if (iHashCode != 2374) {
                            if (iHashCode != 2475) {
                                if (iHashCode != 2644) {
                                    if (iHashCode == 2718 && countryCode.equals("US")) {
                                        return "https://flex.amazon.com/faq";
                                    }
                                } else if (countryCode.equals("SG")) {
                                    return "https://flex.amazon.com.sg/faq";
                                }
                            } else if (countryCode.equals("MX")) {
                                return "https://flex.amazon.com.mx/faq";
                            }
                        } else if (countryCode.equals("JP")) {
                            return "https://flex.amazon.co.jp/faq";
                        }
                    } else if (countryCode.equals(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE)) {
                        return "https://flex.amazon.in/faq";
                    }
                } else if (countryCode.equals("GB")) {
                    return "https://flex.amazon.co.uk/faq";
                }
            } else if (countryCode.equals("CA")) {
                return "https://flex.amazon.ca/faq";
            }
        } else if (countryCode.equals("AU")) {
            return "https://flex.amazon.com.au/faq";
        }
        TextInclusionStrategy$Companion$$ExternalSyntheticLambda0.m("Country code of ", countryCode, " not handled. Returning default", (Throwable) null, "FlexWebsiteUrlProvider");
        return null;
    }
}
