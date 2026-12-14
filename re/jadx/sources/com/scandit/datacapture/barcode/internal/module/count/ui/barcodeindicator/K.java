package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

/* JADX INFO: loaded from: classes19.dex */
public abstract /* synthetic */ class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4304a;

    static {
        int[] iArr = new int[com.scandit.datacapture.barcode.internal.module.count.ui.status.n.values().length];
        try {
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            com.scandit.datacapture.barcode.internal.module.count.ui.status.n nVar = com.scandit.datacapture.barcode.internal.module.count.ui.status.n.OnDemand;
            iArr[1] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[J.values().length];
        try {
            iArr2[0] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            J j2 = J.ShowStatusView;
            iArr2[1] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            J j3 = J.ShowStatusView;
            iArr2[2] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        f4304a = iArr2;
    }
}
