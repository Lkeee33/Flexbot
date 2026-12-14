package com.amazon.weblab.mobile;

import com.amazon.weblab.mobile.model.MobileWeblabTriggerResult;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes18.dex */
public interface IMobileWeblab {
    String getName();

    IMobileWeblabTreatmentAndTriggerResult getTreatmentAndRecordTrigger() throws RejectedExecutionException;

    String getTreatmentAssignment();

    Future<MobileWeblabTriggerResult> recordTrigger() throws RejectedExecutionException;
}
