package com.amazon.rabbitjj.remoteconfigclient;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: JJRemoteConfigManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ8\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u000bH¦@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/remoteconfigclient/JJRemoteConfigManager;", "", "Lcom/amazon/rabbitjj/remoteconfigclient/JJRemoteConfig;", "config", "", "", MessageBusConstant.ATTRIBUTES, "", "setAttributes", "(Lcom/amazon/rabbitjj/remoteconfigclient/JJRemoteConfig;Ljava/util/Map;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function1;", "decode", "Lcom/amazon/rabbitjj/remoteconfigclient/JJRemoteConfigResult;", "fetch", "(Lcom/amazon/rabbitjj/remoteconfigclient/JJRemoteConfig;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JJRemoteConfigManager {
    <T> Object fetch(JJRemoteConfig jJRemoteConfig, Function1<? super String, ? extends T> function1, Continuation<? super JJRemoteConfigResult<? extends T>> continuation);

    void setAttributes(JJRemoteConfig config, Map<String, ? extends Object> attributes);
}
