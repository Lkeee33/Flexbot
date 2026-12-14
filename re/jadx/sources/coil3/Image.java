package coil3;

import android.graphics.Canvas;

/* JADX INFO: compiled from: Image.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Image {
    void draw(Canvas canvas);

    int getHeight();

    boolean getShareable();

    long getSize();

    int getWidth();
}
