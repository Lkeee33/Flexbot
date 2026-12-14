package com.amazon.meridian.compose.alert;

import com.amazon.lux.instrumentation.binder.LuxClickEventBinder;
import com.amazon.rabbit.android.presentation.delivery.PhotoCacheViewModel;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PreviewsKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PreviewsKt$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Unit.INSTANCE;
            case 1:
                return LuxClickEventBinder.luxClickListener_delegate$lambda$0();
            case 2:
                return PhotoCacheViewModel.mutableCapturedImage_delegate$lambda$0();
            default:
                return String0_commonMainKt.AVI_no_scan_sub_text_delegate$lambda$0();
        }
    }
}
