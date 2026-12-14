package com.amazon.rabbit.platform.messagebus;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Processor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u001e\u0010\u0005\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlin/Function1;", "Lcom/amazon/rabbit/platform/messagebus/Processor$Chain$Builder;", "", "init", "Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;", "chain", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/rabbit/platform/messagebus/Processor$Chain;", "MessageBus-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ProcessorKt {
    public static final <T, R> Processor.Chain<T, R> chain(Function1<? super Processor.Chain.Builder<T, R>, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        final ArrayList arrayList = new ArrayList();
        init.invoke(new Processor.Chain.Builder<T, R>() { // from class: com.amazon.rabbit.platform.messagebus.ProcessorKt$chain$builder$1
            @Override // com.amazon.rabbit.platform.messagebus.Processor.Chain.Builder
            public void process(Function3<? super T, ? super Processor.Chain<T, R>, ? super Continuation<? super R>, ? extends Object> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                arrayList.add(Processor.INSTANCE.of(block));
            }

            @Override // com.amazon.rabbit.platform.messagebus.Processor.Chain.Builder
            public void processor(Function0<? extends Processor<T, R>> init2) {
                Intrinsics.checkNotNullParameter(init2, "init");
                arrayList.add(init2.invoke());
            }
        });
        return Processor.Chain.INSTANCE.of(arrayList);
    }
}
