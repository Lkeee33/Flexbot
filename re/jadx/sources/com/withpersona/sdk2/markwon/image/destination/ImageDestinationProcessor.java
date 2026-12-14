package com.withpersona.sdk2.markwon.image.destination;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes19.dex */
public abstract class ImageDestinationProcessor {

    public static class NoOp extends ImageDestinationProcessor {
        private NoOp() {
        }

        public /* synthetic */ NoOp(int i2) {
            this();
        }

        @Override // com.withpersona.sdk2.markwon.image.destination.ImageDestinationProcessor
        @NonNull
        public final String process(@NonNull String str) {
            return str;
        }
    }

    @NonNull
    public static ImageDestinationProcessor noOp() {
        return new NoOp(0);
    }

    @NonNull
    public abstract String process(@NonNull String str);
}
