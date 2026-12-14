package com.amazon.bivis.platform.breaks.controller;

import com.amazon.bunny.datamodels.poi.BreakOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RabbitBreakController.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/platform/breaks/controller/RabbitBreakController;", "", "notifyOnBreak", "", "breakData", "Lcom/amazon/bunny/datamodels/poi/BreakOuterClass$Break;", "(Lcom/amazon/bunny/datamodels/poi/BreakOuterClass$Break;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyOffBreak", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BunnyPlatformBreaksApis-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitBreakController {
    Object notifyOffBreak(Continuation<? super Boolean> continuation);

    Object notifyOnBreak(BreakOuterClass.Break r1, Continuation<? super Boolean> continuation);
}
