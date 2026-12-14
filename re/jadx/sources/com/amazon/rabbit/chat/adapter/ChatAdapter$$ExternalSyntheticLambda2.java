package com.amazon.rabbit.chat.adapter;

import com.amazon.rabbitjj.jackjack.JJDriverSessionController;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ChatAdapter$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ChatAdapter$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return ChatAdapter.onCreateViewHolder$lambda$2((ChatAdapter) obj3, ((Boolean) obj).booleanValue(), (String) obj2);
            default:
                return JJDriverSessionController.wireHandoffCallbacks$lambda$0((JJDriverSessionController) obj3, (String) obj, (List) obj2);
        }
    }
}
