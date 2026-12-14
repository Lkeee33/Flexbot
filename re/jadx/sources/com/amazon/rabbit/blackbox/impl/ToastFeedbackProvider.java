package com.amazon.rabbit.blackbox.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.amazon.rabbit.blackbox.feedback.UserFeedbackProvider;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToastFeedbackProvider.kt */
/* JADX INFO: loaded from: classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/blackbox/impl/ToastFeedbackProvider;", "Lcom/amazon/rabbit/blackbox/feedback/UserFeedbackProvider;", "<init>", "()V", "showFeedback", "", "context", "Landroid/content/Context;", "messageResId", "", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ToastFeedbackProvider implements UserFeedbackProvider {
    @Inject
    public ToastFeedbackProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFeedback$lambda$0(Context context, int i2) {
        String string = context.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Toast.makeText(context, string, 0).show();
    }

    @Override // com.amazon.rabbit.blackbox.feedback.UserFeedbackProvider
    public void showFeedback(final Context context, final int messageResId) {
        Intrinsics.checkNotNullParameter(context, "context");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.amazon.rabbit.blackbox.impl.ToastFeedbackProvider$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ToastFeedbackProvider.showFeedback$lambda$0(context, messageResId);
            }
        });
    }
}
