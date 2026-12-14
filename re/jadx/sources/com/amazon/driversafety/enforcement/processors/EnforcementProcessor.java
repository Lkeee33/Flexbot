package com.amazon.driversafety.enforcement.processors;

import com.amazon.driversafety.enforcement.models.Enforcement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: EnforcementProcessor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R,\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/enforcement/processors/EnforcementProcessor;", "", "enforcementReceiver", "Lkotlin/Function1;", "Lcom/amazon/driversafety/enforcement/models/Enforcement;", "", "Lcom/amazon/driversafety/enforcement/processors/EnforcementClosure;", "getEnforcementReceiver", "()Lkotlin/jvm/functions/Function1;", "setEnforcementReceiver", "(Lkotlin/jvm/functions/Function1;)V", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EnforcementProcessor {
    Function1<Enforcement, Unit> getEnforcementReceiver();

    void setEnforcementReceiver(Function1<? super Enforcement, Unit> function1);
}
