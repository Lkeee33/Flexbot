package com.amazon.lastmile.mobile.cache;

import com.amazon.rabbit.android.onroad.core.utils.OperationAttributeUtils;
import com.amazon.rabbit.android.pioneer.internal.ota.OtaRefresherImpl;
import com.amazon.rabbit.smartpackage.bric.SmartPackageViewAction;
import com.amazon.rabbit.smartpackage.ui.ComposableSingletons$QrCodesContentKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class AssetQueries$$ExternalSyntheticLambda14 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AssetQueries$$ExternalSyntheticLambda14(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AssetQueries.deleteGroup$lambda$1((Function1) obj);
            case 1:
                return Boolean.valueOf(OperationAttributeUtils.getDeliveryAttributeWithPlaceIdDeprecationEnabled$lambda$1((String) obj));
            case 2:
                return Boolean.valueOf(OtaRefresherImpl.refresh$lambda$1((Exception) obj));
            default:
                return ComposableSingletons$QrCodesContentKt.lambda_915282865$lambda$0$0$0((SmartPackageViewAction) obj);
        }
    }
}
