package com.amazon.rabbitmessagebroker;

import com.amazon.rabbit.android.presentation.navigation.shim.NavigationShimActivity;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.scandit.datacapture.barcode.internal.module.count.ui.toolbar.BarcodeCountToolbarView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class RabbitMqttManager$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitMqttManager$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RabbitMqttManager) obj).connectSyncSafely();
                break;
            case 1:
                ((NavigationShimActivity) obj).finishManually();
                break;
            case 2:
                DevLoadingModule.hide$lambda$1((DevLoadingModule) obj);
                break;
            default:
                BarcodeCountToolbarView.f((BarcodeCountToolbarView) obj);
                break;
        }
    }
}
