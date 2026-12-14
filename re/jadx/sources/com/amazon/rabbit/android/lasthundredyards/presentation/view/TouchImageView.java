package com.amazon.rabbit.android.lasthundredyards.presentation.view;

import a.V$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.appcompat.widget.AppCompatImageView;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.geostudiogam.model.AddressSuggestion$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.platform.metrics.StateEventScope;
import com.citibox.devices.domain.models.BleState;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TouchImageView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 «\u00012\u00020\u0001:\u0014¢\u0001£\u0001¤\u0001¥\u0001¦\u0001§\u0001¨\u0001©\u0001ª\u0001«\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u00107\u001a\u0002082\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u00109\u001a\u0002082\u0006\u0010:\u001a\u000204H\u0016J\u0010\u0010;\u001a\u0002082\b\u0010<\u001a\u0004\u0018\u000106J\u0010\u0010=\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u000102J\u0010\u0010?\u001a\u0002082\u0006\u0010@\u001a\u00020\nH\u0016J\u0010\u0010A\u001a\u0002082\u0006\u0010B\u001a\u00020CH\u0016J\u0012\u0010D\u001a\u0002082\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0012\u0010G\u001a\u0002082\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J\u0012\u0010J\u001a\u0002082\b\u0010K\u001a\u0004\u0018\u00010\u001fH\u0016J\n\u0010L\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010S\u001a\u000208H\u0002J\b\u0010T\u001a\u00020UH\u0016J\u0010\u0010V\u001a\u0002082\u0006\u0010\u0014\u001a\u00020UH\u0016J\u0010\u0010W\u001a\u0002082\u0006\u0010X\u001a\u00020YH\u0014J\u0010\u0010Z\u001a\u0002082\u0006\u0010[\u001a\u00020\\H\u0016J\u0006\u0010f\u001a\u000208J\u000e\u0010g\u001a\u0002082\u0006\u0010h\u001a\u00020\rJ\u001e\u0010g\u001a\u0002082\u0006\u0010h\u001a\u00020\r2\u0006\u0010i\u001a\u00020\r2\u0006\u0010j\u001a\u00020\rJ3\u0010g\u001a\u0002082\b\u0010h\u001a\u0004\u0018\u00010\r2\b\u0010i\u001a\u0004\u0018\u00010\r2\b\u0010j\u001a\u0004\u0018\u00010\r2\b\u0010k\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010lJ\u000e\u0010g\u001a\u0002082\u0006\u0010m\u001a\u00020\u0000J\u0016\u0010r\u001a\u0002082\u0006\u0010i\u001a\u00020\r2\u0006\u0010j\u001a\u00020\rJ\b\u0010s\u001a\u000208H\u0002J\b\u0010t\u001a\u000208H\u0002J \u0010u\u001a\u00020\r2\u0006\u0010v\u001a\u00020\r2\u0006\u0010w\u001a\u00020\r2\u0006\u0010x\u001a\u00020\rH\u0002J \u0010y\u001a\u00020\r2\u0006\u0010z\u001a\u00020\r2\u0006\u0010w\u001a\u00020\r2\u0006\u0010x\u001a\u00020\rH\u0002J\u001a\u0010\u007f\u001a\u0002082\u0007\u0010\u0080\u0001\u001a\u00020\n2\u0007\u0010\u0081\u0001\u001a\u00020\nH\u0014J\t\u0010\u0082\u0001\u001a\u000208H\u0002J$\u0010\u0083\u0001\u001a\u00020\n2\u0007\u0010\u0084\u0001\u001a\u00020\n2\u0007\u0010\u0085\u0001\u001a\u00020\n2\u0007\u0010\u0086\u0001\u001a\u00020\nH\u0002JN\u0010\u0087\u0001\u001a\u0002082\u0007\u0010\u0088\u0001\u001a\u00020\n2\b\u0010v\u001a\u0004\u0018\u00010\r2\u0007\u0010\u0089\u0001\u001a\u00020\r2\u0007\u0010\u008a\u0001\u001a\u00020\r2\u0007\u0010\u008b\u0001\u001a\u00020\n2\u0006\u0010w\u001a\u00020\n2\u0007\u0010\u008c\u0001\u001a\u00020\nH\u0002¢\u0006\u0003\u0010\u008d\u0001J\u0011\u0010\u008e\u0001\u001a\u0002082\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u008f\u0001\u001a\u00020!2\u0007\u0010\u0090\u0001\u001a\u00020\nJ\u0012\u0010\u0091\u0001\u001a\u00020!2\u0007\u0010\u0090\u0001\u001a\u00020\nH\u0016J4\u0010\u0092\u0001\u001a\u0002082\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u00012\u0006\u0010i\u001a\u00020\r2\u0006\u0010j\u001a\u00020\r2\u0007\u0010\u0095\u0001\u001a\u00020!H\u0002¢\u0006\u0003\u0010\u0096\u0001J$\u0010\u0097\u0001\u001a\u00020o2\u0007\u0010\u0098\u0001\u001a\u00020\r2\u0007\u0010\u0099\u0001\u001a\u00020\r2\u0007\u0010\u009a\u0001\u001a\u00020!H\u0002J\u001b\u0010\u009b\u0001\u001a\u00020o2\u0007\u0010\u009c\u0001\u001a\u00020\r2\u0007\u0010\u009d\u0001\u001a\u00020\rH\u0002J\u0015\u0010\u009e\u0001\u001a\u0002082\n\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002J\t\u0010¡\u0001\u001a\u000208H\u0002R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0018\u00010\u001dR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0018\u00010$R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010M\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0011\u0010O\u001a\u00020P8F¢\u0006\u0006\u001a\u0004\bQ\u0010RR$\u0010^\u001a\u00020\r2\u0006\u0010]\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u0010\u0010\"\u0004\b`\u0010aR$\u0010c\u001a\u00020\r2\u0006\u0010b\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010\u0010\"\u0004\be\u0010aR\u0013\u0010n\u001a\u0004\u0018\u00010o8F¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010{\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010\u0010R\u0014\u0010}\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u0010¨\u0006¬\u0001"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", "currentZoom", "getCurrentZoom", "()F", "currentMatrix", "Landroid/graphics/Matrix;", "prevMatrix", "state", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$State;", "minScale", "maxScale", "superMinScale", "superMaxScale", "matrixValues", "", "fling", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$Fling;", "imageScaleType", "Landroid/widget/ImageView$ScaleType;", "imageRenderedAtLeastOnce", "", "onDrawReady", "delayedZoomVariables", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$ZoomVariables;", "viewWidth", "viewHeight", "prevViewWidth", "prevViewHeight", "matchViewWidth", "matchViewHeight", "prevMatchViewWidth", "prevMatchViewHeight", "scaleDetector", "Landroid/view/ScaleGestureDetector;", "gestureDetector", "Landroid/view/GestureDetector;", "doubleTapListener", "Landroid/view/GestureDetector$OnDoubleTapListener;", "userTouchListener", "Landroid/view/View$OnTouchListener;", "touchImageViewListener", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$OnTouchImageViewListener;", "sharedConstructing", "", "setOnTouchListener", "onTouchListener", "setOnTouchImageViewListener", "onTouchImageViewListener", "setOnDoubleTapListener", "onDoubleTapListener", "setImageResource", "resId", "setImageBitmap", "bm", "Landroid/graphics/Bitmap;", "setImageDrawable", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "setImageURI", "uri", "Landroid/net/Uri;", "setScaleType", "type", "getScaleType", "isZoomed", "()Z", "zoomedRect", "Landroid/graphics/RectF;", "getZoomedRect", "()Landroid/graphics/RectF;", "savePreviousImageValues", "onSaveInstanceState", "Landroid/os/Parcelable;", "onRestoreInstanceState", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "max", "maxZoom", "getMaxZoom", "setMaxZoom", "(F)V", "min", "minZoom", "getMinZoom", "setMinZoom", "resetZoom", "setZoom", "scale", "focusX", "focusY", "scaleType", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Landroid/widget/ImageView$ScaleType;)V", "img", "scrollPosition", "Landroid/graphics/PointF;", "getScrollPosition", "()Landroid/graphics/PointF;", "setScrollPosition", "fixTrans", "fixScaleTrans", "getFixTrans", "trans", "viewSize", "contentSize", "getFixDragTrans", DeltaItinerarySyncManager.METRIC_ITINERARY_TYPE_DELTA, "imageWidth", "getImageWidth", "imageHeight", "getImageHeight", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "fitImageToView", "setViewSize", ConfigurationConstants.AttrKeys.mode, MetricsConfigurationConstants.SIZE_KEY, "drawableWidth", "translateMatrixAfterRotate", "axis", "prevImageSize", "imageSize", "prevViewSize", "drawableSize", "(ILjava/lang/Float;FFIII)V", "setState", "canScrollHorizontallyFroyo", "direction", "canScrollHorizontally", "scaleImage", "deltaScale", "", "stretchImageToSuper", "(Ljava/lang/Double;FFZ)V", "transformCoordTouchToBitmap", "x", "y", "clipToBitmap", "transformCoordBitmapToTouch", "bx", "by", "compatPostOnAnimation", "runnable", "Ljava/lang/Runnable;", "printMatrixInfo", StateEventScope.eventScopeName, "GestureListener", "OnTouchImageViewListener", "PrivateOnTouchListener", "ScaleListener", "DoubleTapZoom", "Fling", "CompatScroller", "ZoomVariables", "Companion", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TouchImageView extends AppCompatImageView {
    private static final String DEBUG = "DEBUG";
    private static final float SUPER_MAX_MULTIPLIER = 1.25f;
    private static final float SUPER_MIN_MULTIPLIER = 0.75f;
    private Matrix currentMatrix;
    private float currentZoom;
    private ZoomVariables delayedZoomVariables;
    private GestureDetector.OnDoubleTapListener doubleTapListener;
    private Fling fling;
    private GestureDetector gestureDetector;
    private boolean imageRenderedAtLeastOnce;
    private ImageView.ScaleType imageScaleType;
    private float matchViewHeight;
    private float matchViewWidth;
    private float[] matrixValues;
    private float maxScale;
    private float minScale;
    private boolean onDrawReady;
    private float prevMatchViewHeight;
    private float prevMatchViewWidth;
    private Matrix prevMatrix;
    private int prevViewHeight;
    private int prevViewWidth;
    private ScaleGestureDetector scaleDetector;
    private State state;
    private float superMaxScale;
    private float superMinScale;
    private OnTouchImageViewListener touchImageViewListener;
    private View.OnTouchListener userTouchListener;
    private int viewHeight;
    private int viewWidth;

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u001b\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$CompatScroller;", "", "context", "Landroid/content/Context;", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;Landroid/content/Context;)V", "overScroller", "Landroid/widget/OverScroller;", "getOverScroller", "()Landroid/widget/OverScroller;", "setOverScroller", "(Landroid/widget/OverScroller;)V", "fling", "", "startX", "", "startY", "velocityX", "velocityY", "minX", "maxX", "minY", "maxY", "(Ljava/lang/Integer;Ljava/lang/Integer;IIIIII)V", "forceFinished", BleState.FINISHED, "", "isFinished", "()Z", "computeScrollOffset", "currX", "getCurrX", "()I", "currY", "getCurrY", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class CompatScroller {
        private OverScroller overScroller;
        final /* synthetic */ TouchImageView this$0;

        public CompatScroller(TouchImageView touchImageView, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = touchImageView;
            this.overScroller = new OverScroller(context);
        }

        public final boolean computeScrollOffset() {
            OverScroller overScroller = this.overScroller;
            if (overScroller != null) {
                return overScroller.computeScrollOffset();
            }
            return false;
        }

        public final void fling(Integer startX, Integer startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
            OverScroller overScroller;
            if (startX == null || startY == null || (overScroller = this.overScroller) == null) {
                return;
            }
            overScroller.fling(startX.intValue(), startY.intValue(), velocityX, velocityY, minX, maxX, minY, maxY);
        }

        public final void forceFinished(boolean finished) {
            OverScroller overScroller = this.overScroller;
            if (overScroller != null) {
                overScroller.forceFinished(finished);
            }
        }

        public final int getCurrX() {
            OverScroller overScroller = this.overScroller;
            if (overScroller != null) {
                return overScroller.getCurrX();
            }
            return 0;
        }

        public final int getCurrY() {
            OverScroller overScroller = this.overScroller;
            if (overScroller != null) {
                return overScroller.getCurrY();
            }
            return 0;
        }

        public final OverScroller getOverScroller() {
            return this.overScroller;
        }

        public final boolean isFinished() {
            OverScroller overScroller = this.overScroller;
            if (overScroller != null) {
                return overScroller.isFinished();
            }
            return false;
        }

        public final void setOverScroller(OverScroller overScroller) {
            this.overScroller = overScroller;
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0003H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$DoubleTapZoom;", "Ljava/lang/Runnable;", "targetZoom", "", "focusX", "focusY", "stretchImageToSuper", "", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;FFFZ)V", Extras.INSTANT_OFFER_START_TIME, "", "startZoom", "bitmapX", "bitmapY", "interpolator", "Landroid/view/animation/AccelerateDecelerateInterpolator;", "startTouch", "Landroid/graphics/PointF;", "endTouch", "ZOOM_TIME", "run", "", "translateImageToCenterTouchPosition", WeightUnit.TONS, "interpolate", "calculateDeltaScale", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class DoubleTapZoom implements Runnable {
        private final float bitmapX;
        private final float bitmapY;
        private final PointF endTouch;
        private final long startTime;
        private final PointF startTouch;
        private final float startZoom;
        private final boolean stretchImageToSuper;
        private final float targetZoom;
        private final AccelerateDecelerateInterpolator interpolator = new AccelerateDecelerateInterpolator();
        private final float ZOOM_TIME = 500.0f;

        public DoubleTapZoom(float f2, float f3, float f4, boolean z2) {
            TouchImageView.this.setState(State.ANIMATE_ZOOM);
            this.startTime = System.currentTimeMillis();
            this.startZoom = TouchImageView.this.getCurrentZoom();
            this.targetZoom = f2;
            this.stretchImageToSuper = z2;
            PointF pointFTransformCoordTouchToBitmap = TouchImageView.this.transformCoordTouchToBitmap(f3, f4, false);
            float f5 = pointFTransformCoordTouchToBitmap.x;
            this.bitmapX = f5;
            float f6 = pointFTransformCoordTouchToBitmap.y;
            this.bitmapY = f6;
            this.startTouch = TouchImageView.this.transformCoordBitmapToTouch(f5, f6);
            this.endTouch = new PointF(TouchImageView.this.viewWidth / 2, TouchImageView.this.viewHeight / 2);
        }

        private final double calculateDeltaScale(float t2) {
            float f2 = this.startZoom;
            return ((double) V$$ExternalSyntheticOutline0.m(this.targetZoom, f2, t2, f2)) / ((double) TouchImageView.this.getCurrentZoom());
        }

        private final float interpolate() {
            return this.interpolator.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.startTime) / this.ZOOM_TIME));
        }

        private final void translateImageToCenterTouchPosition(float t2) {
            PointF pointF = this.startTouch;
            float f2 = pointF.x;
            PointF pointF2 = this.endTouch;
            float fM = V$$ExternalSyntheticOutline0.m(pointF2.x, f2, t2, f2);
            float f3 = pointF.y;
            float fM2 = V$$ExternalSyntheticOutline0.m(pointF2.y, f3, t2, f3);
            PointF pointFTransformCoordBitmapToTouch = TouchImageView.this.transformCoordBitmapToTouch(this.bitmapX, this.bitmapY);
            Matrix matrix = TouchImageView.this.currentMatrix;
            if (matrix != null) {
                matrix.postTranslate(fM - pointFTransformCoordBitmapToTouch.x, fM2 - pointFTransformCoordBitmapToTouch.y);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            float fInterpolate = interpolate();
            TouchImageView.this.scaleImage(Double.valueOf(calculateDeltaScale(fInterpolate)), this.bitmapX, this.bitmapY, this.stretchImageToSuper);
            translateImageToCenterTouchPosition(fInterpolate);
            TouchImageView.this.fixScaleTrans();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.currentMatrix);
            OnTouchImageViewListener onTouchImageViewListener = TouchImageView.this.touchImageViewListener;
            if (onTouchImageViewListener != null) {
                onTouchImageViewListener.onMove();
            }
            if (fInterpolate < 1.0f) {
                TouchImageView.this.compatPostOnAnimation(this);
            } else {
                TouchImageView.this.setState(State.NONE);
            }
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0016R \u0010\u0007\u001a\b\u0018\u00010\bR\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$Fling;", "Ljava/lang/Runnable;", "velocityX", "", "velocityY", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;II)V", "scroller", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$CompatScroller;", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;", "getScroller", "()Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$CompatScroller;", "setScroller", "(Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$CompatScroller;)V", "currX", "getCurrX", "()I", "setCurrX", "(I)V", "currY", "getCurrY", "setCurrY", "cancelFling", "", "run", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class Fling implements Runnable {
        private int currX;
        private int currY;
        private CompatScroller scroller;

        public Fling(int i2, int i3) {
            int iIntValue;
            int i4;
            int iIntValue2;
            int i5;
            TouchImageView.this.setState(State.FLING);
            Context context = TouchImageView.this.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.scroller = new CompatScroller(TouchImageView.this, context);
            Matrix matrix = TouchImageView.this.currentMatrix;
            if (matrix != null) {
                matrix.getValues(TouchImageView.this.matrixValues);
            }
            float[] fArr = TouchImageView.this.matrixValues;
            Integer numValueOf = fArr != null ? Integer.valueOf((int) fArr[2]) : null;
            float[] fArr2 = TouchImageView.this.matrixValues;
            Integer numValueOf2 = fArr2 != null ? Integer.valueOf((int) fArr2[5]) : null;
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.viewWidth) {
                iIntValue = TouchImageView.this.viewWidth - ((int) TouchImageView.this.getImageWidth());
                i4 = 0;
            } else {
                iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                i4 = iIntValue;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.viewHeight) {
                iIntValue2 = TouchImageView.this.viewHeight - ((int) TouchImageView.this.getImageHeight());
                i5 = 0;
            } else {
                iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
                i5 = iIntValue2;
            }
            CompatScroller compatScroller = this.scroller;
            if (compatScroller != null) {
                compatScroller.fling(numValueOf, numValueOf2, i2, i3, iIntValue, i4, iIntValue2, i5);
            }
            if (numValueOf != null) {
                this.currX = numValueOf.intValue();
            }
            if (numValueOf2 != null) {
                this.currY = numValueOf2.intValue();
            }
        }

        public final void cancelFling() {
            CompatScroller compatScroller = this.scroller;
            if (compatScroller != null) {
                TouchImageView.this.setState(State.NONE);
                compatScroller.forceFinished(true);
            }
        }

        public final int getCurrX() {
            return this.currX;
        }

        public final int getCurrY() {
            return this.currY;
        }

        public final CompatScroller getScroller() {
            return this.scroller;
        }

        @Override // java.lang.Runnable
        public void run() {
            OnTouchImageViewListener onTouchImageViewListener = TouchImageView.this.touchImageViewListener;
            if (onTouchImageViewListener != null) {
                onTouchImageViewListener.onMove();
            }
            CompatScroller compatScroller = this.scroller;
            if (compatScroller != null && compatScroller.isFinished()) {
                this.scroller = null;
                return;
            }
            CompatScroller compatScroller2 = this.scroller;
            if (compatScroller2 == null || !compatScroller2.computeScrollOffset()) {
                return;
            }
            CompatScroller compatScroller3 = this.scroller;
            int currX = compatScroller3 != null ? compatScroller3.getCurrX() : 0;
            CompatScroller compatScroller4 = this.scroller;
            int currY = compatScroller4 != null ? compatScroller4.getCurrY() : 0;
            int i2 = currX - this.currX;
            int i3 = currY - this.currY;
            this.currX = currX;
            this.currY = currY;
            Matrix matrix = TouchImageView.this.currentMatrix;
            if (matrix != null) {
                matrix.postTranslate(i2, i3);
            }
            TouchImageView.this.fixTrans();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.currentMatrix);
            TouchImageView.this.compatPostOnAnimation(this);
        }

        public final void setCurrX(int i2) {
            this.currX = i2;
        }

        public final void setCurrY(int i2) {
            this.currY = i2;
        }

        public final void setScroller(CompatScroller compatScroller) {
            this.scroller = compatScroller;
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J*\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;)V", "onSingleTapConfirmed", "", "e", "Landroid/view/MotionEvent;", "onLongPress", "", "onFling", "e1", "e2", "velocityX", "", "velocityY", "onDoubleTap", "onDoubleTapEvent", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
            boolean zOnDoubleTap = onDoubleTapListener != null ? onDoubleTapListener.onDoubleTap(e2) : false;
            if (TouchImageView.this.state != State.NONE) {
                return zOnDoubleTap;
            }
            TouchImageView.this.compatPostOnAnimation(TouchImageView.this.new DoubleTapZoom(TouchImageView.this.getCurrentZoom() == TouchImageView.this.minScale ? TouchImageView.this.maxScale : TouchImageView.this.minScale, e2.getX(), e2.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
            if (onDoubleTapListener != null) {
                return onDoubleTapListener.onDoubleTapEvent(e2);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            Fling fling = TouchImageView.this.fling;
            if (fling != null) {
                fling.cancelFling();
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.fling = touchImageView.new Fling((int) velocityX, (int) velocityY);
            TouchImageView touchImageView2 = TouchImageView.this;
            touchImageView2.compatPostOnAnimation(touchImageView2.fling);
            return super.onFling(e1, e2, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e2) {
            Intrinsics.checkNotNullParameter(e2, "e");
            GestureDetector.OnDoubleTapListener onDoubleTapListener = TouchImageView.this.doubleTapListener;
            return onDoubleTapListener != null ? onDoubleTapListener.onSingleTapConfirmed(e2) : TouchImageView.this.performClick();
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$OnTouchImageViewListener;", "", "onMove", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnTouchImageViewListener {
        void onMove();
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$PrivateOnTouchListener;", "Landroid/view/View$OnTouchListener;", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;)V", "last", "Landroid/graphics/PointF;", "onTouch", "", "v", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class PrivateOnTouchListener implements View.OnTouchListener {
        private final PointF last = new PointF();

        public PrivateOnTouchListener() {
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ad  */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v2, MotionEvent event) {
            Intrinsics.checkNotNullParameter(v2, "v");
            Intrinsics.checkNotNullParameter(event, "event");
            ScaleGestureDetector scaleGestureDetector = TouchImageView.this.scaleDetector;
            if (scaleGestureDetector != null) {
                scaleGestureDetector.onTouchEvent(event);
            }
            GestureDetector gestureDetector = TouchImageView.this.gestureDetector;
            if (gestureDetector != null) {
                gestureDetector.onTouchEvent(event);
            }
            PointF pointF = new PointF(event.getX(), event.getY());
            State state = TouchImageView.this.state;
            State state2 = State.NONE;
            if (state == state2 || TouchImageView.this.state == State.DRAG || TouchImageView.this.state == State.FLING) {
                int action = event.getAction();
                if (action == 0) {
                    this.last.set(pointF);
                    Fling fling = TouchImageView.this.fling;
                    if (fling != null) {
                        fling.cancelFling();
                    }
                    TouchImageView.this.setState(State.DRAG);
                } else if (action == 1) {
                    TouchImageView.this.setState(state2);
                } else if (action != 2) {
                    if (action == 6) {
                        TouchImageView.this.setState(state2);
                    }
                } else if (TouchImageView.this.state == State.DRAG) {
                    float f2 = pointF.x;
                    PointF pointF2 = this.last;
                    float f3 = f2 - pointF2.x;
                    float f4 = pointF.y - pointF2.y;
                    TouchImageView touchImageView = TouchImageView.this;
                    float fixDragTrans = touchImageView.getFixDragTrans(f3, touchImageView.viewWidth, TouchImageView.this.getImageWidth());
                    TouchImageView touchImageView2 = TouchImageView.this;
                    float fixDragTrans2 = touchImageView2.getFixDragTrans(f4, touchImageView2.viewHeight, TouchImageView.this.getImageHeight());
                    Matrix matrix = TouchImageView.this.currentMatrix;
                    if (matrix != null) {
                        matrix.postTranslate(fixDragTrans, fixDragTrans2);
                    }
                    TouchImageView.this.fixTrans();
                    this.last.set(pointF.x, pointF.y);
                }
            }
            TouchImageView touchImageView3 = TouchImageView.this;
            touchImageView3.setImageMatrix(touchImageView3.currentMatrix);
            View.OnTouchListener onTouchListener = TouchImageView.this.userTouchListener;
            if (onTouchListener != null) {
                onTouchListener.onTouch(v2, event);
            }
            OnTouchImageViewListener onTouchImageViewListener = TouchImageView.this.touchImageViewListener;
            if (onTouchImageViewListener != null) {
                onTouchImageViewListener.onMove();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$ScaleListener;", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;)V", "onScaleBegin", "", "detector", "Landroid/view/ScaleGestureDetector;", "onScale", "onScaleEnd", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            TouchImageView.this.scaleImage(Double.valueOf(detector.getScaleFactor()), detector.getFocusX(), detector.getFocusY(), true);
            OnTouchImageViewListener onTouchImageViewListener = TouchImageView.this.touchImageViewListener;
            if (onTouchImageViewListener != null) {
                onTouchImageViewListener.onMove();
            }
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            TouchImageView.this.setState(State.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            super.onScaleEnd(detector);
            TouchImageView.this.setState(State.NONE);
            float currentZoom = TouchImageView.this.getCurrentZoom();
            boolean z2 = true;
            if (TouchImageView.this.getCurrentZoom() > TouchImageView.this.maxScale) {
                currentZoom = TouchImageView.this.maxScale;
            } else if (TouchImageView.this.getCurrentZoom() < TouchImageView.this.minScale) {
                currentZoom = TouchImageView.this.minScale;
            } else {
                z2 = false;
            }
            float f2 = currentZoom;
            if (z2) {
                TouchImageView touchImageView = TouchImageView.this;
                TouchImageView.this.compatPostOnAnimation(touchImageView.new DoubleTapZoom(f2, touchImageView.viewWidth / 2, TouchImageView.this.viewHeight / 2, true));
            }
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$State;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "DRAG", "ZOOM", "FLING", "ANIMATE_ZOOM", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: TouchImageView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView$ZoomVariables;", "", "scale", "", "focusX", "focusY", "scaleType", "Landroid/widget/ImageView$ScaleType;", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/presentation/view/TouchImageView;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Landroid/widget/ImageView$ScaleType;)V", "getScale", "()Ljava/lang/Float;", "setScale", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getFocusX", "setFocusX", "getFocusY", "setFocusY", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class ZoomVariables {
        private Float focusX;
        private Float focusY;
        private Float scale;
        private ImageView.ScaleType scaleType;

        public ZoomVariables(Float f2, Float f3, Float f4, ImageView.ScaleType scaleType) {
            this.scale = f2;
            this.focusX = f3;
            this.focusY = f4;
            this.scaleType = scaleType;
        }

        public final Float getFocusX() {
            return this.focusX;
        }

        public final Float getFocusY() {
            return this.focusY;
        }

        public final Float getScale() {
            return this.scale;
        }

        public final ImageView.ScaleType getScaleType() {
            return this.scaleType;
        }

        public final void setFocusX(Float f2) {
            this.focusX = f2;
        }

        public final void setFocusY(Float f2) {
            this.focusY = f2;
        }

        public final void setScale(Float f2) {
            this.scale = f2;
        }

        public final void setScaleType(ImageView.ScaleType scaleType) {
            this.scaleType = scaleType;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        sharedConstructing(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        sharedConstructing(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        sharedConstructing(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void compatPostOnAnimation(Runnable runnable) {
        postOnAnimation(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0128  */
    private final void fitImageToView() {
        Matrix matrix;
        float[] fArr;
        Float fValueOf;
        Matrix matrix2;
        if (getDrawable() == null || getDrawable().getIntrinsicWidth() == 0 || getDrawable().getIntrinsicHeight() == 0 || this.currentMatrix == null || this.prevMatrix == null) {
            return;
        }
        int intrinsicWidth = getDrawable().getIntrinsicWidth();
        int intrinsicHeight = getDrawable().getIntrinsicHeight();
        float f2 = intrinsicWidth;
        float fMax = this.viewWidth / f2;
        float f3 = intrinsicHeight;
        float f4 = this.viewHeight / f3;
        ImageView.ScaleType scaleType = this.imageScaleType;
        int i2 = scaleType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[scaleType.ordinal()];
        if (i2 == 1) {
            fMax = 1.0f;
        } else if (i2 == 2) {
            fMax = Math.max(fMax, f4);
        } else {
            if (i2 != 3) {
                if (i2 == 4) {
                    fMax = Math.min(fMax, f4);
                } else if (i2 != 5) {
                    throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
                }
                int i3 = this.viewWidth;
                float f5 = i3 - (fMax * f2);
                int i4 = this.viewHeight;
                float f6 = i4 - (f4 * f3);
                this.matchViewWidth = i3 - f5;
                this.matchViewHeight = i4 - f6;
                if (!isZoomed() || this.imageRenderedAtLeastOnce) {
                    if (this.prevMatchViewWidth != 0.0f || this.prevMatchViewHeight == 0.0f) {
                        savePreviousImageValues();
                    }
                    matrix = this.prevMatrix;
                    if (matrix != null) {
                        matrix.getValues(this.matrixValues);
                    }
                    fArr = this.matrixValues;
                    if (fArr != null) {
                        fArr[0] = (this.matchViewWidth / f2) * this.currentZoom;
                    }
                    if (fArr != null) {
                        fArr[4] = (this.matchViewHeight / f3) * this.currentZoom;
                    }
                    if (fArr != null) {
                        fValueOf = Float.valueOf(fArr[2]);
                    } else {
                        fValueOf = null;
                    }
                    float[] fArr2 = this.matrixValues;
                    Float fValueOf2 = fArr2 != null ? Float.valueOf(fArr2[5]) : null;
                    translateMatrixAfterRotate(2, fValueOf, this.currentZoom * this.prevMatchViewWidth, getImageWidth(), this.prevViewWidth, this.viewWidth, intrinsicWidth);
                    translateMatrixAfterRotate(5, fValueOf2, this.prevMatchViewHeight * this.currentZoom, getImageHeight(), this.prevViewHeight, this.viewHeight, intrinsicHeight);
                    matrix2 = this.currentMatrix;
                    if (matrix2 != null) {
                        matrix2.setValues(this.matrixValues);
                    }
                } else {
                    Matrix matrix3 = this.currentMatrix;
                    if (matrix3 != null) {
                        matrix3.setScale(fMax, f4);
                    }
                    Matrix matrix4 = this.currentMatrix;
                    if (matrix4 != null) {
                        float f7 = 2;
                        matrix4.postTranslate(f5 / f7, f6 / f7);
                    }
                    this.currentZoom = 1.0f;
                }
                fixTrans();
                setImageMatrix(this.currentMatrix);
            }
            float fMin = Math.min(1.0f, Math.min(fMax, f4));
            fMax = Math.min(fMin, fMin);
        }
        f4 = fMax;
        int i5 = this.viewWidth;
        float f8 = i5 - (fMax * f2);
        int i6 = this.viewHeight;
        float f9 = i6 - (f4 * f3);
        this.matchViewWidth = i5 - f8;
        this.matchViewHeight = i6 - f9;
        if (isZoomed()) {
            if (this.prevMatchViewWidth != 0.0f) {
                savePreviousImageValues();
            } else {
                savePreviousImageValues();
            }
            matrix = this.prevMatrix;
            if (matrix != null) {
                matrix.getValues(this.matrixValues);
            }
            fArr = this.matrixValues;
            if (fArr != null) {
                fArr[0] = (this.matchViewWidth / f2) * this.currentZoom;
            }
            if (fArr != null) {
                fArr[4] = (this.matchViewHeight / f3) * this.currentZoom;
            }
            if (fArr != null) {
                fValueOf = Float.valueOf(fArr[2]);
            } else {
                fValueOf = null;
            }
            float[] fArr3 = this.matrixValues;
            Float fValueOf3 = fArr3 != null ? Float.valueOf(fArr3[5]) : null;
            translateMatrixAfterRotate(2, fValueOf, this.currentZoom * this.prevMatchViewWidth, getImageWidth(), this.prevViewWidth, this.viewWidth, intrinsicWidth);
            translateMatrixAfterRotate(5, fValueOf3, this.prevMatchViewHeight * this.currentZoom, getImageHeight(), this.prevViewHeight, this.viewHeight, intrinsicHeight);
            matrix2 = this.currentMatrix;
            if (matrix2 != null) {
                matrix2.setValues(this.matrixValues);
            }
        } else {
            if (this.prevMatchViewWidth != 0.0f) {
                savePreviousImageValues();
            } else {
                savePreviousImageValues();
            }
            matrix = this.prevMatrix;
            if (matrix != null) {
                matrix.getValues(this.matrixValues);
            }
            fArr = this.matrixValues;
            if (fArr != null) {
                fArr[0] = (this.matchViewWidth / f2) * this.currentZoom;
            }
            if (fArr != null) {
                fArr[4] = (this.matchViewHeight / f3) * this.currentZoom;
            }
            if (fArr != null) {
                fValueOf = Float.valueOf(fArr[2]);
            } else {
                fValueOf = null;
            }
            float[] fArr4 = this.matrixValues;
            Float fValueOf4 = fArr4 != null ? Float.valueOf(fArr4[5]) : null;
            translateMatrixAfterRotate(2, fValueOf, this.currentZoom * this.prevMatchViewWidth, getImageWidth(), this.prevViewWidth, this.viewWidth, intrinsicWidth);
            translateMatrixAfterRotate(5, fValueOf4, this.prevMatchViewHeight * this.currentZoom, getImageHeight(), this.prevViewHeight, this.viewHeight, intrinsicHeight);
            matrix2 = this.currentMatrix;
            if (matrix2 != null) {
                matrix2.setValues(this.matrixValues);
            }
        }
        fixTrans();
        setImageMatrix(this.currentMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fixScaleTrans() {
        float[] fArr;
        float[] fArr2;
        fixTrans();
        Matrix matrix = this.currentMatrix;
        if (matrix != null) {
            matrix.getValues(this.matrixValues);
        }
        float imageWidth = getImageWidth();
        int i2 = this.viewWidth;
        if (imageWidth < i2 && (fArr2 = this.matrixValues) != null) {
            fArr2[2] = (i2 - getImageWidth()) / 2;
        }
        float imageHeight = getImageHeight();
        int i3 = this.viewHeight;
        if (imageHeight < i3 && (fArr = this.matrixValues) != null) {
            fArr[5] = (i3 - getImageHeight()) / 2;
        }
        Matrix matrix2 = this.currentMatrix;
        if (matrix2 != null) {
            matrix2.setValues(this.matrixValues);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fixTrans() {
        Matrix matrix;
        Matrix matrix2 = this.currentMatrix;
        if (matrix2 != null) {
            matrix2.getValues(this.matrixValues);
        }
        float[] fArr = this.matrixValues;
        Float fValueOf = fArr != null ? Float.valueOf(fArr[2]) : null;
        float[] fArr2 = this.matrixValues;
        Float fValueOf2 = fArr2 != null ? Float.valueOf(fArr2[5]) : null;
        Float fValueOf3 = fValueOf != null ? Float.valueOf(getFixTrans(fValueOf.floatValue(), this.viewWidth, getImageWidth())) : null;
        Float fValueOf4 = fValueOf2 != null ? Float.valueOf(getFixTrans(fValueOf2.floatValue(), this.viewHeight, getImageHeight())) : null;
        if ((Intrinsics.areEqual(fValueOf3, 0.0f) && Intrinsics.areEqual(fValueOf4, 0.0f)) || fValueOf3 == null || fValueOf4 == null || (matrix = this.currentMatrix) == null) {
            return;
        }
        matrix.postTranslate(fValueOf3.floatValue(), fValueOf4.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getFixDragTrans(float delta, float viewSize, float contentSize) {
        if (contentSize <= viewSize) {
            return 0.0f;
        }
        return delta;
    }

    private final float getFixTrans(float trans, float viewSize, float contentSize) {
        float f2;
        float f3;
        if (contentSize <= viewSize) {
            f3 = viewSize - contentSize;
            f2 = 0.0f;
        } else {
            f2 = viewSize - contentSize;
            f3 = 0.0f;
        }
        if (trans < f2) {
            return (-trans) + f2;
        }
        if (trans > f3) {
            return (-trans) + f3;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageHeight() {
        return this.matchViewHeight * this.currentZoom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getImageWidth() {
        return this.matchViewWidth * this.currentZoom;
    }

    private final void printMatrixInfo() {
        float[] fArr = new float[9];
        Matrix matrix = this.currentMatrix;
        if (matrix != null) {
            matrix.getValues(fArr);
        }
    }

    private final void savePreviousImageValues() {
        Matrix matrix = this.currentMatrix;
        if (matrix == null || this.viewHeight == 0 || this.viewWidth == 0) {
            return;
        }
        if (matrix != null) {
            matrix.getValues(this.matrixValues);
        }
        Matrix matrix2 = this.prevMatrix;
        if (matrix2 != null) {
            matrix2.setValues(this.matrixValues);
        }
        this.prevMatchViewHeight = this.matchViewHeight;
        this.prevMatchViewWidth = this.matchViewWidth;
        this.prevViewHeight = this.viewHeight;
        this.prevViewWidth = this.viewWidth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleImage(Double deltaScale, float focusX, float focusY, boolean stretchImageToSuper) {
        float f2;
        float f3;
        if (stretchImageToSuper) {
            f2 = this.superMinScale;
            f3 = this.superMaxScale;
        } else {
            f2 = this.minScale;
            f3 = this.maxScale;
        }
        float f4 = this.currentZoom;
        float fDoubleValue = (deltaScale != null ? (float) deltaScale.doubleValue() : f4) * f4;
        this.currentZoom = fDoubleValue;
        if (fDoubleValue > f3) {
            this.currentZoom = f3;
            deltaScale = Double.valueOf(f3 / f4);
        } else if (fDoubleValue < f2) {
            this.currentZoom = f2;
            deltaScale = Double.valueOf(f2 / f4);
        }
        if (deltaScale != null) {
            double dDoubleValue = deltaScale.doubleValue();
            Matrix matrix = this.currentMatrix;
            if (matrix != null) {
                float f5 = (float) dDoubleValue;
                matrix.postScale(f5, f5, focusX, focusY);
            }
        }
        fixScaleTrans();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(State state) {
        this.state = state;
    }

    private final int setViewSize(int mode, int size, int drawableWidth) {
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : drawableWidth;
        }
        return Math.min(drawableWidth, size);
    }

    private final void sharedConstructing(Context context) {
        setClickable(true);
        this.scaleDetector = new ScaleGestureDetector(context, new ScaleListener());
        this.gestureDetector = new GestureDetector(context, new GestureListener());
        this.currentMatrix = new Matrix();
        this.prevMatrix = new Matrix();
        this.matrixValues = new float[9];
        this.currentZoom = 1.0f;
        if (this.imageScaleType == null) {
            this.imageScaleType = ImageView.ScaleType.FIT_CENTER;
        }
        this.minScale = 1.0f;
        this.maxScale = 3.0f;
        this.superMinScale = 1.0f * 0.75f;
        this.superMaxScale = 3.0f * SUPER_MAX_MULTIPLIER;
        setImageMatrix(this.currentMatrix);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.onDrawReady = false;
        super.setOnTouchListener(new PrivateOnTouchListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PointF transformCoordBitmapToTouch(float bx, float by) {
        Matrix matrix = this.currentMatrix;
        if (matrix != null) {
            matrix.getValues(this.matrixValues);
        }
        float intrinsicWidth = bx / getDrawable().getIntrinsicWidth();
        float intrinsicHeight = by / getDrawable().getIntrinsicHeight();
        float[] fArr = this.matrixValues;
        float imageWidth = (getImageWidth() * intrinsicWidth) + (fArr != null ? fArr[2] : 0.0f);
        float[] fArr2 = this.matrixValues;
        return new PointF(imageWidth, (getImageHeight() * intrinsicHeight) + (fArr2 != null ? fArr2[5] : 0.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PointF transformCoordTouchToBitmap(float x2, float y2, boolean clipToBitmap) {
        Matrix matrix = this.currentMatrix;
        if (matrix != null) {
            matrix.getValues(this.matrixValues);
        }
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.matrixValues;
        float f2 = fArr != null ? fArr[2] : 0.0f;
        float f3 = fArr != null ? fArr[5] : 0.0f;
        float imageWidth = ((x2 - f2) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((y2 - f3) * intrinsicHeight) / getImageHeight();
        if (clipToBitmap) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    private final void translateMatrixAfterRotate(int axis, Float trans, float prevImageSize, float imageSize, int prevViewSize, int viewSize, int drawableSize) {
        float f2 = viewSize;
        if (imageSize < f2) {
            float[] fArr = this.matrixValues;
            if (fArr != null) {
                fArr[axis] = AddressSuggestion$$ExternalSyntheticOutline1.m(drawableSize, fArr != null ? fArr[0] : 0.0f, f2, 0.5f);
                return;
            }
            return;
        }
        if (trans != null && trans.floatValue() > 0.0f) {
            float[] fArr2 = this.matrixValues;
            if (fArr2 != null) {
                fArr2[axis] = -((imageSize - f2) * 0.5f);
                return;
            }
            return;
        }
        float fAbs = ((prevViewSize * 0.5f) + Math.abs(trans != null ? trans.floatValue() : 0.0f)) / prevImageSize;
        float[] fArr3 = this.matrixValues;
        if (fArr3 != null) {
            fArr3[axis] = -((fAbs * imageSize) - (f2 * 0.5f));
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        Matrix matrix = this.currentMatrix;
        if (matrix != null) {
            matrix.getValues(this.matrixValues);
        }
        float[] fArr = this.matrixValues;
        Float fValueOf = fArr != null ? Float.valueOf(fArr[2]) : null;
        if (getImageWidth() < this.viewWidth) {
            return false;
        }
        if (fValueOf == null || fValueOf.floatValue() < -1.0f || direction >= 0) {
            return fValueOf == null || (Math.abs(fValueOf.floatValue()) + ((float) this.viewWidth)) + ((float) 1) < getImageWidth() || direction <= 0;
        }
        return false;
    }

    public final boolean canScrollHorizontallyFroyo(int direction) {
        return canScrollHorizontally(direction);
    }

    public final float getCurrentZoom() {
        return this.currentZoom;
    }

    /* JADX INFO: renamed from: getMaxZoom, reason: from getter */
    public final float getMaxScale() {
        return this.maxScale;
    }

    /* JADX INFO: renamed from: getMinZoom, reason: from getter */
    public final float getMinScale() {
        return this.minScale;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.imageScaleType;
    }

    public final PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFTransformCoordTouchToBitmap = transformCoordTouchToBitmap(this.viewWidth / 2, this.viewHeight / 2, true);
        pointFTransformCoordTouchToBitmap.x /= intrinsicWidth;
        pointFTransformCoordTouchToBitmap.y /= intrinsicHeight;
        return pointFTransformCoordTouchToBitmap;
    }

    public final RectF getZoomedRect() {
        if (this.imageScaleType == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFTransformCoordTouchToBitmap = transformCoordTouchToBitmap(0.0f, 0.0f, true);
        PointF pointFTransformCoordTouchToBitmap2 = transformCoordTouchToBitmap(this.viewWidth, this.viewHeight, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFTransformCoordTouchToBitmap.x / intrinsicWidth, pointFTransformCoordTouchToBitmap.y / intrinsicHeight, pointFTransformCoordTouchToBitmap2.x / intrinsicWidth, pointFTransformCoordTouchToBitmap2.y / intrinsicHeight);
    }

    public final boolean isZoomed() {
        return !(this.currentZoom == 1.0f);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        savePreviousImageValues();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.onDrawReady = true;
        this.imageRenderedAtLeastOnce = true;
        ZoomVariables zoomVariables = this.delayedZoomVariables;
        if (zoomVariables != null) {
            setZoom(zoomVariables.getScale(), zoomVariables.getFocusX(), zoomVariables.getFocusY(), zoomVariables.getScaleType());
            this.delayedZoomVariables = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        this.viewWidth = setViewSize(mode, size, intrinsicWidth);
        int viewSize = setViewSize(mode2, size2, intrinsicHeight);
        this.viewHeight = viewSize;
        setMeasuredDimension(this.viewWidth, viewSize);
        fitImageToView();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof Bundle)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        this.currentZoom = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.matrixValues = floatArray;
        Matrix matrix = this.prevMatrix;
        if (matrix != null) {
            matrix.setValues(floatArray);
        }
        this.prevMatchViewHeight = bundle.getFloat("matchViewHeight");
        this.prevMatchViewWidth = bundle.getFloat("matchViewWidth");
        this.prevViewHeight = bundle.getInt("viewHeight");
        this.prevViewWidth = bundle.getInt("viewWidth");
        this.imageRenderedAtLeastOnce = bundle.getBoolean("imageRendered");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.currentZoom);
        bundle.putFloat("matchViewHeight", this.matchViewHeight);
        bundle.putFloat("matchViewWidth", this.matchViewWidth);
        bundle.putInt("viewWidth", this.viewWidth);
        bundle.putInt("viewHeight", this.viewHeight);
        Matrix matrix = this.currentMatrix;
        if (matrix != null) {
            matrix.getValues(this.matrixValues);
        }
        bundle.putFloatArray("matrix", this.matrixValues);
        bundle.putBoolean("imageRendered", this.imageRenderedAtLeastOnce);
        return bundle;
    }

    public final void resetZoom() {
        this.currentZoom = 1.0f;
        fitImageToView();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bm) {
        Intrinsics.checkNotNullParameter(bm, "bm");
        super.setImageBitmap(bm);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int resId) {
        super.setImageResource(resId);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        savePreviousImageValues();
        fitImageToView();
    }

    public final void setMaxZoom(float f2) {
        this.maxScale = f2;
        this.superMaxScale = f2 * SUPER_MAX_MULTIPLIER;
    }

    public final void setMinZoom(float f2) {
        this.minScale = f2;
        this.superMinScale = f2 * 0.75f;
    }

    public final void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.doubleTapListener = onDoubleTapListener;
    }

    public final void setOnTouchImageViewListener(OnTouchImageViewListener onTouchImageViewListener) {
        this.touchImageViewListener = onTouchImageViewListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        Intrinsics.checkNotNullParameter(onTouchListener, "onTouchListener");
        this.userTouchListener = onTouchListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType type) {
        if (type == ImageView.ScaleType.FIT_START || type == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (type == scaleType) {
            super.setScaleType(scaleType);
            return;
        }
        this.imageScaleType = type;
        if (this.onDrawReady) {
            setZoom(this);
        }
    }

    public final void setScrollPosition(float focusX, float focusY) {
        setZoom(this.currentZoom, focusX, focusY);
    }

    public final void setZoom(float scale) {
        setZoom(scale, 0.5f, 0.5f);
    }

    public final void setZoom(float scale, float focusX, float focusY) {
        setZoom(Float.valueOf(scale), Float.valueOf(focusX), Float.valueOf(focusY), this.imageScaleType);
    }

    public final void setZoom(TouchImageView img) {
        Intrinsics.checkNotNullParameter(img, "img");
        PointF scrollPosition = img.getScrollPosition();
        setZoom(Float.valueOf(img.currentZoom), scrollPosition != null ? Float.valueOf(scrollPosition.x) : null, scrollPosition != null ? Float.valueOf(scrollPosition.y) : null, img.getScaleType());
    }

    public final void setZoom(Float scale, Float focusX, Float focusY, ImageView.ScaleType scaleType) {
        if (!this.onDrawReady) {
            this.delayedZoomVariables = new ZoomVariables(scale, focusX, focusY, scaleType);
            return;
        }
        if (scaleType != this.imageScaleType) {
            setScaleType(scaleType);
        }
        resetZoom();
        scaleImage(scale != null ? Double.valueOf(scale.floatValue()) : null, this.viewWidth / 2, this.viewHeight / 2, true);
        Matrix matrix = this.currentMatrix;
        if (matrix != null) {
            matrix.getValues(this.matrixValues);
        }
        if (focusX != null) {
            float fFloatValue = focusX.floatValue();
            float[] fArr = this.matrixValues;
            if (fArr != null) {
                fArr[2] = -((fFloatValue * getImageWidth()) - (this.viewWidth * 0.5f));
            }
        }
        if (focusY != null) {
            float fFloatValue2 = focusY.floatValue();
            float[] fArr2 = this.matrixValues;
            if (fArr2 != null) {
                fArr2[5] = -((fFloatValue2 * getImageHeight()) - (this.viewHeight * 0.5f));
            }
        }
        Matrix matrix2 = this.currentMatrix;
        if (matrix2 != null) {
            matrix2.setValues(this.matrixValues);
        }
        fixTrans();
        setImageMatrix(this.currentMatrix);
    }
}
