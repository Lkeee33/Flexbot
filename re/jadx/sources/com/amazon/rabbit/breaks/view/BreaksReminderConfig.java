package com.amazon.rabbit.breaks.view;

import android.content.Intent;
import com.amazon.rabbit.breaks.data.BreaksReminderType;
import kotlin.Metadata;

/* JADX INFO: compiled from: BreaksReminderFragment.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/breaks/view/BreaksReminderConfig;", "", "getBreaksIntent", "Landroid/content/Intent;", "instructionId", "", "deferBreak", "", "getBreaksReminderType", "Lcom/amazon/rabbit/breaks/data/BreaksReminderType;", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BreaksReminderConfig {
    void deferBreak();

    Intent getBreaksIntent(String instructionId);

    BreaksReminderType getBreaksReminderType();
}
