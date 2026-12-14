package com.russhwolf.settings;

import kotlin.Metadata;

/* JADX INFO: compiled from: Settings.kt */
/* JADX INFO: loaded from: classes17.dex */
public interface Settings {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/russhwolf/settings/Settings$Companion;", "", "()V", "multiplatform-settings_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    String getString(String str, String str2);

    String getStringOrNull();

    void putString(String str, String str2);

    void remove();
}
