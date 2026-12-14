package com.amazon.maps.engagement.widget.annotation.models;

import android.view.View;
import com.amazon.maps.engagement.sdk.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaAnnotation.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0018\b\u0010\u0018\u0000 *2\u00020\u0001:\u0003()*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\u001eR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\u001e¨\u0006+"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation;", "", "<init>", "()V", "id", "", "getId", "()I", "state", "Lcom/amazon/maps/engagement/widget/annotation/models/AnnotationState;", "getState", "()Lcom/amazon/maps/engagement/widget/annotation/models/AnnotationState;", "setState", "(Lcom/amazon/maps/engagement/widget/annotation/models/AnnotationState;)V", "imageResource", "getImageResource", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "x", "", "getX", "()F", "setX", "(F)V", "y", "getY", "setY", "width", "getWidth", "setWidth", "(I)V", "height", "getHeight", "setHeight", "colorID", "getColorID", "setColorID", "visibility", "getVisibility", "setVisibility", "Shapes", "Text", "Companion", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MediaAnnotation {
    public static final int HEIGHT = 300;
    public static final int TEXT_HEIGHT = 250;
    public static final int TEXT_WIDTH = 450;
    public static final int WIDTH = 300;
    public static final float X = 150.0f;
    public static final float Y = 150.0f;
    private final Integer imageResource;
    private int visibility;
    private final int id = View.generateViewId();
    private AnnotationState state = AnnotationState.NOT_DRAWN;
    private float x = 150.0f;
    private float y = 150.0f;
    private int width = 300;
    private int height = 300;
    private int colorID = R.color.maps_engagement_annotation_color;

    /* JADX INFO: compiled from: MediaAnnotation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes;", "Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation;", "<init>", "()V", "Pin", "Rectangle", "Circle", "Cross", "Arrow", "Check", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class Shapes extends MediaAnnotation {

        /* JADX INFO: compiled from: MediaAnnotation.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes$Arrow;", "Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes;", "<init>", "()V", "imageResource", "", "getImageResource", "()Ljava/lang/Integer;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Arrow extends Shapes {
            private final int imageResource = R.drawable.media_annotation_arrow_item;

            @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
            public Integer getImageResource() {
                return Integer.valueOf(this.imageResource);
            }
        }

        /* JADX INFO: compiled from: MediaAnnotation.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes$Check;", "Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes;", "<init>", "()V", "imageResource", "", "getImageResource", "()Ljava/lang/Integer;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Check extends Shapes {
            private final int imageResource = R.drawable.media_annotation_check_item;

            public Check() {
                setColorID(R.color.meridianForest400);
            }

            @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
            public Integer getImageResource() {
                return Integer.valueOf(this.imageResource);
            }
        }

        /* JADX INFO: compiled from: MediaAnnotation.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes$Circle;", "Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes;", "<init>", "()V", "imageResource", "", "getImageResource", "()Ljava/lang/Integer;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Circle extends Shapes {
            private final int imageResource = R.drawable.media_annotation_circle_item;

            @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
            public Integer getImageResource() {
                return Integer.valueOf(this.imageResource);
            }
        }

        /* JADX INFO: compiled from: MediaAnnotation.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes$Cross;", "Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes;", "<init>", "()V", "imageResource", "", "getImageResource", "()Ljava/lang/Integer;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Cross extends Shapes {
            private final int imageResource = R.drawable.media_annotation_cross_item;

            public Cross() {
                setColorID(R.color.meridianRed400);
            }

            @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
            public Integer getImageResource() {
                return Integer.valueOf(this.imageResource);
            }
        }

        /* JADX INFO: compiled from: MediaAnnotation.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes$Pin;", "Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes;", "<init>", "()V", "imageResource", "", "getImageResource", "()Ljava/lang/Integer;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Pin extends Shapes {
            private final int imageResource = R.drawable.media_annotation_geo_pin_item;

            @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
            public Integer getImageResource() {
                return Integer.valueOf(this.imageResource);
            }
        }

        /* JADX INFO: compiled from: MediaAnnotation.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes$Rectangle;", "Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Shapes;", "<init>", "()V", "imageResource", "", "getImageResource", "()Ljava/lang/Integer;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Rectangle extends Shapes {
            private final int imageResource = R.drawable.media_annotation_square_item;

            @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
            public Integer getImageResource() {
                return Integer.valueOf(this.imageResource);
            }
        }
    }

    /* JADX INFO: compiled from: MediaAnnotation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation$Text;", "Lcom/amazon/maps/engagement/widget/annotation/models/MediaAnnotation;", "<init>", "()V", "width", "", "getWidth", "()I", "setWidth", "(I)V", "height", "getHeight", "setHeight", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Text extends MediaAnnotation {
        private int width = 450;
        private int height = 250;

        @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
        public int getHeight() {
            return this.height;
        }

        @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
        public int getWidth() {
            return this.width;
        }

        @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
        public void setHeight(int i2) {
            this.height = i2;
        }

        @Override // com.amazon.maps.engagement.widget.annotation.models.MediaAnnotation
        public void setWidth(int i2) {
            this.width = i2;
        }
    }

    public final int getColorID() {
        return this.colorID;
    }

    public int getHeight() {
        return this.height;
    }

    public final int getId() {
        return this.id;
    }

    public Integer getImageResource() {
        return this.imageResource;
    }

    public final AnnotationState getState() {
        return this.state;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public int getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final void setColorID(int i2) {
        this.colorID = i2;
    }

    public void setHeight(int i2) {
        this.height = i2;
    }

    public final void setState(AnnotationState annotationState) {
        Intrinsics.checkNotNullParameter(annotationState, "<set-?>");
        this.state = annotationState;
    }

    public final void setVisibility(int i2) {
        this.visibility = i2;
    }

    public void setWidth(int i2) {
        this.width = i2;
    }

    public final void setX(float f2) {
        this.x = f2;
    }

    public final void setY(float f2) {
        this.y = f2;
    }
}
