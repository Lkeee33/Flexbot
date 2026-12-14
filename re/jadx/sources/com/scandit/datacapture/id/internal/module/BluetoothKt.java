package com.scandit.datacapture.id.internal.module;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Bluetooth.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BluetoothKt {
    private static final List<String> BLUETOOTH_PERMISSIONS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE"});

    public static final boolean areBluetoothPermissionsGranted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> list = BLUETOOTH_PERMISSIONS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (context.checkSelfPermission((String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public static final List<String> getBLUETOOTH_PERMISSIONS() {
        return BLUETOOTH_PERMISSIONS;
    }

    public static final boolean isBluetoothEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(DeviceInformationInspector.BLUETOOTH);
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        if (bluetoothManager != null) {
            return isEnabled(bluetoothManager);
        }
        return false;
    }

    public static final boolean isBluetoothSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public static final boolean isEnabled(BluetoothManager bluetoothManager) {
        Intrinsics.checkNotNullParameter(bluetoothManager, "<this>");
        try {
            BluetoothAdapter adapter = bluetoothManager.getAdapter();
            return adapter != null && adapter.isEnabled();
        } catch (SecurityException unused) {
        }
    }

    public static final void openAppSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        intent.addFlags(268435456);
        try {
            Result.Companion companion = Result.Companion;
            context.startActivity(intent);
            Result.m21538constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void openBluetoothSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
        intent.setFlags(268435456);
        try {
            Result.Companion companion = Result.Companion;
            context.startActivity(intent);
            Result.m21538constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
    }
}
