package com.withpersona.sdk2.inquiry.permissions;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsState.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PermissionsStateKt {

    /* JADX INFO: compiled from: PermissionsState.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Permission.values().length];
            try {
                iArr[Permission.Camera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Permission.RecordAudio.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Permission.RoughLocation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Permission.PreciseLocation.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PermissionResult.values().length];
            try {
                iArr2[PermissionResult.PermissionGranted.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PermissionResult.PermissionRejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PermissionResult.SettingsLaunched.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final Feature toFeature(Permission permission) {
        Intrinsics.checkNotNullParameter(permission, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[permission.ordinal()];
        if (i2 == 1) {
            return Feature.Camera;
        }
        if (i2 == 2) {
            return Feature.RecordAudio;
        }
        if (i2 == 3) {
            return Feature.RoughLocation;
        }
        if (i2 == 4) {
            return Feature.PreciseLocation;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String toPermissionResultString(PermissionResult permissionResult) {
        Intrinsics.checkNotNullParameter(permissionResult, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[permissionResult.ordinal()];
        if (i2 == 1) {
            return "granted";
        }
        if (i2 == 2) {
            return "denied";
        }
        if (i2 == 3) {
            return "settings_opened";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String toPermissionString(Permission permission) {
        Intrinsics.checkNotNullParameter(permission, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[permission.ordinal()];
        if (i2 == 1) {
            return "android.permission.CAMERA";
        }
        if (i2 == 2) {
            return "android.permission.RECORD_AUDIO";
        }
        if (i2 == 3) {
            return "android.permission.ACCESS_COARSE_LOCATION";
        }
        if (i2 == 4) {
            return "android.permission.ACCESS_FINE_LOCATION";
        }
        throw new NoWhenBranchMatchedException();
    }
}
