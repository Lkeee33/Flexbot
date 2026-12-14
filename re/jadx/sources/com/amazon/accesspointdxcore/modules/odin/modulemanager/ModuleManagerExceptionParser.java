package com.amazon.accesspointdxcore.modules.odin.modulemanager;

import com.amazon.accesspointdxcore.modules.odin.modulemanager.exceptions.ModuleCommandBasedErrorCode;
import com.amazon.accesspointdxcore.modules.odin.modulemanager.exceptions.ModuleConnectionErrorCode;
import com.amazon.accesspointdxcore.modules.odin.modulemanager.exceptions.ModuleDiscoveryErrorCode;
import com.amazon.camel.droid.common.exceptions.CamelCoreException;
import com.amazon.camel.droid.common.exceptions.CamelErrorCode;
import com.amazon.camel.droid.communication.exceptions.LockerModuleException;
import com.amazon.camel.droid.discovery.exceptions.CamelDiscoveryException;

/* JADX INFO: loaded from: classes22.dex */
public final class ModuleManagerExceptionParser {

    /* JADX INFO: renamed from: com.amazon.accesspointdxcore.modules.odin.modulemanager.ModuleManagerExceptionParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode;

        static {
            int[] iArr = new int[CamelErrorCode.values().length];
            $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode = iArr;
            try {
                iArr[CamelErrorCode.BLUETOOTH_NOT_ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.DISCOVERY_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.DISCOVERY_TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.MODULE_ALREADY_IN_DISCOVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.MODULE_BUSY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.UNKNOWN_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.SCAN_FAILED_APPLICATION_REGISTRATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.CONNECTION_ALREADY_IN_PROGRESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.MODULE_ALREADY_CONNECTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.CONNECTION_TIMEOUT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.CONNECT_FAILED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.PROTOCOL_VERSION_MISMATCH.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.AUTHENTICATION_FAILED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.INVALID_STATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.WRITE_FAILED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[CamelErrorCode.INVALID_INPUT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    private ModuleManagerExceptionParser() {
    }

    public static ModuleCommandBasedErrorCode getCommandBasedErrorCode(Throwable th) {
        int i2;
        if (th == null) {
            throw new NullPointerException("exception is marked non-null but is null");
        }
        if (!(th instanceof LockerModuleException)) {
            return ((th instanceof CamelCoreException) && ((CamelCoreException) th).getCamelErrorCode() == CamelErrorCode.RESPONSE_TIMEOUT) ? ModuleCommandBasedErrorCode.REQUEST_ID_GENERATION_FAILED : ModuleCommandBasedErrorCode.UNKNOWN_ERROR;
        }
        LockerModuleException lockerModuleException = (LockerModuleException) th;
        if (lockerModuleException.getCamelErrorCode() != null && (i2 = AnonymousClass1.$SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[lockerModuleException.getCamelErrorCode().ordinal()]) != 6) {
            if (i2 == 12) {
                return ModuleCommandBasedErrorCode.PROTOCOL_VERSION_MISMATCH;
            }
            switch (i2) {
                case 14:
                    return ModuleCommandBasedErrorCode.MODULE_NOT_CONNECTED;
                case 15:
                    return ModuleCommandBasedErrorCode.WRITE_FAILED;
                case 16:
                    return ModuleCommandBasedErrorCode.INVALID_INPUT;
                default:
                    return ModuleCommandBasedErrorCode.UNKNOWN_ERROR;
            }
        }
        return ModuleCommandBasedErrorCode.UNKNOWN_ERROR;
    }

    public static ModuleConnectionErrorCode getModuleConnectionErrorCode(Throwable th) {
        if (th == null) {
            throw new NullPointerException("exception is marked non-null but is null");
        }
        if (!(th instanceof LockerModuleException)) {
            return ModuleConnectionErrorCode.UNKNOWN_ERROR;
        }
        LockerModuleException lockerModuleException = (LockerModuleException) th;
        if (lockerModuleException.getCamelErrorCode() == null) {
            return ModuleConnectionErrorCode.UNKNOWN_ERROR;
        }
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[lockerModuleException.getCamelErrorCode().ordinal()];
        if (i2 == 1) {
            return ModuleConnectionErrorCode.BLUETOOTH_NOT_ENABLED;
        }
        if (i2 == 6) {
            return ModuleConnectionErrorCode.UNKNOWN_ERROR;
        }
        switch (i2) {
            case 8:
                return ModuleConnectionErrorCode.CONNECTION_ALREADY_IN_PROGRESS;
            case 9:
                return ModuleConnectionErrorCode.MODULE_ALREADY_CONNECTED;
            case 10:
                return ModuleConnectionErrorCode.CONNECTION_TIMEOUT;
            case 11:
                return ModuleConnectionErrorCode.CONNECT_FAILED;
            case 12:
                return ModuleConnectionErrorCode.PROTOCOL_VERSION_MISMATCH;
            case 13:
                return ModuleConnectionErrorCode.AUTHENTICATION_FAILED;
            default:
                return ModuleConnectionErrorCode.UNKNOWN_ERROR;
        }
    }

    public static ModuleDiscoveryErrorCode getModuleDiscoveryErrorCode(Throwable th) {
        if (th == null) {
            throw new NullPointerException("exception is marked non-null but is null");
        }
        if (!(th instanceof CamelDiscoveryException)) {
            return ModuleDiscoveryErrorCode.UNKNOWN_ERROR;
        }
        CamelDiscoveryException camelDiscoveryException = (CamelDiscoveryException) th;
        if (camelDiscoveryException.getCamelErrorCode() == null) {
            return ModuleDiscoveryErrorCode.UNKNOWN_ERROR;
        }
        switch (AnonymousClass1.$SwitchMap$com$amazon$camel$droid$common$exceptions$CamelErrorCode[camelDiscoveryException.getCamelErrorCode().ordinal()]) {
            case 1:
                return ModuleDiscoveryErrorCode.BLUETOOTH_NOT_ENABLED;
            case 2:
                return ModuleDiscoveryErrorCode.DISCOVERY_FAILED;
            case 3:
                return ModuleDiscoveryErrorCode.DISCOVERY_TIMEOUT;
            case 4:
                return ModuleDiscoveryErrorCode.MODULE_ALREADY_IN_DISCOVERY;
            case 5:
                return ModuleDiscoveryErrorCode.MODULE_BUSY;
            case 6:
                return ModuleDiscoveryErrorCode.UNKNOWN_ERROR;
            case 7:
                return ModuleDiscoveryErrorCode.SCAN_FAILED_APPLICATION_REGISTRATION;
            default:
                return ModuleDiscoveryErrorCode.UNKNOWN_ERROR;
        }
    }
}
