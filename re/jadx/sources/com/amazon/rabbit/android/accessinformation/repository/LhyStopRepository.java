package com.amazon.rabbit.android.accessinformation.repository;

import com.amazon.rabbit.lasthundredyards.models.Stop;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: LhyStopRepository.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/LhyStopRepository;", "", "getStop", "Lkotlin/Result;", "Lcom/amazon/rabbit/lasthundredyards/models/Stop;", "stopId", "", "getStop-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LhyStopRepository {
    /* JADX INFO: renamed from: getStop-gIAlu-s, reason: not valid java name */
    Object mo16036getStopgIAlus(String str, Continuation<? super Result<? extends Stop>> continuation);
}
