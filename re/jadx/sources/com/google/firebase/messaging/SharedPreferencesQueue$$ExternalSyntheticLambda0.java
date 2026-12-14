package com.google.firebase.messaging;

import android.content.SharedPreferences;
import com.amazon.rabbit.android.presentation.home.ScheduledDriverHomeScreenFragment;
import com.google.android.material.textfield.TextInputLayout;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.w;
import java.util.Iterator;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class SharedPreferencesQueue$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SharedPreferencesQueue$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                SharedPreferencesQueue sharedPreferencesQueue = (SharedPreferencesQueue) obj;
                synchronized (sharedPreferencesQueue.internalQueue) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesQueue.sharedPreferences.edit();
                    String str = sharedPreferencesQueue.queueName;
                    StringBuilder sb = new StringBuilder();
                    Iterator<String> it = sharedPreferencesQueue.internalQueue.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next());
                        sb.append(sharedPreferencesQueue.itemSeparator);
                    }
                    editorEdit.putString(str, sb.toString()).commit();
                    break;
                }
                return;
            case 1:
                ScheduledDriverHomeScreenFragment.debouncedHomescreenRefreshRunnable$lambda$0((ScheduledDriverHomeScreenFragment) obj);
                return;
            case 2:
                ((TextInputLayout) obj).editText.requestLayout();
                return;
            default:
                w.a((KFunction) obj);
                return;
        }
    }
}
