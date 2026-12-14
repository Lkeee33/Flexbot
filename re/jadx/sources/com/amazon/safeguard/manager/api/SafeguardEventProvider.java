package com.amazon.safeguard.manager.api;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.eva.core.interfaces.EVAEvent;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SafeguardEventProvider.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u00032\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H&J\"\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\b0\u0003\"\u0004\b\u0000\u0010\b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H&J1\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00032\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\u000b\"\u0006\u0012\u0002\b\u00030\u0006H&¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/manager/api/SafeguardEventProvider;", "", "subscribeToRawEvaEventOutput", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/eva/core/interfaces/EVAEvent;", "eventClass", "Lkotlin/reflect/KClass;", "subscribeToOutput", ExifInterface.GPS_DIRECTION_TRUE, "subscribeToMultipleOutputs", "eventClasses", "", "([Lkotlin/reflect/KClass;)Lkotlinx/coroutines/flow/StateFlow;", "safeguard-manager-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafeguardEventProvider {
    StateFlow<Object> subscribeToMultipleOutputs(KClass<?>... eventClasses);

    <T> StateFlow<T> subscribeToOutput(KClass<?> eventClass);

    StateFlow<EVAEvent<?>> subscribeToRawEvaEventOutput(KClass<?> eventClass);
}
