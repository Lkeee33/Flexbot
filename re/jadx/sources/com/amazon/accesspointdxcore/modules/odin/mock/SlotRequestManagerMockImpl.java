package com.amazon.accesspointdxcore.modules.odin.mock;

import com.amazon.accesspointdxcore.interfaces.odin.listeners.OpenSlotListener;
import com.amazon.accesspointdxcore.model.odin.enums.OpenSlotFailureReasonCode;
import com.amazon.accesspointdxcore.model.odin.enums.ReattemptOpenSlotReason;
import com.amazon.accesspointdxcore.model.odin.failureReasons.OpenSlotFailureReason;
import com.amazon.accesspointdxcore.model.odin.mock.WorkflowType;
import com.amazon.accesspointdxcore.model.odin.requests.OpenSlotRequest;
import com.amazon.accesspointdxcore.modules.odin.mock.util.MockHelper;

/* JADX INFO: loaded from: classes22.dex */
class SlotRequestManagerMockImpl implements MockImpl {
    private long openSlotSleepTime = 1000;
    private long closeSlotSleepTime = 2000;
    private long processingSleepTime = 5000;

    /* JADX INFO: renamed from: com.amazon.accesspointdxcore.modules.odin.mock.SlotRequestManagerMockImpl$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType;

        static {
            int[] iArr = new int[WorkflowType.values().length];
            $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType = iArr;
            try {
                iArr[WorkflowType.DEL_SUCC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_CONC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_OPENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_DDO_SPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_DDO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_PDF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_PDF_CD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_PDF_SPA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_EAD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.DEL_EAD_PDF.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.PICK_SUCC.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.PICK_CONC.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.PICK_OPENING.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.PICK_EMPTY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.PICK_EMPTY_CD.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[WorkflowType.PICK_FAP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    private void callOpenSlotFailureListener(OpenSlotListener openSlotListener, OpenSlotFailureReasonCode openSlotFailureReasonCode) {
        openSlotListener.onFailure(((OpenSlotFailureReason.OpenSlotFailureReasonBuilder) OpenSlotFailureReason.builder().failureMessage("DummyFailureMessage")).failureReasonCode(openSlotFailureReasonCode).otherPackagesInSlot(null).build());
    }

    public void openSlot(OpenSlotRequest openSlotRequest, OpenSlotListener openSlotListener) {
        String scannableId = openSlotRequest.getScannableId();
        ReattemptOpenSlotReason reattemptOpenSlotReason = openSlotRequest.getReattemptOpenSlotReason();
        try {
            switch (AnonymousClass1.$SwitchMap$com$amazon$accesspointdxcore$model$odin$mock$WorkflowType[MockHelper.getWorkflowType(scannableId).ordinal()]) {
                case 1:
                    Thread.sleep(this.openSlotSleepTime);
                    Boolean bool = Boolean.TRUE;
                    openSlotListener.onSlotStatusChanged(bool, bool);
                    Thread.sleep(this.closeSlotSleepTime);
                    Boolean bool2 = Boolean.FALSE;
                    openSlotListener.onSlotStatusChanged(bool2, bool2);
                    break;
                case 2:
                    if (reattemptOpenSlotReason != ReattemptOpenSlotReason.MULTI_PACKAGE_IN_SLOT) {
                        callOpenSlotFailureListener(openSlotListener, OpenSlotFailureReasonCode.MULTIPLE_PACKAGES_INSIDE);
                    } else {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool3 = Boolean.TRUE;
                        Boolean bool4 = Boolean.FALSE;
                        openSlotListener.onSlotStatusChanged(bool3, bool4);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(bool4, bool4);
                    }
                    break;
                case 3:
                    Thread.sleep(this.processingSleepTime);
                    Boolean bool5 = Boolean.TRUE;
                    openSlotListener.onSlotStatusChanged(bool5, bool5);
                    Thread.sleep(this.closeSlotSleepTime);
                    Boolean bool6 = Boolean.FALSE;
                    openSlotListener.onSlotStatusChanged(bool6, bool6);
                    break;
                case 4:
                    if (reattemptOpenSlotReason == null) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool7 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool7, bool7);
                    }
                    break;
                case 5:
                    if (reattemptOpenSlotReason != null) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool8 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool8, bool8);
                        Thread.sleep(this.closeSlotSleepTime);
                        Boolean bool9 = Boolean.FALSE;
                        openSlotListener.onSlotStatusChanged(bool9, bool9);
                    } else {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool10 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool10, bool10);
                    }
                    break;
                case 6:
                    if (reattemptOpenSlotReason != null) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool11 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool11, bool11);
                        Thread.sleep(this.closeSlotSleepTime);
                        Boolean bool12 = Boolean.FALSE;
                        openSlotListener.onSlotStatusChanged(bool12, bool12);
                    } else {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool13 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool13, bool13);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool13);
                    }
                    break;
                case 7:
                    if (reattemptOpenSlotReason != null) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool14 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool14, bool14);
                        Thread.sleep(this.closeSlotSleepTime);
                        Boolean bool15 = Boolean.FALSE;
                        openSlotListener.onSlotStatusChanged(bool15, bool15);
                    } else {
                        Boolean bool16 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool16, bool16);
                        Thread.sleep(this.processingSleepTime);
                        openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool16);
                    }
                    break;
                case 8:
                    if (reattemptOpenSlotReason == null) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool17 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool17, bool17);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool17);
                    }
                    break;
                case 9:
                    if (reattemptOpenSlotReason != null) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool18 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool18, bool18);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool18);
                    } else {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool19 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool19, bool19);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool19);
                    }
                    break;
                case 10:
                    if (reattemptOpenSlotReason != null) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool20 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool20, bool20);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool20);
                    } else {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool21 = Boolean.TRUE;
                        openSlotListener.onSlotStatusChanged(bool21, bool21);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool21);
                    }
                    break;
                case 11:
                    Thread.sleep(this.openSlotSleepTime);
                    Boolean bool22 = Boolean.TRUE;
                    Boolean bool23 = Boolean.FALSE;
                    openSlotListener.onSlotStatusChanged(bool22, bool23);
                    Thread.sleep(this.closeSlotSleepTime);
                    openSlotListener.onSlotStatusChanged(bool23, bool22);
                    break;
                case 12:
                    Thread.sleep(this.openSlotSleepTime);
                    Boolean bool24 = Boolean.TRUE;
                    Boolean bool25 = Boolean.FALSE;
                    openSlotListener.onSlotStatusChanged(bool24, bool25);
                    Thread.sleep(this.closeSlotSleepTime);
                    openSlotListener.onSlotStatusChanged(bool25, bool24);
                    break;
                case 13:
                    Thread.sleep(this.processingSleepTime);
                    Boolean bool26 = Boolean.TRUE;
                    Boolean bool27 = Boolean.FALSE;
                    openSlotListener.onSlotStatusChanged(bool26, bool27);
                    Thread.sleep(this.closeSlotSleepTime);
                    openSlotListener.onSlotStatusChanged(bool27, bool26);
                    break;
                case 14:
                    Thread.sleep(this.openSlotSleepTime);
                    Boolean bool28 = Boolean.TRUE;
                    openSlotListener.onSlotStatusChanged(bool28, bool28);
                    Thread.sleep(this.closeSlotSleepTime);
                    openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool28);
                    break;
                case 15:
                    Boolean bool29 = Boolean.TRUE;
                    openSlotListener.onSlotStatusChanged(bool29, bool29);
                    Thread.sleep(this.processingSleepTime);
                    openSlotListener.onSlotStatusChanged(Boolean.FALSE, bool29);
                    break;
                case 16:
                    if (reattemptOpenSlotReason == null) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool30 = Boolean.TRUE;
                        Boolean bool31 = Boolean.FALSE;
                        openSlotListener.onSlotStatusChanged(bool30, bool31);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(bool31, bool31);
                    } else if (reattemptOpenSlotReason == ReattemptOpenSlotReason.PACKAGE_NOT_PICKEDUP) {
                        Thread.sleep(this.openSlotSleepTime);
                        Boolean bool32 = Boolean.TRUE;
                        Boolean bool33 = Boolean.FALSE;
                        openSlotListener.onSlotStatusChanged(bool32, bool33);
                        Thread.sleep(this.closeSlotSleepTime);
                        openSlotListener.onSlotStatusChanged(bool33, bool33);
                    }
                    break;
                default:
                    callOpenSlotFailureListener(openSlotListener, OpenSlotFailureReasonCode.ODIN_ERROR);
                    break;
            }
        } catch (InterruptedException unused) {
            callOpenSlotFailureListener(openSlotListener, OpenSlotFailureReasonCode.ODIN_ERROR);
        } catch (Exception unused2) {
            callOpenSlotFailureListener(openSlotListener, OpenSlotFailureReasonCode.ODIN_ERROR);
        }
    }

    public void setCloseSlotSleepTime(long j2) {
        this.closeSlotSleepTime = j2;
    }

    public void setOpenSlotSleepTime(long j2) {
        this.openSlotSleepTime = j2;
    }

    public void setProcessingSleepTime(long j2) {
        this.processingSleepTime = j2;
    }
}
