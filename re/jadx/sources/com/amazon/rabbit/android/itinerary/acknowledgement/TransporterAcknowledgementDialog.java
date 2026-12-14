package com.amazon.rabbit.android.itinerary.acknowledgement;

import android.content.Context;
import androidx.annotation.UiThread;
import androidx.compose.material.ModalBottomSheetKt$$ExternalSyntheticLambda13;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.alert.RDSAlert$$ExternalSyntheticLambda6;
import com.amazon.rds.buttonlayout.RDSButtonLayout;
import com.amazon.rds.modal.RDSModal;
import com.amazon.rds.modal.RDSModalContentView;
import com.amazon.rds.modal.RDSModalFooterView;
import e.l0$$ExternalSyntheticLambda2;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterAcknowledgementDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0006\u0010\u000e\u001a\u00020\nJD\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007J(\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J&\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/acknowledgement/TransporterAcknowledgementDialog;", "", "<init>", "()V", "value", "", "isShowing", "()Z", "onDismissCallback", "Lkotlin/Function0;", "", "setOnDismissCallback", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "getOnDismissCallback", "clearCallback", "showDialog", "context", "Landroid/content/Context;", "imageResourceId", "", "title", "", ExtendedNewsfeedRow.BODY, "buttonText", "onButtonClicked", "createModalContent", "Lcom/amazon/rds/modal/RDSModalContentView;", "createModalFooter", "Lcom/amazon/rds/modal/RDSModalFooterView;", "onButtonClick", "Companion", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TransporterAcknowledgementDialog {
    private static final String TAG = "TransporterAcknowledgementDialog";
    private boolean isShowing;
    private Function0<Unit> onDismissCallback;

    @Inject
    public TransporterAcknowledgementDialog() {
    }

    private final RDSModalContentView createModalContent(Context context, int imageResourceId, String title, String body) {
        RDSModalContentView rDSModalContentView = new RDSModalContentView(context);
        rDSModalContentView.setImage(imageResourceId);
        rDSModalContentView.setHeader(title);
        rDSModalContentView.setBody(body);
        return rDSModalContentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final RDSModalFooterView createModalFooter(Context context, String buttonText, Function0<Unit> onButtonClick) {
        RDSButtonLayout rDSButtonLayout = new RDSButtonLayout(context, null, 0, false, false, null, null, false, null, 510, null);
        rDSButtonLayout.enablePrimaryButton(true);
        rDSButtonLayout.setPrimaryButtonText(buttonText);
        rDSButtonLayout.setPrimaryButtonOnClickListener(new RDSAlert$$ExternalSyntheticLambda6(onButtonClick, 2));
        RDSModalFooterView rDSModalFooterView = new RDSModalFooterView(context, null, 2, 0 == true ? 1 : 0);
        rDSModalFooterView.setButtonLayout(rDSButtonLayout);
        return rDSModalFooterView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showDialog$default(TransporterAcknowledgementDialog transporterAcknowledgementDialog, Context context, int i2, String str, String str2, String str3, Function0 function0, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            str3 = context.getString(R.string.got_it_text);
            Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
        }
        String str4 = str3;
        if ((i3 & 32) != 0) {
            function0 = null;
        }
        transporterAcknowledgementDialog.showDialog(context, i2, str, str2, str4, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialog$lambda$0(Function0 function0, RDSModal rDSModal) {
        if (function0 != null) {
            function0.invoke();
        }
        rDSModal.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialog$lambda$1(TransporterAcknowledgementDialog transporterAcknowledgementDialog) {
        Object objM21538constructorimpl;
        Unit unit;
        transporterAcknowledgementDialog.isShowing = false;
        try {
            Result.Companion companion = Result.Companion;
            Function0<Unit> function0 = transporterAcknowledgementDialog.onDismissCallback;
            if (function0 != null) {
                function0.invoke();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            objM21538constructorimpl = Result.m21538constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(objM21538constructorimpl);
        if (thM21541exceptionOrNullimpl != null) {
            RLog.e(TAG, "Error in onDismissCallback", thM21541exceptionOrNullimpl);
        }
        transporterAcknowledgementDialog.onDismissCallback = null;
        return Unit.INSTANCE;
    }

    public final void clearCallback() {
        this.onDismissCallback = null;
    }

    public final Function0<Unit> getOnDismissCallback() {
        return this.onDismissCallback;
    }

    /* JADX INFO: renamed from: isShowing, reason: from getter */
    public final boolean getIsShowing() {
        return this.isShowing;
    }

    public final void setOnDismissCallback(Function0<Unit> callback) {
        this.onDismissCallback = callback;
    }

    @UiThread
    public final void showDialog(Context context, int imageResourceId, String title, String body, String buttonText, Function0<Unit> onButtonClicked) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        RDSModal rDSModal = new RDSModal(context);
        RDSModalContentView rDSModalContentViewCreateModalContent = createModalContent(context, imageResourceId, title, body);
        RDSModalFooterView rDSModalFooterViewCreateModalFooter = createModalFooter(context, buttonText, new ModalBottomSheetKt$$ExternalSyntheticLambda13(4, onButtonClicked, rDSModal));
        rDSModal.setContentView(rDSModalContentViewCreateModalContent);
        rDSModal.setFooterView(rDSModalFooterViewCreateModalFooter);
        rDSModal.setOnDismissDelegate(new l0$$ExternalSyntheticLambda2(this, 11));
        this.isShowing = true;
        rDSModal.show();
    }
}
