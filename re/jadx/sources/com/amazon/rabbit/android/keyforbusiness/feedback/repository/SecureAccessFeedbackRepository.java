package com.amazon.rabbit.android.keyforbusiness.feedback.repository;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SecureAccessFeedbackRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/repository/SecureAccessFeedbackRepository;", "", "getRouteIdByStopIdOrSubstops", "", "stopId", "substopsIds", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitSecureAccessFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessFeedbackRepository {
    Object getRouteIdByStopIdOrSubstops(String str, List<String> list, Continuation<? super String> continuation);
}
