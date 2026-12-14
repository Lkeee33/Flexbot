package com.amazon.rabbit.profiler;

import kotlin.Metadata;

/* JADX INFO: compiled from: Trace.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/profiler/ProfileEntry;", "", "toCsv", "", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ProfileEntry {
    String toCsv(StringBuilder builder);
}
