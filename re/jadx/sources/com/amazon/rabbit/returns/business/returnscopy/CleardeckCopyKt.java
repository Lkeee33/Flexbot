package com.amazon.rabbit.returns.business.returnscopy;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.rabbit.returns.R;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CleardeckCopy.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a0\u0010\u0005\u001a\u00020\u0006*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006H\u0000\u001a\f\u0010\f\u001a\u00020\r*\u00020\u0002H\u0000¨\u0006\u000e"}, d2 = {"usesCleardeckCopy", "", "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "endOfRouteSummaryCopy", "Lcom/amazon/rabbit/returns/business/returnscopy/EndOfRouteSummaryCopy;", "policyString", "", "getString", "Lkotlin/Function1;", "", "allowsReturnLater", "legacyReturnLaterPolicy", "returnLaterCopy", "Lcom/amazon/rabbit/returns/business/returnscopy/ReturnLaterCopy;", "RabbitReturns-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CleardeckCopyKt {
    public static final EndOfRouteSummaryCopy endOfRouteSummaryCopy(ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(returnsVersion, "<this>");
        return usesCleardeckCopy(returnsVersion) ? new EndOfRouteSummaryCopy(R.string.cleardeck_return_packages_from_previous_route, R.string.cleardeck_return_standing_warning, R.plurals.cleardeck_packages_to_return_count, R.string.cleardeck_already_returned_packages, R.string.cleardeck_already_returned_instructions, true) : new EndOfRouteSummaryCopy(R.string.return_items_from_previous_route, R.string.standings_may_be_affected_when_fail_to_return_undelivered_packages, R.plurals.items_to_return_package_count, R.string.already_returned_packages, R.string.already_returned_instructions, false);
    }

    public static final String policyString(EndOfRouteSummaryCopy endOfRouteSummaryCopy, Function1<? super Integer, String> getString, boolean z2, String legacyReturnLaterPolicy) {
        Intrinsics.checkNotNullParameter(endOfRouteSummaryCopy, "<this>");
        Intrinsics.checkNotNullParameter(getString, "getString");
        Intrinsics.checkNotNullParameter(legacyReturnLaterPolicy, "legacyReturnLaterPolicy");
        if (!endOfRouteSummaryCopy.getUseCleardeckPolicy()) {
            String strInvoke = getString.invoke(Integer.valueOf(R.string.return_policy_if_you_have_any_undelivered_packages));
            return ((Object) strInvoke) + (z2 ? TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("\n\n", legacyReturnLaterPolicy) : "");
        }
        return ((Object) getString.invoke(Integer.valueOf(R.string.cleardeck_return_policy_body))) + "\n\n" + ((Object) getString.invoke(Integer.valueOf(R.string.cleardeck_station_closed_bin_instructions)));
    }

    public static final ReturnLaterCopy returnLaterCopy(ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(returnsVersion, "<this>");
        return usesCleardeckCopy(returnsVersion) ? new ReturnLaterCopy(R.string.cleardeck_return_later_eligibility_warning, R.string.cleardeck_already_returned_packages, R.string.cleardeck_already_returned_instructions) : new ReturnLaterCopy(R.string.return_later_view_body_text_for_eligibility_to_deliver_with_amazon_flex, R.string.already_returned_packages, R.string.already_returned_instructions);
    }

    public static final boolean usesCleardeckCopy(ReturnsVersion returnsVersion) {
        Intrinsics.checkNotNullParameter(returnsVersion, "<this>");
        ReturnsVersion.Companion companion = ReturnsVersion.INSTANCE;
        return (companion.versionIsZazu(returnsVersion) || companion.versionIsRevyBackhaul(returnsVersion)) ? false : true;
    }
}
