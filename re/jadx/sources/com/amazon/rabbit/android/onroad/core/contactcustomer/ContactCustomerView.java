package com.amazon.rabbit.android.onroad.core.contactcustomer;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.icon.MeridianIconButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.rabbit.android.onroad.core.databinding.DialogContactCustomerPopupBinding;
import com.amazon.rabbit.android.presentation.scan.CubeOutScanFragment$$ExternalSyntheticLambda1;
import com.amazon.rabbit.android.presentation.surveys.SurveyActivity$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionView$$ExternalSyntheticLambda15;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactCustomerView.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0015J\r\u0010\u0019\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/contactcustomer/ContactCustomerView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "cancelButton", "Lcom/amazon/meridian/icon/MeridianIconButton;", "getCancelButton", "()Lcom/amazon/meridian/icon/MeridianIconButton;", "callButton", "Lcom/amazon/meridian/button/MeridianButton;", "getCallButton", "()Lcom/amazon/meridian/button/MeridianButton;", "textButton", "getTextButton", "popupDescription", "Lcom/amazon/meridian/text/MeridianText;", "getPopupDescription", "()Lcom/amazon/meridian/text/MeridianText;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/onroad/core/contactcustomer/ContactCustomerDialogFactory$ContactCustomerDialogCallback;", "setCallback", "", "listener", "showTextButton", "showTextButton$RabbitAndroidOnRoadCore_release", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContactCustomerView extends LinearLayout {
    private final MeridianButton callButton;
    private ContactCustomerDialogFactory.ContactCustomerDialogCallback callback;
    private final MeridianIconButton cancelButton;
    private final MeridianText popupDescription;
    private final MeridianButton textButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactCustomerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        DialogContactCustomerPopupBinding dialogContactCustomerPopupBindingInflate = DialogContactCustomerPopupBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(dialogContactCustomerPopupBindingInflate, "inflate(...)");
        MeridianIconButton contactPopupCloseButton = dialogContactCustomerPopupBindingInflate.contactPopupCloseButton;
        Intrinsics.checkNotNullExpressionValue(contactPopupCloseButton, "contactPopupCloseButton");
        this.cancelButton = contactPopupCloseButton;
        MeridianButton contactPopupCallCustomerButton = dialogContactCustomerPopupBindingInflate.contactPopupCallCustomerButton;
        Intrinsics.checkNotNullExpressionValue(contactPopupCallCustomerButton, "contactPopupCallCustomerButton");
        this.callButton = contactPopupCallCustomerButton;
        MeridianButton contactPopupTextCustomerButton = dialogContactCustomerPopupBindingInflate.contactPopupTextCustomerButton;
        Intrinsics.checkNotNullExpressionValue(contactPopupTextCustomerButton, "contactPopupTextCustomerButton");
        this.textButton = contactPopupTextCustomerButton;
        MeridianText contactPopupDescriptionFirst = dialogContactCustomerPopupBindingInflate.contactPopupDescriptionFirst;
        Intrinsics.checkNotNullExpressionValue(contactPopupDescriptionFirst, "contactPopupDescriptionFirst");
        this.popupDescription = contactPopupDescriptionFirst;
        contactPopupCloseButton.setOnClickListener(new CubeOutScanFragment$$ExternalSyntheticLambda1(this, 1));
        int i2 = 1;
        contactPopupCallCustomerButton.setOnClickListener(new ADOLSelectionView$$ExternalSyntheticLambda15(this, i2));
        contactPopupTextCustomerButton.setOnClickListener(new SurveyActivity$$ExternalSyntheticLambda0(this, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(ContactCustomerView contactCustomerView, View view) {
        ContactCustomerDialogFactory.ContactCustomerDialogCallback contactCustomerDialogCallback = contactCustomerView.callback;
        if (contactCustomerDialogCallback != null) {
            contactCustomerDialogCallback.onComplete(ContactCustomerDialogFactory.ContactCustomerAction.CANCEL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(ContactCustomerView contactCustomerView, View view) {
        ContactCustomerDialogFactory.ContactCustomerDialogCallback contactCustomerDialogCallback = contactCustomerView.callback;
        if (contactCustomerDialogCallback != null) {
            contactCustomerDialogCallback.onComplete(ContactCustomerDialogFactory.ContactCustomerAction.CALL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(ContactCustomerView contactCustomerView, View view) {
        ContactCustomerDialogFactory.ContactCustomerDialogCallback contactCustomerDialogCallback = contactCustomerView.callback;
        if (contactCustomerDialogCallback != null) {
            contactCustomerDialogCallback.onComplete(ContactCustomerDialogFactory.ContactCustomerAction.TEXT);
        }
    }

    public final MeridianButton getCallButton() {
        return this.callButton;
    }

    public final MeridianIconButton getCancelButton() {
        return this.cancelButton;
    }

    public final MeridianText getPopupDescription() {
        return this.popupDescription;
    }

    public final MeridianButton getTextButton() {
        return this.textButton;
    }

    public final void setCallback(ContactCustomerDialogFactory.ContactCustomerDialogCallback listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.callback = listener;
    }

    public final void showTextButton$RabbitAndroidOnRoadCore_release() {
        this.textButton.setVisibility(0);
        this.popupDescription.setText(getContext().getResources().getString(R.string.contact_popup_body_text));
    }
}
