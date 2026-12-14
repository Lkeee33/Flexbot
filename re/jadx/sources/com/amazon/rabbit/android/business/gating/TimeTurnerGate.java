package com.amazon.rabbit.android.business.gating;

import kotlin.Metadata;

/* JADX INFO: compiled from: TimeTurnerGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/TimeTurnerGate;", "", "isTimeTurnerEnabled", "", "()Z", "isLumosGroupingForTimeTurnerEnabled", "isReattemptDialogDisabled", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TimeTurnerGate {
    boolean isLumosGroupingForTimeTurnerEnabled();

    boolean isReattemptDialogDisabled();

    boolean isTimeTurnerEnabled();
}
