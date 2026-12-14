package com.amazon.rabbit.android.helper;

import android.view.ViewGroup;
import com.amazon.flex.scheduling.offers.offerlist.presentation.OfferDetailsResultToasts;
import com.amazon.rabbit.android.data.pinInput.RetriggerOtpDetails;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class RetriggerOtpHelper$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ RetriggerOtpHelper$$ExternalSyntheticLambda0(OfferDetailsResultToasts offerDetailsResultToasts, ViewGroup viewGroup, String str) {
        this.f$0 = offerDetailsResultToasts;
        this.f$2 = viewGroup;
        this.f$1 = str;
    }

    public /* synthetic */ RetriggerOtpHelper$$ExternalSyntheticLambda0(RetriggerOtpHelper retriggerOtpHelper, String str, RetriggerOtpDetails retriggerOtpDetails) {
        this.f$0 = retriggerOtpHelper;
        this.f$1 = str;
        this.f$2 = retriggerOtpDetails;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return RetriggerOtpHelper.uploadRetriggerOtpEvent$lambda$0((RetriggerOtpHelper) this.f$0, this.f$1, (RetriggerOtpDetails) this.f$2);
            default:
                return OfferDetailsResultToasts.showFailure$lambda$1$0$1((OfferDetailsResultToasts) this.f$0, (ViewGroup) this.f$2, this.f$1);
        }
    }
}
