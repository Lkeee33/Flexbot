package com.amazon.nebulasdk.utils;

import android.bluetooth.BluetoothAdapter;
import com.amazon.meridian.alert.MeridianAlert$$ExternalSyntheticLambda0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: BluetoothUtilImpl.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0006\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/amazon/nebulasdk/utils/BluetoothUtilImpl;", "Lcom/amazon/nebulasdk/utils/BluetoothUtil;", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "<init>", "(Landroid/bluetooth/BluetoothAdapter;)V", "isBtEnabled", "", "()Z", "isBtEnabled$delegate", "Lkotlin/Lazy;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BluetoothUtilImpl implements BluetoothUtil {
    private final BluetoothAdapter bluetoothAdapter;

    /* JADX INFO: renamed from: isBtEnabled$delegate, reason: from kotlin metadata */
    private final Lazy isBtEnabled = LazyKt.lazy(new MeridianAlert$$ExternalSyntheticLambda0(this, 7));

    public BluetoothUtilImpl(BluetoothAdapter bluetoothAdapter) {
        this.bluetoothAdapter = bluetoothAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isBtEnabled_delegate$lambda$0(BluetoothUtilImpl bluetoothUtilImpl) {
        BluetoothAdapter bluetoothAdapter = bluetoothUtilImpl.bluetoothAdapter;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    @Override // com.amazon.nebulasdk.utils.BluetoothUtil
    public boolean isBtEnabled() {
        return ((Boolean) this.isBtEnabled.getValue()).booleanValue();
    }
}
