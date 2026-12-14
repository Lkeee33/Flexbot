package com.citibox.devices.data.mappers;

import com.citibox.devices.data.model.OperationErrorTypeApiModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Api2DataMapper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toOperationErrorType", "Lcom/citibox/devices/data/model/OperationErrorTypeApiModel;", "", "android-lib-devices-data_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class Api2DataMapperKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final OperationErrorTypeApiModel toOperationErrorType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iHashCode = str.hashCode();
        if (iHashCode != 53) {
            switch (iHashCode) {
                case 55:
                    if (str.equals("7")) {
                        return OperationErrorTypeApiModel.INVALID_FRAME;
                    }
                    break;
                case 56:
                    if (str.equals("8")) {
                        return OperationErrorTypeApiModel.MAX_ATTEMPTS;
                    }
                    break;
                case 57:
                    if (str.equals("9")) {
                        return OperationErrorTypeApiModel.INVALID_ACTION;
                    }
                    break;
                default:
                    switch (iHashCode) {
                        case 1568:
                            if (str.equals("11")) {
                                return OperationErrorTypeApiModel.CLOSING_TIMEOUT;
                            }
                            break;
                        case 1569:
                            if (str.equals("12")) {
                                return OperationErrorTypeApiModel.OPEN_LATCH_OUTSIDE_WHILE_OPENING;
                            }
                            break;
                        case 1570:
                            if (str.equals("13")) {
                                return OperationErrorTypeApiModel.OPEN_MOTION_NOT_DETECTED;
                            }
                            break;
                        case 1571:
                            if (str.equals("14")) {
                                return OperationErrorTypeApiModel.CLOSING_HIT_NOT_DETECTED;
                            }
                            break;
                        case 1572:
                            if (str.equals("15")) {
                                return OperationErrorTypeApiModel.CLOSING_SLIP_NOT_DETECTED;
                            }
                            break;
                        case 1573:
                            if (str.equals("16")) {
                                return OperationErrorTypeApiModel.SEVERAL_LOCKS_WITH_SHARED_DATA_MATRIX;
                            }
                            break;
                        case 1574:
                            if (str.equals("17")) {
                                return OperationErrorTypeApiModel.UNKNOWN_ERROR_WHILE_OPENING;
                            }
                            break;
                        case 1575:
                            if (str.equals("18")) {
                                return OperationErrorTypeApiModel.OPEN_SLIP_REMAINED_INSIDE;
                            }
                            break;
                    }
                    break;
            }
        } else if (str.equals("5")) {
            return OperationErrorTypeApiModel.ERROR_FRAME;
        }
        return OperationErrorTypeApiModel.UNKNOWN;
    }
}
