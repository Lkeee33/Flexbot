package com.amazon.flex.scheduling.reservations.workschedule.presentation;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.data.ApplicationIntentsProvider;
import com.amazon.flex.scheduling.reservations.workschedule.data.SubstitutionStatusAlert;
import com.amazon.meridian.alert.MeridianAlert;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSSubstitutionAlertConfigurator.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/reservations/workschedule/presentation/RDSSubstitutionAlertConfigurator;", "Lcom/amazon/flex/scheduling/reservations/workschedule/presentation/ScheduleSubstitutionAlertConfigurator;", "Lcom/amazon/meridian/alert/MeridianAlert;", "applicationIntentsProvider", "Lcom/amazon/flex/scheduling/data/ApplicationIntentsProvider;", "<init>", "(Lcom/amazon/flex/scheduling/data/ApplicationIntentsProvider;)V", "getApplicationIntentsProvider", "()Lcom/amazon/flex/scheduling/data/ApplicationIntentsProvider;", "configureForStatus", "", "view", "statusAlert", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/SubstitutionStatusAlert;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSSubstitutionAlertConfigurator implements ScheduleSubstitutionAlertConfigurator<MeridianAlert> {
    public static final int $stable = 8;
    private final ApplicationIntentsProvider applicationIntentsProvider;

    @Inject
    public RDSSubstitutionAlertConfigurator(ApplicationIntentsProvider applicationIntentsProvider) {
        Intrinsics.checkNotNullParameter(applicationIntentsProvider, "applicationIntentsProvider");
        this.applicationIntentsProvider = applicationIntentsProvider;
    }

    @Override // com.amazon.flex.scheduling.reservations.workschedule.presentation.ScheduleSubstitutionAlertConfigurator
    public void configureForStatus(final MeridianAlert view, SubstitutionStatusAlert statusAlert) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(statusAlert, "statusAlert");
        view.setClose(false);
        if (Intrinsics.areEqual(statusAlert, SubstitutionStatusAlert.Pending.INSTANCE)) {
            view.setType(MeridianAlert.Type.INFORMATIONAL);
            view.setMessage(view.getContext().getString(R.string.calendar_schedule_substitution_pending_informational_label));
            view.setSize(MeridianAlert.Size.MEDIUM);
            return;
        }
        if (statusAlert instanceof SubstitutionStatusAlert.PendingGraceTime) {
            view.setType(MeridianAlert.Type.WARNING);
            view.setMessage(view.getContext().getString(R.string.calendar_schedule_substitution_pending_informational_warning_label, Long.valueOf(((SubstitutionStatusAlert.PendingGraceTime) statusAlert).getGraceTime())));
            view.setSize(MeridianAlert.Size.MEDIUM);
            return;
        }
        if (Intrinsics.areEqual(statusAlert, SubstitutionStatusAlert.PendingNotAccepted.INSTANCE)) {
            view.setType(MeridianAlert.Type.WARNING);
            view.setMessage(view.getContext().getString(R.string.calendar_schedule_substitution_pending_informational_error_label));
            view.setSize(MeridianAlert.Size.MEDIUM);
            return;
        }
        if (Intrinsics.areEqual(statusAlert, SubstitutionStatusAlert.SubstitutedReceiver.INSTANCE)) {
            view.setType(MeridianAlert.Type.INFORMATIONAL);
            view.setMessage(view.getContext().getString(R.string.calendar_schedule_substituted_dp2_informational_label));
            view.setSize(MeridianAlert.Size.MEDIUM);
            return;
        }
        if (!(statusAlert instanceof SubstitutionStatusAlert.SubstitutedSender)) {
            throw new NoWhenBranchMatchedException();
        }
        view.setType(MeridianAlert.Type.INFORMATIONAL);
        SubstitutionStatusAlert.SubstitutedSender substitutedSender = (SubstitutionStatusAlert.SubstitutedSender) statusAlert;
        view.setMessage(view.getContext().getString(R.string.calendar_schedule_substituted_forfeit_informational_label, Long.valueOf(substitutedSender.getForfeitTime())));
        view.setSize(MeridianAlert.Size.LARGE);
        view.setTitle(view.getContext().getString(R.string.calendar_schedule_substituted_title_label));
        view.setCta(view.getContext().getString(R.string.calendar_schedule_substituted_send_email_label));
        ApplicationIntentsProvider applicationIntentsProvider = this.applicationIntentsProvider;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Intent intentEmailSupportIntent = applicationIntentsProvider.emailSupportIntent(context);
        if (intentEmailSupportIntent != null) {
            intentEmailSupportIntent.putExtra("android.intent.extra.EMAIL", new String[]{substitutedSender.getForfeitEmail()});
            view.setOnAlertClickListener(new MeridianAlert.OnAlertClickListener() { // from class: com.amazon.flex.scheduling.reservations.workschedule.presentation.RDSSubstitutionAlertConfigurator$configureForStatus$5$1$1
                @Override // com.amazon.meridian.alert.MeridianAlert.OnAlertClickListener
                public void onCloseClicked() {
                }

                @Override // com.amazon.meridian.alert.MeridianAlert.OnAlertClickListener
                public void onCtaClicked() {
                    view.getContext().startActivity(Intent.createChooser(intentEmailSupportIntent, view.getContext().getString(R.string.common_app_email_chooser_label)));
                }
            });
        }
    }

    public final ApplicationIntentsProvider getApplicationIntentsProvider() {
        return this.applicationIntentsProvider;
    }
}
