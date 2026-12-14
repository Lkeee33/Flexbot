package com.amazon.rabbit.android;

import com.amazon.rabbit.platform.demo.models.DemoListItem;
import com.amazon.rabbit.platform.demo.presentation.DemoListAdapter;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class RabbitANRHandler$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ RabbitANRHandler$$ExternalSyntheticLambda6(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zShouldSuppressFrame$lambda$0;
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                zShouldSuppressFrame$lambda$0 = RabbitANRHandler.shouldSuppressFrame$lambda$0(str, (String) obj);
                break;
            default:
                zShouldSuppressFrame$lambda$0 = DemoListAdapter.removeItem$lambda$0(str, (DemoListItem) obj);
                break;
        }
        return Boolean.valueOf(zShouldSuppressFrame$lambda$0);
    }
}
