package com.amazon.rabbit.android.payments.sdk.util;

import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MposValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/util/MposValidator;", "", "<init>", "()V", "Companion", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MposValidator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MposValidator.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0006\u0010\u000e\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/util/MposValidator$Companion;", "", "<init>", "()V", "isMposResultDownloadSuccess", "", "resultCode", "", "isMposRequestCodeInitDevice", "isMposRequestCodeGetTxnList", "getMposCountries", "", "", "getMposSignatureRequiredCountries", "isMposResponseSuccess", "isMposNotInitialized", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getMposCountries() {
            ImmutableSet immutableSetOf = ImmutableSet.of(IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE);
            Intrinsics.checkNotNullExpressionValue(immutableSetOf, "of(...)");
            return immutableSetOf;
        }

        public final Set<String> getMposSignatureRequiredCountries() {
            ImmutableSet immutableSetOf = ImmutableSet.of();
            Intrinsics.checkNotNullExpressionValue(immutableSetOf, "of(...)");
            return immutableSetOf;
        }

        public final boolean isMposNotInitialized(String resultCode) {
            Intrinsics.checkNotNullParameter(resultCode, "resultCode");
            return Intrinsics.areEqual(resultCode, EzetapConstants.ERROR_CODE_NOT_INITIALIZE);
        }

        public final boolean isMposRequestCodeGetTxnList(int resultCode) {
            return resultCode == 2005;
        }

        public final boolean isMposRequestCodeInitDevice(int resultCode) {
            return resultCode == 3004;
        }

        public final String isMposResponseSuccess() {
            return "response";
        }

        public final boolean isMposResultDownloadSuccess(int resultCode) {
            return resultCode == 4003;
        }
    }
}
