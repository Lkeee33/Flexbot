package com.amazon.rabbit.android.shared.resources;

import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes11.dex */
@Module(complete = false, library = true)
public class ClipboardModule {
    @Provides
    public Clipboard provideClipboard(AndroidClipboard androidClipboard) {
        return androidClipboard;
    }
}
