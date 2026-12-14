package com.withpersona.sdk2.inquiry.internal;

import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.scope.Scope$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: InquiryWorkflow.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"com/withpersona/sdk2/inquiry/internal/InquiryWorkflow$Screen", "", "<init>", "()V", "InquiryLoadingScreen", "Lcom/withpersona/sdk2/inquiry/internal/InquiryWorkflow$Screen$InquiryLoadingScreen;", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class InquiryWorkflow$Screen {

    /* JADX INFO: compiled from: InquiryWorkflow.kt */
    public static final class InquiryLoadingScreen extends InquiryWorkflow$Screen {
        public final Scope$$ExternalSyntheticLambda0 onBack;
        public final StepStyle styles;
        public final boolean useBasicSpinner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InquiryLoadingScreen(StepStyle stepStyle, boolean z2, Scope$$ExternalSyntheticLambda0 onBack) {
            super(0);
            Intrinsics.checkNotNullParameter(onBack, "onBack");
            this.styles = stepStyle;
            this.useBasicSpinner = z2;
            this.onBack = onBack;
        }
    }

    private InquiryWorkflow$Screen() {
    }

    public /* synthetic */ InquiryWorkflow$Screen(int i2) {
        this();
    }
}
