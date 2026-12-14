package com.amazon.rabbit.android.onroad.core.contactcustomer;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.returns.business.revy.metrics.RevyAdolMetricsKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactCustomerDialogFactory.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/contactcustomer/ContactCustomerDialogFactory;", "", "<init>", "()V", "create", "Landroid/app/AlertDialog;", "context", "Landroid/content/Context;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/onroad/core/contactcustomer/ContactCustomerDialogFactory$ContactCustomerDialogCallback;", "shouldShowTextButton", "", "ContactCustomerDialogCallback", "ContactCustomerAction", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ContactCustomerDialogFactory {

    /* JADX INFO: compiled from: ContactCustomerDialogFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/contactcustomer/ContactCustomerDialogFactory$ContactCustomerAction;", "", "<init>", "(Ljava/lang/String;I)V", RevyAdolMetricsKeys.Subtype.CALL, "TEXT", "CANCEL", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ContactCustomerAction {
        CALL,
        TEXT,
        CANCEL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ContactCustomerAction> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ContactCustomerDialogFactory.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/contactcustomer/ContactCustomerDialogFactory$ContactCustomerDialogCallback;", "", "onComplete", "", "action", "Lcom/amazon/rabbit/android/onroad/core/contactcustomer/ContactCustomerDialogFactory$ContactCustomerAction;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ContactCustomerDialogCallback {
        void onComplete(ContactCustomerAction action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void create$lambda$2(ContactCustomerDialogCallback contactCustomerDialogCallback, DialogInterface dialogInterface) {
        contactCustomerDialogCallback.onComplete(ContactCustomerAction.CANCEL);
    }

    public final AlertDialog create(Context context, final ContactCustomerDialogCallback callback, boolean shouldShowTextButton) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ContactCustomerView contactCustomerView = new ContactCustomerView(context);
        if (shouldShowTextButton) {
            contactCustomerView.showTextButton$RabbitAndroidOnRoadCore_release();
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setView(contactCustomerView);
        contactCustomerView.setCallback(callback);
        AlertDialog alertDialogCreate = builder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.amazon.rabbit.android.onroad.core.contactcustomer.ContactCustomerDialogFactory$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ContactCustomerDialogFactory.create$lambda$2(callback, dialogInterface);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        return alertDialogCreate;
    }
}
