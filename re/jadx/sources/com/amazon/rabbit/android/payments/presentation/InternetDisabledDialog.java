package com.amazon.rabbit.android.payments.presentation;

import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.mobile.attestation.AttestationMetricFlag;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.payments.R;
import com.amazon.rabbit.android.payments.presentation.widget.PhoneSettingsSwitchDialog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternetDisabledDialog.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001e\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010\u001e\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020$2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/InternetDisabledDialog;", "Lcom/amazon/rabbit/android/payments/presentation/widget/PhoneSettingsSwitchDialog;", "<init>", "()V", "mCallback", "Lcom/amazon/rabbit/android/payments/presentation/InternetDisabledDialog$Callbacks;", "getMCallback", "()Lcom/amazon/rabbit/android/payments/presentation/InternetDisabledDialog$Callbacks;", "setMCallback", "(Lcom/amazon/rabbit/android/payments/presentation/InternetDisabledDialog$Callbacks;)V", "DIALOG_TYPE", "", AttestationMetricFlag.CALLER, "getCaller", "()Ljava/lang/String;", "setCaller", "(Ljava/lang/String;)V", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "getMobileAnalyticsHelper$PaymentSDKModule_release", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "setMobileAnalyticsHelper$PaymentSDKModule_release", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "onAttach", "context", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "onCreateDialog", "Landroid/app/Dialog;", "Companion", "Callbacks", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InternetDisabledDialog extends PhoneSettingsSwitchDialog {
    private final String DIALOG_TYPE = "Internet_disabled";
    private String caller;
    private Callbacks mCallback;

    @Inject
    public MobileAnalyticsHelper mobileAnalyticsHelper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "InternetDisabledDialog";
    private static final String DIALOG_CALLER = "internet.disabled.dialog.caller";

    /* JADX INFO: compiled from: InternetDisabledDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/InternetDisabledDialog$Callbacks;", "", "onDialogCancel", "", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Callbacks {
        void onDialogCancel();
    }

    /* JADX INFO: compiled from: InternetDisabledDialog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rR\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/InternetDisabledDialog$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "DIALOG_CALLER", "getDIALOG_CALLER", "()Ljava/lang/String;", "showInternetDisabledDialog", "", "activity", "Landroid/app/Activity;", "callee", "bundle", "Landroid/os/Bundle;", "dismissInternetDisabledDialog", "", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean dismissInternetDisabledDialog(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag(InternetDisabledDialog.TAG);
            if (fragmentFindFragmentByTag == null) {
                return false;
            }
            ((InternetDisabledDialog) fragmentFindFragmentByTag).dismissAllowingStateLoss();
            return true;
        }

        public final String getDIALOG_CALLER() {
            return InternetDisabledDialog.DIALOG_CALLER;
        }

        public final void showInternetDisabledDialog(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            if (activity.getFragmentManager().findFragmentByTag(InternetDisabledDialog.TAG) == null) {
                InternetDisabledDialog internetDisabledDialog = new InternetDisabledDialog();
                internetDisabledDialog.setArguments(bundle);
                internetDisabledDialog.show(activity.getFragmentManager(), InternetDisabledDialog.TAG);
            }
        }

        public final void showInternetDisabledDialog(Activity activity, String callee) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callee, "callee");
            Bundle bundle = new Bundle();
            bundle.putString(getDIALOG_CALLER(), callee);
            showInternetDisabledDialog(activity, bundle);
        }
    }

    public InternetDisabledDialog() {
        DaggerAndroid.inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateDialog$lambda$0(InternetDisabledDialog internetDisabledDialog, DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        Callbacks callbacks;
        if (i2 != 4) {
            return false;
        }
        if (keyEvent.getAction() == 1 && (callbacks = internetDisabledDialog.mCallback) != null) {
            callbacks.onDialogCancel();
        }
        return true;
    }

    public final String getCaller() {
        return this.caller;
    }

    public final Callbacks getMCallback() {
        return this.mCallback;
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper$PaymentSDKModule_release() {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        if (mobileAnalyticsHelper != null) {
            return mobileAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobileAnalyticsHelper");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mCallback = activity instanceof Callbacks ? (Callbacks) activity : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mCallback = context instanceof Callbacks ? (Callbacks) context : null;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.caller = arguments != null ? arguments.getString(DIALOG_CALLER) : null;
    }

    @Override // com.amazon.rabbit.android.payments.presentation.widget.PhoneSettingsSwitchDialog, android.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.amazon.rabbit.android.payments.presentation.InternetDisabledDialog$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                return InternetDisabledDialog.onCreateDialog$lambda$0(this.f$0, dialogInterface, i2, keyEvent);
            }
        });
        Intrinsics.checkNotNull(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupView(R.string.no_network_connectivity, R.string.internet_disabled_dialog_message, R.string.open_settings, R.string.cancel);
        setCancelable(true);
    }

    public final void setCaller(String str) {
        this.caller = str;
    }

    public final void setMCallback(Callbacks callbacks) {
        this.mCallback = callbacks;
    }

    public final void setMobileAnalyticsHelper$PaymentSDKModule_release(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "<set-?>");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }
}
