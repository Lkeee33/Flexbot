package com.amazon.rabbit.android.helper;

import android.content.Context;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.runtime.saveable.SaverScope;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationType;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class RetriggerOtpHelper$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RetriggerOtpHelper$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return RetriggerOtpHelper.uploadRetriggerOtpEvent$lambda$0$0((Context) obj, (RabbitNotificationType) obj2);
            default:
                return TextFieldScrollerPosition.Saver$lambda$0((SaverScope) obj, (TextFieldScrollerPosition) obj2);
        }
    }
}
