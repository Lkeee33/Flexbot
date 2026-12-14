package com.amazon.transportstops.business;

import com.amazon.transportstops.model.ExceptionPath;
import com.amazon.transportstops.model.ExceptionState;
import com.amazon.transportstops.model.SequenceActivityStatus;
import com.amazon.transportstops.model.StopRiskStatus;
import com.amazon.transportstops.model.StopWindow;
import com.amazon.transportstops.model.TransportVector;
import com.amazon.transportstops.model.TransportVectorObjectState;

/* JADX INFO: loaded from: classes18.dex */
public final class StatusHelper {
    private StatusHelper() {
    }

    public static String getDestinationExceptionStatus(String str) {
        String str2;
        switch (str.hashCode()) {
            case -1910086050:
                str2 = TransportVectorObjectState.YOU_ARE_NEXT;
                break;
            case -1764351420:
                str2 = TransportVectorObjectState.PENDING_PICKUP;
                break;
            case -1750699932:
                str2 = TransportVectorObjectState.DELIVERED;
                break;
            case -167237614:
                str2 = TransportVectorObjectState.BACK_TO_ORIGIN;
                break;
            case 174130302:
                return str.equals("REJECTED") ? "REJECTED" : "NONE";
            case 296321888:
                return str.equals(TransportVectorObjectState.PICKUP_FAILED) ? ExceptionState.UNACTIONABLE : "NONE";
            case 427637094:
                return str.equals(TransportVectorObjectState.DIVERT_FAILED) ? ExceptionState.UNACTIONABLE : "NONE";
            case 461173779:
                return str.equals("PARTIALLY_DELIVERED") ? "PARTIALLY_DELIVERED" : "NONE";
            case 632296920:
                return str.equals(TransportVectorObjectState.NOT_DELIVERED) ? ExceptionState.UNACTIONABLE : "NONE";
            case 668210561:
                return str.equals(TransportVectorObjectState.DELIVERY_ATTEMPTED) ? ExceptionState.UNACTIONABLE : "NONE";
            case 1034051831:
                str2 = TransportVectorObjectState.NOT_READY;
                break;
            case 1143633493:
                str2 = TransportVectorObjectState.DIVERTED;
                break;
            case 1354900154:
                str2 = TransportVectorObjectState.PICKED_UP;
                break;
            case 1775178724:
                str2 = TransportVectorObjectState.PREPARING;
                break;
            default:
                return "NONE";
        }
        str.equals(str2);
        return "NONE";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String getExecutionStatusForConsolidation(TransportVector transportVector, String str) {
        String str2;
        String transportObjectState = transportVector.getTransportObjectState();
        transportObjectState.getClass();
        byte b2 = -1;
        switch (transportObjectState.hashCode()) {
            case -1910086050:
                if (transportObjectState.equals(TransportVectorObjectState.YOU_ARE_NEXT)) {
                    b2 = 0;
                }
                break;
            case -1764351420:
                if (transportObjectState.equals(TransportVectorObjectState.PENDING_PICKUP)) {
                    b2 = 1;
                }
                break;
            case -1750699932:
                if (transportObjectState.equals(TransportVectorObjectState.DELIVERED)) {
                    b2 = 2;
                }
                break;
            case -1543759533:
                if (transportObjectState.equals("PLACEHOLDER")) {
                    b2 = 3;
                }
                break;
            case -167237614:
                if (transportObjectState.equals(TransportVectorObjectState.BACK_TO_ORIGIN)) {
                    b2 = 4;
                }
                break;
            case 174130302:
                if (transportObjectState.equals("REJECTED")) {
                    b2 = 5;
                }
                break;
            case 296321888:
                if (transportObjectState.equals(TransportVectorObjectState.PICKUP_FAILED)) {
                    b2 = 6;
                }
                break;
            case 427637094:
                if (transportObjectState.equals(TransportVectorObjectState.DIVERT_FAILED)) {
                    b2 = 7;
                }
                break;
            case 461173779:
                if (transportObjectState.equals("PARTIALLY_DELIVERED")) {
                    b2 = 8;
                }
                break;
            case 632296920:
                if (transportObjectState.equals(TransportVectorObjectState.NOT_DELIVERED)) {
                    b2 = 9;
                }
                break;
            case 668210561:
                if (transportObjectState.equals(TransportVectorObjectState.DELIVERY_ATTEMPTED)) {
                    b2 = 10;
                }
                break;
            case 1034051831:
                if (transportObjectState.equals(TransportVectorObjectState.NOT_READY)) {
                    b2 = 11;
                }
                break;
            case 1143633493:
                if (transportObjectState.equals(TransportVectorObjectState.DIVERTED)) {
                    b2 = 12;
                }
                break;
            case 1354900154:
                if (transportObjectState.equals(TransportVectorObjectState.PICKED_UP)) {
                    b2 = 13;
                }
                break;
            case 1775178724:
                if (transportObjectState.equals(TransportVectorObjectState.PREPARING)) {
                    b2 = 14;
                }
                break;
        }
        String str3 = "COMPLETED";
        switch (b2) {
            case 0:
            case 13:
                str2 = "AVAILABLE";
                break;
            case 1:
            case 3:
            case 11:
            case 14:
                str2 = "BLOCKED";
                str3 = "AVAILABLE";
                break;
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
                str2 = "COMPLETED";
                break;
            default:
                throw new IllegalArgumentException("Unknown TransportVectorObjectState.");
        }
        if ("PICKUP".equals(str)) {
            return str3;
        }
        return "DELIVERY".equals(str) ? str2 : "AVAILABLE";
    }

    public static String getOriginExceptionStatus(String str) {
        String str2;
        switch (str.hashCode()) {
            case -1910086050:
                str2 = TransportVectorObjectState.YOU_ARE_NEXT;
                break;
            case -1764351420:
                str2 = TransportVectorObjectState.PENDING_PICKUP;
                break;
            case -1750699932:
                str2 = TransportVectorObjectState.DELIVERED;
                break;
            case -167237614:
                str2 = TransportVectorObjectState.BACK_TO_ORIGIN;
                break;
            case 174130302:
                str2 = "REJECTED";
                break;
            case 296321888:
                return str.equals(TransportVectorObjectState.PICKUP_FAILED) ? ExceptionState.UNACTIONABLE : "NONE";
            case 427637094:
                str2 = TransportVectorObjectState.DIVERT_FAILED;
                break;
            case 461173779:
                str2 = "PARTIALLY_DELIVERED";
                break;
            case 632296920:
                str2 = TransportVectorObjectState.NOT_DELIVERED;
                break;
            case 668210561:
                str2 = TransportVectorObjectState.DELIVERY_ATTEMPTED;
                break;
            case 1034051831:
                str2 = TransportVectorObjectState.NOT_READY;
                break;
            case 1143633493:
                str2 = TransportVectorObjectState.DIVERTED;
                break;
            case 1354900154:
                str2 = TransportVectorObjectState.PICKED_UP;
                break;
            case 1775178724:
                str2 = TransportVectorObjectState.PREPARING;
                break;
            default:
                return "NONE";
        }
        str.equals(str2);
        return "NONE";
    }

    public static String getReturnExceptionStatus(String str) {
        String str2;
        switch (str.hashCode()) {
            case -1910086050:
                str2 = TransportVectorObjectState.YOU_ARE_NEXT;
                break;
            case -1764351420:
                str2 = TransportVectorObjectState.PENDING_PICKUP;
                break;
            case -1750699932:
                str2 = TransportVectorObjectState.DELIVERED;
                break;
            case -167237614:
                str2 = TransportVectorObjectState.BACK_TO_ORIGIN;
                break;
            case 174130302:
                return str.equals("REJECTED") ? "REJECTED" : "NONE";
            case 296321888:
                str2 = TransportVectorObjectState.PICKUP_FAILED;
                break;
            case 427637094:
                str2 = TransportVectorObjectState.DIVERT_FAILED;
                break;
            case 461173779:
                return str.equals("PARTIALLY_DELIVERED") ? "PARTIALLY_DELIVERED" : "NONE";
            case 632296920:
                str2 = TransportVectorObjectState.NOT_DELIVERED;
                break;
            case 668210561:
                str2 = TransportVectorObjectState.DELIVERY_ATTEMPTED;
                break;
            case 1034051831:
                str2 = TransportVectorObjectState.NOT_READY;
                break;
            case 1143633493:
                str2 = TransportVectorObjectState.DIVERTED;
                break;
            case 1354900154:
                str2 = TransportVectorObjectState.PICKED_UP;
                break;
            case 1775178724:
                str2 = TransportVectorObjectState.PREPARING;
                break;
            default:
                return "NONE";
        }
        str.equals(str2);
        return "NONE";
    }

    public static String getRiskStatus(StopWindow stopWindow, Long l2, Long l3, long j2, long j3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (l2 == null && l3 == null) {
            if (jCurrentTimeMillis > stopWindow.getWindowEndDate()) {
                return StopRiskStatus.LATE;
            }
            if (stopWindow.getWindowEndDate() - jCurrentTimeMillis < j2) {
                return StopRiskStatus.CRITICAL;
            }
            return stopWindow.getWindowEndDate() - jCurrentTimeMillis < j3 ? StopRiskStatus.AT_RISK : StopRiskStatus.ON_TIME;
        }
        if (l2 == null && l3 != null) {
            return l3.longValue() > stopWindow.getWindowEndDate() ? StopRiskStatus.LATE : StopRiskStatus.ON_TIME;
        }
        if (l2 != null) {
            return l2.longValue() > stopWindow.getWindowEndDate() ? StopRiskStatus.LATE : StopRiskStatus.ON_TIME;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0133  */
    /* JADX WARN: Code duplicated, block: B:91:0x0135  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String getStopExecutionStatus(TransportVector transportVector, String str, boolean z2) {
        String str2;
        String str3 = "CANCELLED";
        String str4 = "COMPLETED";
        if (!"CANCELLED".equals(transportVector.getTransportRequestState())) {
            String transportObjectState = transportVector.getTransportObjectState();
            transportObjectState.getClass();
            byte b2 = -1;
            switch (transportObjectState.hashCode()) {
                case -1910086050:
                    if (transportObjectState.equals(TransportVectorObjectState.YOU_ARE_NEXT)) {
                        b2 = 0;
                    }
                    break;
                case -1764351420:
                    if (transportObjectState.equals(TransportVectorObjectState.PENDING_PICKUP)) {
                        b2 = 1;
                    }
                    break;
                case -1750699932:
                    if (transportObjectState.equals(TransportVectorObjectState.DELIVERED)) {
                        b2 = 2;
                    }
                    break;
                case -1543759533:
                    if (transportObjectState.equals("PLACEHOLDER")) {
                        b2 = 3;
                    }
                    break;
                case -167237614:
                    if (transportObjectState.equals(TransportVectorObjectState.BACK_TO_ORIGIN)) {
                        b2 = 4;
                    }
                    break;
                case 174130302:
                    if (transportObjectState.equals("REJECTED")) {
                        b2 = 5;
                    }
                    break;
                case 296321888:
                    if (transportObjectState.equals(TransportVectorObjectState.PICKUP_FAILED)) {
                        b2 = 6;
                    }
                    break;
                case 427637094:
                    if (transportObjectState.equals(TransportVectorObjectState.DIVERT_FAILED)) {
                        b2 = 7;
                    }
                    break;
                case 461173779:
                    if (transportObjectState.equals("PARTIALLY_DELIVERED")) {
                        b2 = 8;
                    }
                    break;
                case 632296920:
                    if (transportObjectState.equals(TransportVectorObjectState.NOT_DELIVERED)) {
                        b2 = 9;
                    }
                    break;
                case 668210561:
                    if (transportObjectState.equals(TransportVectorObjectState.DELIVERY_ATTEMPTED)) {
                        b2 = 10;
                    }
                    break;
                case 1034051831:
                    if (transportObjectState.equals(TransportVectorObjectState.NOT_READY)) {
                        b2 = 11;
                    }
                    break;
                case 1143633493:
                    if (transportObjectState.equals(TransportVectorObjectState.DIVERTED)) {
                        b2 = 12;
                    }
                    break;
                case 1354900154:
                    if (transportObjectState.equals(TransportVectorObjectState.PICKED_UP)) {
                        b2 = 13;
                    }
                    break;
                case 1775178724:
                    if (transportObjectState.equals(TransportVectorObjectState.PREPARING)) {
                        b2 = 14;
                    }
                    break;
            }
            str3 = "BLOCKED";
            switch (b2) {
                case 0:
                case 13:
                    str2 = "COMPLETED";
                    str3 = "BLOCKED";
                    str4 = "AVAILABLE";
                    break;
                case 1:
                case 3:
                case 11:
                case 14:
                    str2 = "AVAILABLE";
                    str3 = "BLOCKED";
                    str4 = str3;
                    break;
                case 2:
                    str2 = "COMPLETED";
                    break;
                case 4:
                case 7:
                    if (!transportVector.getExceptionPath().equals(ExceptionPath.TO_PERMANENT_FAILURE_LOCATION)) {
                        str2 = "COMPLETED";
                        str3 = str2;
                        str3 = str3;
                    } else {
                        str3 = "AVAILABLE";
                        str2 = "COMPLETED";
                        str3 = str2;
                    }
                    break;
                case 5:
                case 6:
                    if (!transportVector.getExceptionPath().equals(ExceptionPath.TO_PERMANENT_FAILURE_LOCATION)) {
                        str2 = "COMPLETED";
                        str3 = str2;
                        str3 = str3;
                    } else {
                        str3 = "AVAILABLE";
                        str2 = "COMPLETED";
                        str3 = str2;
                    }
                    break;
                case 8:
                case 9:
                case 10:
                    if (transportVector.getExceptionPath().equals(ExceptionPath.TO_TRANSIENT_FAILURE_LOCATION)) {
                        str2 = "COMPLETED";
                        str3 = "BLOCKED";
                        str3 = "AVAILABLE";
                    } else if (!transportVector.getExceptionPath().equals(ExceptionPath.TO_PERMANENT_FAILURE_LOCATION)) {
                        str3 = "CANCELLED";
                        str2 = "COMPLETED";
                        str3 = str2;
                    } else {
                        str3 = "AVAILABLE";
                        str2 = "COMPLETED";
                    }
                    break;
                case 12:
                    str2 = "COMPLETED";
                    str3 = str2;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown TransportVectorObjectState.");
            }
        } else {
            if (transportVector.getCancellationTime() == null) {
                throw new IllegalArgumentException("TransportRequestState of Cancelled cannot have null cancellation time.");
            }
            str3 = "CANCELLED";
            str2 = transportVector.getActualPickupTime() == null ? "CANCELLED" : "COMPLETED";
            str4 = str3;
        }
        if ("PICKUP".equals(str)) {
            return str2;
        }
        if ("DELIVERY".equals(str)) {
            return z2 ? str3 : str4;
        }
        return "RETURN".equals(str) ? str3 : "AVAILABLE";
    }

    public static String mergeExecutionStatus(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        if (str == null) {
            return str2;
        }
        String str3 = "BLOCKED";
        if (!"BLOCKED".equals(str) && !"BLOCKED".equals(str2)) {
            str3 = "CANCELLED";
            if (!"CANCELLED".equals(str) && !"CANCELLED".equals(str2)) {
                str3 = "AVAILABLE";
                if (!"AVAILABLE".equals(str) && !"AVAILABLE".equals(str2)) {
                    return ("COMPLETED".equals(str) || "COMPLETED".equals(str2)) ? "COMPLETED" : "AVAILABLE";
                }
            }
        }
        return str3;
    }

    public static String mergeSequenceActivityStatusWithExecutionStatus(String str, String str2, boolean z2) {
        return (("IN_PROGRESS".equals(str) || SequenceActivityStatus.TRAVELLING_TO.equals(str) || SequenceActivityStatus.ARRIVED_AT.equals(str)) && !(z2 && ("COMPLETED".equals(str2) || "BLOCKED".equals(str2) || "CANCELLED".equals(str2)))) ? "IN_PROGRESS" : str2;
    }
}
