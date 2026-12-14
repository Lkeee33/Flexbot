package com.amazon.maps.visualnav;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: INavigationVoiceConsumer.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visualnav/INavigationVoiceConsumer;", "", "speak", "", "text", "", "utteranceId", "stopSpeaking", "initialize", "onDestroy", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface INavigationVoiceConsumer {

    /* JADX INFO: compiled from: INavigationVoiceConsumer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void speak(INavigationVoiceConsumer iNavigationVoiceConsumer, String utteranceId, String text) {
            Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
            Intrinsics.checkNotNullParameter(text, "text");
            INavigationVoiceConsumer.super.speak(utteranceId, text);
        }
    }

    void initialize();

    void onDestroy();

    void speak(String text);

    default void speak(String utteranceId, String text) {
        Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
        Intrinsics.checkNotNullParameter(text, "text");
        speak(text);
    }

    void stopSpeaking();
}
