package com.amazon.rabbit.android.inappreporting.domain;

import com.amazon.rabbit.android.inappreporting.api.reporting.SubmitFailureReason;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MissingCartFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\fH&J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0015H&J\b\u0010\u0017\u001a\u00020\u0015H&J\b\u0010\u0018\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/MissingCartFlow;", "", "title", "", "getTitle", "()Ljava/lang/String;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/android/inappreporting/domain/FlowState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "selectOption", "", "optionId", "onSubmitSucceeded", "onSubmitFailed", "reason", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/SubmitFailureReason;", "isFinished", "", "finishOutcome", "Lcom/amazon/rabbit/android/inappreporting/domain/SessionOutcome;", "dismissOutcome", "reportOutcome", "currentStep", "Companion", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MissingCartFlow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String FLOW_ID = "missing_cart";
    public static final String OPTION_CART_FOUND = "cart_found";
    public static final String OPTION_CART_NOT_HERE = "cart_not_here";
    public static final String OPTION_CLOSE = "close";
    public static final String OPTION_SCAN_ANOTHER = "scan_another";
    public static final String OPTION_TRY_AGAIN = "try_again";
    public static final String REPORT_SCHEMA_VERSION = "1.0";

    /* JADX INFO: compiled from: MissingCartFlow.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/MissingCartFlow$Companion;", "", "<init>", "()V", "FLOW_ID", "", "REPORT_SCHEMA_VERSION", "OPTION_SCAN_ANOTHER", "OPTION_CART_FOUND", "OPTION_CART_NOT_HERE", "OPTION_TRY_AGAIN", "OPTION_CLOSE", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String FLOW_ID = "missing_cart";
        public static final String OPTION_CART_FOUND = "cart_found";
        public static final String OPTION_CART_NOT_HERE = "cart_not_here";
        public static final String OPTION_CLOSE = "close";
        public static final String OPTION_SCAN_ANOTHER = "scan_another";
        public static final String OPTION_TRY_AGAIN = "try_again";
        public static final String REPORT_SCHEMA_VERSION = "1.0";

        private Companion() {
        }
    }

    String currentStep();

    SessionOutcome dismissOutcome();

    SessionOutcome finishOutcome();

    StateFlow<FlowState> getState();

    String getTitle();

    boolean isFinished();

    void onSubmitFailed(SubmitFailureReason reason);

    void onSubmitSucceeded();

    SessionOutcome reportOutcome();

    void selectOption(String optionId);
}
