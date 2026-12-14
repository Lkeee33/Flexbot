package com.amazon.rabbit.blackbox;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlackboxItineraryMessageHandler.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/blackbox/BlackboxItineraryMessageHandler;", "", "initialize", "", "context", "Landroid/content/Context;", "cleanup", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BlackboxItineraryMessageHandler {
    void cleanup();

    void initialize(Context context);
}
