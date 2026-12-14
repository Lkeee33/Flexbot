package com.scandit.datacapture.core.ui.control;

import com.scandit.datacapture.barcode.count.capture.list.BarcodeCountCaptureList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7499a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, int i2) {
        super(0);
        this.$r8$classId = i2;
        this.f7499a = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                CameraSwitchControl.access$toggleCamera((CameraSwitchControl) this.f7499a);
                return Unit.INSTANCE;
            case 1:
                return ((BarcodeCountCaptureList) this.f7499a).f3848a;
            default:
                ((Function0) this.f7499a).invoke();
                return Unit.INSTANCE;
        }
    }
}
