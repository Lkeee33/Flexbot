package com.amazon.rabbit.breaks.view;

import android.content.Intent;
import io.reactivex.rxjava3.functions.Consumer;
import kotlin.Metadata;

/* JADX INFO: compiled from: BreaksReminderFragment.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00060\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/breaks/view/BreakDismissHandler;", "", "dismissBreak", "", "onSuccess", "Lio/reactivex/rxjava3/functions/Consumer;", "Landroid/content/Intent;", "recordDismissMetric", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BreakDismissHandler {
    void dismissBreak(Consumer<? super Intent> onSuccess);

    void recordDismissMetric();
}
