package coil3.target;

import coil3.Image;

/* JADX INFO: compiled from: Target.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Target {
    default void onError(Image image) {
    }

    default void onStart(Image image) {
    }

    default void onSuccess(Image image) {
    }
}
