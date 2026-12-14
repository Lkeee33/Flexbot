package org.tensorflow.lite.support.image;

/* JADX INFO: loaded from: classes21.dex */
public abstract class ImageProperties {
    private static final int DEFAULT_HEIGHT = -1;
    private static final int DEFAULT_WIDTH = -1;

    public static abstract class Builder {
    }

    public static Builder builder() {
        return new Builder() { // from class: org.tensorflow.lite.support.image.AutoValue_ImageProperties$Builder
        };
    }

    public abstract ColorSpaceType getColorSpaceType();

    public abstract int getHeight();

    public abstract int getWidth();
}
