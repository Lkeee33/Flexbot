package com.amazon.rabbit.android.keyforbusiness.feedback.navigation;

import android.app.Activity;
import android.content.Intent;
import com.amazon.rabbit.android.keyforbusiness.feedback.api.model.SecureAccessFeedbackInput;
import com.amazon.rabbit.android.keyforbusiness.feedback.api.navigation.SecureAccessFeedbackNavigator;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessFeedbackNavigatorImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/navigation/SecureAccessFeedbackNavigatorImpl;", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/navigation/SecureAccessFeedbackNavigator;", "<init>", "()V", "showSecureAccessFeedback", "", "activity", "Landroid/app/Activity;", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput;", "RabbitSecureAccessFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureAccessFeedbackNavigatorImpl implements SecureAccessFeedbackNavigator {
    @Inject
    public SecureAccessFeedbackNavigatorImpl() {
    }

    @Override // com.amazon.rabbit.android.keyforbusiness.feedback.api.navigation.SecureAccessFeedbackNavigator
    public void showSecureAccessFeedback(Activity activity, SecureAccessFeedbackInput input) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intentPutExtra = new Intent(activity, (Class<?>) SecureAccessFeedbackActivity.class).putExtra(SecureAccessFeedbackActivity.INPUT_KEY, input);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        activity.startActivity(intentPutExtra);
    }
}
