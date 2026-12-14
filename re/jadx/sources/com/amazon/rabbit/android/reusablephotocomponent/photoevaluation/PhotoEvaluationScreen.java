package com.amazon.rabbit.android.reusablephotocomponent.photoevaluation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PhotoEvaluationScreen.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/photoevaluation/PhotoEvaluationScreen;", "", "present", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finish", "callerWillAttachNextScreen", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoEvaluationScreen {
    Object finish(boolean z2, Continuation<? super Unit> continuation);

    Object present(Continuation<? super Unit> continuation);
}
