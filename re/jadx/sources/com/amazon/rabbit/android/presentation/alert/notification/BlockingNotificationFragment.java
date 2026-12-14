package com.amazon.rabbit.android.presentation.alert.notification;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.MetricKeys;
import com.amazon.rabbit.android.log.metrics.Metrics;
import com.amazon.rabbit.android.presentation.core.BaseActivity;
import com.amazon.rabbit.android.presentation.core.LegacyBaseFragment;
import com.amazon.rabbit.android.shared.databinding.FragmentBlockingErrorNotificationBinding;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockingNotificationFragment.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000234B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020'H\u0016J\u0016\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020'J\u0010\u0010.\u001a\u00020'2\b\u0010/\u001a\u0004\u0018\u00010\u0006J\u000e\u00100\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\bJ\u0010\u00101\u001a\u00020'2\u0006\u00102\u001a\u00020\u001fH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u00065"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/BlockingNotificationFragment;", "Lcom/amazon/rabbit/android/presentation/core/LegacyBaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "mCallbacks", "Lcom/amazon/rabbit/android/presentation/alert/notification/BlockingNotificationFragment$Callbacks;", "value", "", "isShowing", "()Z", "isDismissedOnClick", "mHeaderText", "Landroid/widget/TextView;", "getMHeaderText", "()Landroid/widget/TextView;", "setMHeaderText", "(Landroid/widget/TextView;)V", "mMessageText", "getMMessageText", "setMMessageText", "mActionPrimaryButton", "Lcom/amazon/meridian/button/MeridianButton;", "getMActionPrimaryButton", "()Lcom/amazon/meridian/button/MeridianButton;", "setMActionPrimaryButton", "(Lcom/amazon/meridian/button/MeridianButton;)V", "mActionSecondaryButton", "getMActionSecondaryButton", "setMActionSecondaryButton", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onStop", "", "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "containerId", "", "dismiss", "setCallbacks", DeeplinkManagerKt.VALID_HOST, "setIsDismissedOnClick", ViewProps.ON_CLICK, "view", "Callbacks", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlockingNotificationFragment extends LegacyBaseFragment implements View.OnClickListener {
    public static final int ACTION_PRIMARY_CLICKED_RESULT = 1;
    private static final String ACTION_PRIMARY_TEXT_KEY = "ACTION_PRIMARY_TEXT_KEY";
    public static final int ACTION_SECONDARY_CLICKED_RESULT = 2;
    private static final String ACTION_SECONDARY_TEXT_KEY = "ACTION_SECONDARY_TEXT_KEY";
    private static final String HEADER_TEXT_KEY = "HEADER_TEXT_KEY";
    private static final String MESSAGE_TEXT_KEY = "MESSAGE_TEXT_KEY";
    private static final String TAG;
    private boolean isDismissedOnClick = true;
    private boolean isShowing;
    public MeridianButton mActionPrimaryButton;
    public MeridianButton mActionSecondaryButton;
    private Callbacks mCallbacks;
    public TextView mHeaderText;
    public TextView mMessageText;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BlockingNotificationFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/BlockingNotificationFragment$Callbacks;", "", "onActionResult", "", "result", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Callbacks {
        void onActionResult(int result);
    }

    /* JADX INFO: compiled from: BlockingNotificationFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/BlockingNotificationFragment$Companion;", "", "<init>", "()V", BlockingNotificationFragment.HEADER_TEXT_KEY, "", BlockingNotificationFragment.MESSAGE_TEXT_KEY, BlockingNotificationFragment.ACTION_PRIMARY_TEXT_KEY, BlockingNotificationFragment.ACTION_SECONDARY_TEXT_KEY, "ACTION_PRIMARY_CLICKED_RESULT", "", "ACTION_SECONDARY_CLICKED_RESULT", "TAG", "getTAG", "()Ljava/lang/String;", "newInstance", "Lcom/amazon/rabbit/android/presentation/alert/notification/BlockingNotificationFragment;", "headerTextId", "messageTextId", "actionPrimaryTextId", "actionSecondaryTextId", "(IIILjava/lang/Integer;)Lcom/amazon/rabbit/android/presentation/alert/notification/BlockingNotificationFragment;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ BlockingNotificationFragment newInstance$default(Companion companion, int i2, int i3, int i4, Integer num, int i5, Object obj) {
            if ((i5 & 8) != 0) {
                num = null;
            }
            return companion.newInstance(i2, i3, i4, num);
        }

        public final String getTAG() {
            return BlockingNotificationFragment.TAG;
        }

        @JvmStatic
        public final BlockingNotificationFragment newInstance(int i2, int i3, int i4) {
            return newInstance$default(this, i2, i3, i4, null, 8, null);
        }

        @JvmStatic
        public final BlockingNotificationFragment newInstance(int headerTextId, int messageTextId, int actionPrimaryTextId, Integer actionSecondaryTextId) {
            Bundle bundle = new Bundle();
            bundle.putInt(BlockingNotificationFragment.HEADER_TEXT_KEY, headerTextId);
            bundle.putInt(BlockingNotificationFragment.MESSAGE_TEXT_KEY, messageTextId);
            bundle.putInt(BlockingNotificationFragment.ACTION_PRIMARY_TEXT_KEY, actionPrimaryTextId);
            if (actionSecondaryTextId != null) {
                bundle.putInt(BlockingNotificationFragment.ACTION_SECONDARY_TEXT_KEY, actionSecondaryTextId.intValue());
            }
            BlockingNotificationFragment blockingNotificationFragment = new BlockingNotificationFragment();
            blockingNotificationFragment.setArguments(bundle);
            return blockingNotificationFragment;
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue("BlockingNotificationFragment", "getSimpleName(...)");
        TAG = "BlockingNotificationFragment";
    }

    @JvmStatic
    public static final BlockingNotificationFragment newInstance(int i2, int i3, int i4) {
        return INSTANCE.newInstance(i2, i3, i4);
    }

    @JvmStatic
    public static final BlockingNotificationFragment newInstance(int i2, int i3, int i4, Integer num) {
        return INSTANCE.newInstance(i2, i3, i4, num);
    }

    public final void dismiss() {
        this.isShowing = false;
        FragmentTransaction fragmentTransactionBeginTransaction = getParentFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commit();
    }

    public final MeridianButton getMActionPrimaryButton() {
        MeridianButton meridianButton = this.mActionPrimaryButton;
        if (meridianButton != null) {
            return meridianButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mActionPrimaryButton");
        return null;
    }

    public final MeridianButton getMActionSecondaryButton() {
        MeridianButton meridianButton = this.mActionSecondaryButton;
        if (meridianButton != null) {
            return meridianButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mActionSecondaryButton");
        return null;
    }

    public final TextView getMHeaderText() {
        TextView textView = this.mHeaderText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mHeaderText");
        return null;
    }

    public final TextView getMMessageText() {
        TextView textView = this.mMessageText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mMessageText");
        return null;
    }

    /* JADX INFO: renamed from: isShowing, reason: from getter */
    public final boolean getIsShowing() {
        return this.isShowing;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.mCallbacks != null) {
            if (view.getId() == R.id.blocking_notification_action_primary_button) {
                Callbacks callbacks = this.mCallbacks;
                Intrinsics.checkNotNull(callbacks);
                callbacks.onActionResult(1);
            } else if (view.getId() == R.id.blocking_notification_action_secondary_button) {
                Callbacks callbacks2 = this.mCallbacks;
                Intrinsics.checkNotNull(callbacks2);
                callbacks2.onActionResult(2);
            }
        }
        if (this.isDismissedOnClick) {
            dismiss();
        }
    }

    @Override // com.amazon.rabbit.android.presentation.core.LegacyBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentBlockingErrorNotificationBinding fragmentBlockingErrorNotificationBindingInflate = FragmentBlockingErrorNotificationBinding.inflate(inflater, container, false);
        MeridianText blockingNotificationHeaderText = fragmentBlockingErrorNotificationBindingInflate.blockingNotificationHeaderText;
        Intrinsics.checkNotNullExpressionValue(blockingNotificationHeaderText, "blockingNotificationHeaderText");
        setMHeaderText(blockingNotificationHeaderText);
        MeridianText blockingNotificationMessageText = fragmentBlockingErrorNotificationBindingInflate.blockingNotificationMessageText;
        Intrinsics.checkNotNullExpressionValue(blockingNotificationMessageText, "blockingNotificationMessageText");
        setMMessageText(blockingNotificationMessageText);
        MeridianButton blockingNotificationActionPrimaryButton = fragmentBlockingErrorNotificationBindingInflate.blockingNotificationActionPrimaryButton;
        Intrinsics.checkNotNullExpressionValue(blockingNotificationActionPrimaryButton, "blockingNotificationActionPrimaryButton");
        setMActionPrimaryButton(blockingNotificationActionPrimaryButton);
        MeridianButton blockingNotificationActionSecondaryButton = fragmentBlockingErrorNotificationBindingInflate.blockingNotificationActionSecondaryButton;
        Intrinsics.checkNotNullExpressionValue(blockingNotificationActionSecondaryButton, "blockingNotificationActionSecondaryButton");
        setMActionSecondaryButton(blockingNotificationActionSecondaryButton);
        Bundle arguments = getArguments();
        setActionBarStyle(BaseActivity.ActionBarStyle.NEGATIVE);
        Intrinsics.checkNotNull(arguments);
        if (arguments.containsKey(HEADER_TEXT_KEY)) {
            getMHeaderText().setText(arguments.getInt(HEADER_TEXT_KEY));
        }
        if (arguments.containsKey(MESSAGE_TEXT_KEY)) {
            getMMessageText().setText(arguments.getInt(MESSAGE_TEXT_KEY));
        }
        getMActionPrimaryButton().setText(getString(arguments.getInt(ACTION_PRIMARY_TEXT_KEY)));
        getMActionPrimaryButton().setOnClickListener(this);
        if (arguments.containsKey(ACTION_SECONDARY_TEXT_KEY)) {
            getMActionSecondaryButton().setText(getString(arguments.getInt(ACTION_SECONDARY_TEXT_KEY)));
            getMActionSecondaryButton().setVisibility(0);
            getMActionSecondaryButton().setOnClickListener(this);
        }
        MetricEvent metricEventCreateEvent = Metrics.createEvent(MetricKeys.OPERATION_BLOCKING_IN_APP_NOTIFICATION_POSTED);
        metricEventCreateEvent.incrementCounter(getMHeaderText().getText().toString(), 1.0d);
        Metrics.record(metricEventCreateEvent);
        RLog.i(TAG, "Posted in-app blocking notification %s", getMHeaderText().getText().toString());
        ConstraintLayout root = fragmentBlockingErrorNotificationBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.amazon.rabbit.android.presentation.core.LegacyBaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        setActionBarStyle(BaseActivity.ActionBarStyle.REGULAR);
        super.onStop();
    }

    public final void setCallbacks(Callbacks callbacks) {
        this.mCallbacks = callbacks;
    }

    public final void setIsDismissedOnClick(boolean isDismissedOnClick) {
        this.isDismissedOnClick = isDismissedOnClick;
    }

    public final void setMActionPrimaryButton(MeridianButton meridianButton) {
        Intrinsics.checkNotNullParameter(meridianButton, "<set-?>");
        this.mActionPrimaryButton = meridianButton;
    }

    public final void setMActionSecondaryButton(MeridianButton meridianButton) {
        Intrinsics.checkNotNullParameter(meridianButton, "<set-?>");
        this.mActionSecondaryButton = meridianButton;
    }

    public final void setMHeaderText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mHeaderText = textView;
    }

    public final void setMMessageText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mMessageText = textView;
    }

    public final void show(FragmentManager fragmentManager, int containerId) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.isShowing = true;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(containerId, this, "BlockingNotificationFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
