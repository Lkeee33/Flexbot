package com.amazon.rabbit.android.accessinformation.accessdialog.modal;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.R;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailRdsModalFactory;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailRdsModalListener;
import com.amazon.rds.bottomsheet.RDSBottomSheet$$ExternalSyntheticLambda2;
import com.amazon.rds.buttonlayout.RDSButtonLayout;
import com.amazon.rds.modal.RDSModal;
import com.amazon.rds.modal.RDSModalContentView;
import com.amazon.rds.modal.RDSModalFooterView;
import com.facebook.imagepipeline.core.ImagePipelineExperiments$Builder$$ExternalSyntheticLambda30;
import java.util.Calendar;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursGuardrailRdsModalFactoryImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/modal/BusinessHoursGuardrailRdsModalFactoryImpl;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailRdsModalFactory;", "<init>", "()V", "create", "Lcom/amazon/rds/modal/RDSModal;", "context", "Landroid/content/Context;", "contract", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailContract;", "listener", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailRdsModalListener;", "getContentView", "Lcom/amazon/rds/modal/RDSModalContentView;", "getFooterView", "Lcom/amazon/rds/modal/RDSModalFooterView;", "modal", "formatTime", "", "minuteOfDay", "", "Companion", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BusinessHoursGuardrailRdsModalFactoryImpl implements BusinessHoursGuardrailRdsModalFactory {
    public static final int $stable = 0;
    private static final int MINUTES_PER_HOUR = 60;

    @Inject
    public BusinessHoursGuardrailRdsModalFactoryImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$0$0(BusinessHoursGuardrailRdsModalListener businessHoursGuardrailRdsModalListener, BusinessHoursGuardrailContract businessHoursGuardrailContract) {
        businessHoursGuardrailRdsModalListener.onAcknowledge(businessHoursGuardrailContract);
        return Unit.INSTANCE;
    }

    private final String formatTime(Context context, int minuteOfDay) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, minuteOfDay / 60);
        calendar.set(12, minuteOfDay % 60);
        String str = DateFormat.getTimeFormat(context).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final RDSModalContentView getContentView(Context context, BusinessHoursGuardrailContract contract) {
        RDSModalContentView rDSModalContentView = new RDSModalContentView(context);
        if (contract instanceof BusinessHoursGuardrailContract.ClosedAllDay) {
            AppLaunchChecker$$ExternalSyntheticOutline0.m(context, R.string.secure_access_guardrail_outside_business_hours_closed_title, "getString(...)", rDSModalContentView);
            String string = context.getString(R.string.secure_access_guardrail_outside_business_hours_closed_body);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            rDSModalContentView.setBody(string);
            return rDSModalContentView;
        }
        if (!(contract instanceof BusinessHoursGuardrailContract.OutsideHours)) {
            throw new NoWhenBranchMatchedException();
        }
        AppLaunchChecker$$ExternalSyntheticOutline0.m(context, R.string.secure_access_guardrail_outside_business_hours_title, "getString(...)", rDSModalContentView);
        BusinessHoursGuardrailContract.OutsideHours outsideHours = (BusinessHoursGuardrailContract.OutsideHours) contract;
        String string2 = context.getString(R.string.secure_access_guardrail_outside_business_hours_body, formatTime(context, outsideHours.getOpenMinuteOfDay()), formatTime(context, outsideHours.getCloseMinuteOfDay()));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        rDSModalContentView.setBody(string2);
        return rDSModalContentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final RDSModalFooterView getFooterView(Context context, RDSModal modal) {
        RDSModalFooterView rDSModalFooterView = new RDSModalFooterView(context, null, 2, 0 == true ? 1 : 0);
        RDSButtonLayout rDSButtonLayout = new RDSButtonLayout(context, null, 0, false, false, null, null, false, null, 510, null);
        String string = context.getString(R.string.secure_access_guardrail_outside_business_hours_button_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rDSButtonLayout.setPrimaryButtonText(string);
        rDSButtonLayout.setPrimaryButtonOnClickListener(new RDSBottomSheet$$ExternalSyntheticLambda2(modal, 1));
        rDSModalFooterView.setButtonLayout(rDSButtonLayout);
        return rDSModalFooterView;
    }

    @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailRdsModalFactory
    public RDSModal create(Context context, BusinessHoursGuardrailContract contract, BusinessHoursGuardrailRdsModalListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RDSModal rDSModal = new RDSModal(context);
        rDSModal.setType(RDSModal.Type.BASE);
        rDSModal.showCloseButton(true);
        rDSModal.showFooter(true);
        rDSModal.setOnDismissDelegate(new ImagePipelineExperiments$Builder$$ExternalSyntheticLambda30(1, listener, contract));
        rDSModal.setContentView(getContentView(context, contract));
        rDSModal.setFooterView(getFooterView(context, rDSModal));
        return rDSModal;
    }
}
