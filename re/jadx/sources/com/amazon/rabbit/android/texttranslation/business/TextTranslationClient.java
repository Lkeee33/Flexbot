package com.amazon.rabbit.android.texttranslation.business;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TextTranslationClient.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationClient;", "", "configure", "", "clientConfiguration", "Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationClientMBConfiguration;", "(Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationClientMBConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncTranslations", "contract", "Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationContract;", "(Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationContract;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purgeTranslations", "deleteTranslationContract", "Lcom/amazon/rabbit/android/texttranslation/business/DeleteTranslationContract;", "(Lcom/amazon/rabbit/android/texttranslation/business/DeleteTranslationContract;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purgeAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TextTranslationClient {
    Object configure(TextTranslationClientMBConfiguration textTranslationClientMBConfiguration, Continuation<? super Unit> continuation);

    Object purgeAll(Continuation<? super Unit> continuation);

    Object purgeTranslations(DeleteTranslationContract deleteTranslationContract, Continuation<? super Unit> continuation);

    Object syncTranslations(TextTranslationContract textTranslationContract, Continuation<? super Unit> continuation);
}
