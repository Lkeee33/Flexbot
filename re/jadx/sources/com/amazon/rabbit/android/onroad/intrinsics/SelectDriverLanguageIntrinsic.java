package com.amazon.rabbit.android.onroad.intrinsics;

import com.amazon.rabbit.platform.scope.Scope;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.platform.tasks.Task;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectDriverLanguageIntrinsic.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/onroad/intrinsics/SelectDriverLanguageIntrinsic;", "Lcom/amazon/rabbit/platform/tasks/Task;", "<init>", "()V", "execute", "Lcom/google/gson/JsonElement;", HistoryManagerImpl.INPUT_KEY, "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectDriverLanguageIntrinsic implements Task {
    @Override // com.amazon.rabbit.platform.tasks.Task
    public JsonElement execute(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new JsonPrimitive(Locale.getDefault().toString());
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public /* bridge */ Object execute(JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
        return super.execute(jsonElement, scope, continuation);
    }
}
