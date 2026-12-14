package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.pdfviewer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.log.RLog;
import com.eze.api.EzeAPIConstants;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: PDFImageViewer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0003&'(B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/pdfviewer/PDFImageViewer;", "", "context", "Landroid/content/Context;", "imageView", "Landroid/widget/ImageView;", "<init>", "(Landroid/content/Context;Landroid/widget/ImageView;)V", "matrix", "Landroid/graphics/Matrix;", "savedMatrix", ConfigurationConstants.AttrKeys.mode, "", "startX", "", "startY", "oldDist", EzeAPIConstants.KEY_MID, "Landroid/graphics/PointF;", "scaleFactor", "maxZoom", "minZoom", "scaleGestureDetector", "Landroid/view/ScaleGestureDetector;", "gestureDetector", "Landroid/view/GestureDetector;", "loadPDF", "", "filePath", "", "renderPDF", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "getTouchSpacing", "getTouchMidPoint", "point", "Companion", "ScaleListener", "GestureListener", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PDFImageViewer {
    private static final int DRAG = 1;
    private static final int NONE = 0;
    private static final int ZOOM = 2;
    private final Context context;
    private final GestureDetector gestureDetector;
    private final ImageView imageView;
    private Matrix matrix;
    private final float maxZoom;
    private final PointF mid;
    private final float minZoom;
    private int mode;
    private float oldDist;
    private Matrix savedMatrix;
    private float scaleFactor;
    private final ScaleGestureDetector scaleGestureDetector;
    private float startX;
    private float startY;

    /* JADX INFO: compiled from: PDFImageViewer.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/pdfviewer/PDFImageViewer$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/pdfviewer/PDFImageViewer;)V", "onDoubleTap", "", "e", "Landroid/view/MotionEvent;", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            PDFImageViewer.this.matrix.setScale(2.0f, 2.0f, e2.getX(), e2.getY());
            PDFImageViewer.this.imageView.setImageMatrix(PDFImageViewer.this.matrix);
            return true;
        }
    }

    /* JADX INFO: compiled from: PDFImageViewer.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/pdfviewer/PDFImageViewer$ScaleListener;", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "<init>", "(Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/pdfviewer/PDFImageViewer;)V", "onScale", "", "detector", "Landroid/view/ScaleGestureDetector;", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            float scaleFactor = detector.getScaleFactor();
            PDFImageViewer.this.scaleFactor *= scaleFactor;
            if (PDFImageViewer.this.scaleFactor * scaleFactor >= PDFImageViewer.this.maxZoom || PDFImageViewer.this.scaleFactor * scaleFactor <= PDFImageViewer.this.minZoom) {
                return true;
            }
            PDFImageViewer.this.matrix.postScale(scaleFactor, scaleFactor, detector.getFocusX(), detector.getFocusY());
            return true;
        }
    }

    public PDFImageViewer(Context context, ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.context = context;
        this.imageView = imageView;
        this.matrix = new Matrix();
        this.savedMatrix = new Matrix();
        this.oldDist = 1.0f;
        this.mid = new PointF();
        this.scaleFactor = 1.0f;
        this.maxZoom = 5.0f;
        this.minZoom = 1.0f;
        this.scaleGestureDetector = new ScaleGestureDetector(context, new ScaleListener());
        this.gestureDetector = new GestureDetector(context, new GestureListener());
    }

    private final void getTouchMidPoint(PointF point, MotionEvent event) {
        float f2 = 2;
        point.set((event.getX(1) + event.getX(0)) / f2, (event.getY(1) + event.getY(0)) / f2);
    }

    private final float getTouchSpacing(MotionEvent event) {
        float x2 = event.getX(0) - event.getX(1);
        double y2 = event.getY(0) - event.getY(1);
        return (float) Math.sqrt((y2 * y2) + ((double) (x2 * x2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderPDF(String filePath) throws IOException {
        this.scaleFactor = 1.0f;
        this.matrix.reset();
        this.savedMatrix.reset();
        this.startX = 0.0f;
        this.startY = 0.0f;
        this.oldDist = 1.0f;
        File file = new File(filePath);
        String canonicalPath = this.context.getFilesDir().getCanonicalPath();
        String canonicalPath2 = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
        if (!StringsKt__StringsJVMKt.startsWith$default(canonicalPath2, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(canonicalPath, File.separator), false, 2, null)) {
            RLog.w("PDFImageViewer", "pdf file path is not valid", (Throwable) null);
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 268435456);
        PdfRenderer pdfRenderer = new PdfRenderer(parcelFileDescriptorOpen);
        PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(0);
        Intrinsics.checkNotNullExpressionValue(pageOpenPage, "openPage(...)");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(pageOpenPage.getWidth(), pageOpenPage.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        pageOpenPage.render(bitmapCreateBitmap, null, null, 1);
        pageOpenPage.close();
        pdfRenderer.close();
        this.imageView.setScaleType(ImageView.ScaleType.MATRIX);
        int width = this.imageView.getWidth();
        int height = this.imageView.getHeight();
        float f2 = width;
        float width2 = bitmapCreateBitmap.getWidth();
        float f3 = height;
        float height2 = bitmapCreateBitmap.getHeight();
        float fMin = Math.min(f2 / width2, f3 / height2);
        float f4 = 2;
        this.matrix.setScale(fMin, fMin);
        this.matrix.postTranslate((f2 - (width2 * fMin)) / f4, (f3 - (height2 * fMin)) / f4);
        this.imageView.setImageMatrix(this.matrix);
        this.imageView.setImageBitmap(bitmapCreateBitmap);
        parcelFileDescriptorOpen.close();
    }

    public final void loadPDF(final String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.imageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.amazon.rabbit.android.itinerary.brics.ewaybilldetails.pdfviewer.PDFImageViewer.loadPDF.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() throws IOException {
                PDFImageViewer.this.imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                PDFImageViewer.this.renderPDF(filePath);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.scaleGestureDetector.onTouchEvent(event);
        this.gestureDetector.onTouchEvent(event);
        int action = event.getAction() & 255;
        if (action == 0) {
            this.savedMatrix.set(this.matrix);
            this.startX = event.getX();
            this.startY = event.getY();
            this.mode = 1;
        } else if (action == 1) {
            this.mode = 0;
        } else if (action == 2) {
            int i2 = this.mode;
            if (i2 == 1) {
                this.matrix.set(this.savedMatrix);
                this.matrix.postTranslate(event.getX() - this.startX, event.getY() - this.startY);
            } else if (i2 == 2) {
                float touchSpacing = getTouchSpacing(event);
                if (touchSpacing > 10.0f) {
                    this.matrix.set(this.savedMatrix);
                    float f2 = touchSpacing / this.oldDist;
                    Matrix matrix = this.matrix;
                    PointF pointF = this.mid;
                    matrix.postScale(f2, f2, pointF.x, pointF.y);
                }
            }
        } else if (action == 5) {
            float touchSpacing2 = getTouchSpacing(event);
            this.oldDist = touchSpacing2;
            if (touchSpacing2 > 10.0f) {
                this.savedMatrix.set(this.matrix);
                getTouchMidPoint(this.mid, event);
                this.mode = 2;
            }
        } else if (action == 6) {
            this.mode = 0;
        }
        if (this.mode == 2 && this.imageView.getScaleType() == ImageView.ScaleType.FIT_CENTER) {
            this.imageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
        this.imageView.setImageMatrix(this.matrix);
        return true;
    }
}
