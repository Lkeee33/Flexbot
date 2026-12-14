package com.amazon.rabbit.android.accessinformation.ftux;

import android.content.Context;
import android.view.View;
import androidx.compose.material3.DateInputKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.internal.StabilityInferred;
import b.N$$ExternalSyntheticLambda1;
import b.N$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.accessinformation.R;
import com.amazon.rabbit.android.accessinformation.api.ftux.SecureAccessFtuxConfig;
import com.amazon.rabbit.android.keyforbusiness.common.utils.ExcludeFromCoverageGenerated;
import com.amazon.rds.buttonlayout.RDSButtonLayout;
import com.amazon.rds.modal.RDSContentAlignmentType;
import com.amazon.rds.modal.RDSModal;
import com.amazon.rds.modal.RDSModalContentView;
import com.amazon.rds.modal.RDSModalFooterView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessFtuxModalFactory.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J@\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J@\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\f\u0010\u0019\u001a\u00020\u0013*\u00020\u001aH\u0002¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/ftux/SecureAccessFtuxModalFactory;", "", "<init>", "()V", "create", "Lcom/amazon/rds/modal/RDSModal;", "context", "Landroid/content/Context;", "config", "Lcom/amazon/rabbit/android/accessinformation/api/ftux/SecureAccessFtuxConfig;", "onAccessInformationCtaClickCallback", "Lkotlin/Function0;", "", "onAcknowledgedCallback", "onDismissCallback", "create$RabbitAndroidAccessInformation_release", "getContentView", "Lcom/amazon/rds/modal/RDSModalContentView;", "content", "Lcom/amazon/rabbit/android/accessinformation/ftux/SecureAccessFtuxModalContent;", "getFooterView", "Lcom/amazon/rds/modal/RDSModalFooterView;", "modal", "getButtonLayout", "Lcom/amazon/rds/buttonlayout/RDSButtonLayout;", "toContent", "Lcom/amazon/rabbit/android/accessinformation/api/ftux/SecureAccessFtuxConfig$DeviceType;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@ExcludeFromCoverageGenerated(reason = "UI code")
public final class SecureAccessFtuxModalFactory {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SecureAccessFtuxModalFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SecureAccessFtuxConfig.DeviceType.values().length];
            try {
                iArr[SecureAccessFtuxConfig.DeviceType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SecureAccessFtuxConfig.DeviceType.R2O.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public SecureAccessFtuxModalFactory() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RDSModal create$RabbitAndroidAccessInformation_release$default(SecureAccessFtuxModalFactory secureAccessFtuxModalFactory, Context context, SecureAccessFtuxConfig secureAccessFtuxConfig, Function0 function0, Function0 function1, Function0 function2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function0 = new N$$ExternalSyntheticLambda1(5);
        }
        Function0 function3 = function0;
        if ((i2 & 8) != 0) {
            function1 = new N$$ExternalSyntheticLambda2(5);
        }
        Function0 function4 = function1;
        if ((i2 & 16) != 0) {
            function2 = new DateInputKt$$ExternalSyntheticLambda1(2);
        }
        return secureAccessFtuxModalFactory.create$RabbitAndroidAccessInformation_release(context, secureAccessFtuxConfig, function3, function4, function2);
    }

    private final RDSButtonLayout getButtonLayout(Context context, final RDSModal modal, SecureAccessFtuxConfig<?> config, final Function0<Unit> onAccessInformationCtaClickCallback, Function0<Unit> onAcknowledgedCallback) {
        RDSButtonLayout rDSButtonLayout = new RDSButtonLayout(context, null, 0, false, false, null, null, false, null, 510, null);
        if (!config.getShowAccessInformationCta()) {
            String string = context.getString(R.string.first_time_dialog_got_it);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            rDSButtonLayout.setPrimaryButtonText(string);
            rDSButtonLayout.setPrimaryButtonOnClickListener(new SecureAccessFtuxModalFactory$$ExternalSyntheticLambda5(onAcknowledgedCallback, modal));
            return rDSButtonLayout;
        }
        String string2 = context.getString(R.string.secure_access_ftux_view_access_information_button_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        rDSButtonLayout.setPrimaryButtonText(string2);
        rDSButtonLayout.setPrimaryButtonOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.accessinformation.ftux.SecureAccessFtuxModalFactory$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecureAccessFtuxModalFactory.getButtonLayout$lambda$0$0(onAccessInformationCtaClickCallback, modal, view);
            }
        });
        String string3 = context.getString(R.string.first_time_dialog_got_it);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        rDSButtonLayout.showSecondaryButton(string3);
        rDSButtonLayout.setSecondaryButtonOnClickListener(new SecureAccessFtuxModalFactory$$ExternalSyntheticLambda4(0, onAcknowledgedCallback, modal));
        return rDSButtonLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getButtonLayout$lambda$0$0(Function0 function0, RDSModal rDSModal, View view) {
        function0.invoke();
        rDSModal.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getButtonLayout$lambda$0$1(Function0 function0, RDSModal rDSModal, View view) {
        function0.invoke();
        rDSModal.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getButtonLayout$lambda$0$2(Function0 function0, RDSModal rDSModal, View view) {
        function0.invoke();
        rDSModal.dismiss();
    }

    private final RDSModalContentView getContentView(Context context, SecureAccessFtuxModalContent content) {
        RDSModalContentView rDSModalContentView = new RDSModalContentView(context);
        rDSModalContentView.setContentAlign(RDSContentAlignmentType.CENTER);
        rDSModalContentView.setImage(content.getImageResId());
        String string = context.getString(content.getHeaderResId());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rDSModalContentView.setHeader(string);
        String string2 = context.getString(content.getBodyResId());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        rDSModalContentView.setBody(string2);
        return rDSModalContentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final RDSModalFooterView getFooterView(Context context, RDSModal modal, SecureAccessFtuxConfig<?> config, Function0<Unit> onAccessInformationCtaClickCallback, Function0<Unit> onAcknowledgedCallback) {
        RDSModalFooterView rDSModalFooterView = new RDSModalFooterView(context, null, 2, 0 == true ? 1 : 0);
        rDSModalFooterView.setButtonLayout(getButtonLayout(context, modal, config, onAccessInformationCtaClickCallback, onAcknowledgedCallback));
        return rDSModalFooterView;
    }

    private final SecureAccessFtuxModalContent toContent(SecureAccessFtuxConfig.DeviceType deviceType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[deviceType.ordinal()];
        if (i2 == 1) {
            return SecureAccessFtuxModalContent.DEFAULT;
        }
        if (i2 == 2) {
            return SecureAccessFtuxModalContent.R2O;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final RDSModal create$RabbitAndroidAccessInformation_release(Context context, SecureAccessFtuxConfig<?> config, Function0<Unit> onAccessInformationCtaClickCallback, Function0<Unit> onAcknowledgedCallback, Function0<Unit> onDismissCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onAccessInformationCtaClickCallback, "onAccessInformationCtaClickCallback");
        Intrinsics.checkNotNullParameter(onAcknowledgedCallback, "onAcknowledgedCallback");
        Intrinsics.checkNotNullParameter(onDismissCallback, "onDismissCallback");
        RDSModal rDSModal = new RDSModal(context);
        rDSModal.setType(RDSModal.Type.BASE);
        rDSModal.setContentView(getContentView(context, toContent(config.getDeviceType())));
        rDSModal.showCloseButton(false);
        rDSModal.showFooter(true);
        rDSModal.setOnDismissDelegate(onDismissCallback);
        rDSModal.setFooterView(getFooterView(context, rDSModal, config, onAccessInformationCtaClickCallback, onAcknowledgedCallback));
        return rDSModal;
    }
}
