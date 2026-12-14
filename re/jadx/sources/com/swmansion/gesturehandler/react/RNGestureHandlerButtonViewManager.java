package com.swmansion.gesturehandler.react;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.camera.video.internal.encoder.EncoderImpl$$ExternalSyntheticLambda1;
import androidx.core.view.ViewGroupKt;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.facebook.react.R;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerDelegate;
import com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface;
import com.swmansion.gesturehandler.core.GestureHandler;
import com.swmansion.gesturehandler.core.HoverGestureHandler;
import com.swmansion.gesturehandler.core.NativeViewGestureHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: RNGestureHandlerButtonViewManager.kt */
/* JADX INFO: loaded from: classes19.dex */
@ReactModule(name = RNGestureHandlerButtonViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b/\b\u0007\u0018\u0000 d2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002cdB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0017J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0017J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0011H\u0017J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001bH\u0017J\u0018\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001bH\u0017J\u0018\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001bH\u0017J\u0018\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001bH\u0017J\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001bH\u0017J\u0018\u0010!\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001bH\u0017J\u0018\u0010\"\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001bH\u0017J\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010*\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010,\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001f\u0010.\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u001a\u0010/\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\tH\u0017J\u001a\u00101\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\tH\u0017J \u00103\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00104\u001a\u0002052\u0006\u0010\u001d\u001a\u000206H\u0002J\u0018\u00107\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u00108\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u00109\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010:\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010;\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010<\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010=\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010>\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010?\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010@\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010A\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010B\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u0018\u0010C\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000206H\u0017J\u001f\u0010D\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u0018\u0010F\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u0014H\u0017J\u0018\u0010H\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u0011H\u0017J\u0018\u0010J\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u0011H\u0017J\u0018\u0010L\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0014H\u0017J\u0018\u0010M\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0014H\u0017J\u0018\u0010N\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0014H\u0017J\u0018\u0010O\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0014H\u0017J\u0018\u0010P\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0011H\u0017J\u0018\u0010Q\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u001bH\u0017J\u0018\u0010S\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u001bH\u0017J\u0018\u0010U\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010V\u001a\u00020\u001bH\u0017J\u0018\u0010W\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010X\u001a\u00020\u001bH\u0017J\u001f\u0010Y\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010Z\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0002\u0010%J\u0018\u0010[\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020\u001bH\u0017J\u0018\u0010]\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\u001bH\u0017J\u001a\u0010_\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010`\u001a\u0004\u0018\u00010\tH\u0017J\u0010\u0010a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0014J\u0010\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007H\u0014R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$ButtonViewGroup;", "Lcom/facebook/react/viewmanagers/RNGestureHandlerButtonManagerInterface;", "<init>", "()V", "mDelegate", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "getName", "", "createViewInstance", "context", "Lcom/facebook/react/uimanager/ThemedReactContext;", "setForeground", "", "view", "useDrawableOnForeground", "", "setBackgroundColor", ViewProps.BACKGROUND_COLOR, "", "setBorderless", "useBorderlessDrawable", "setEnabled", "enabled", "setBorderWidth", ViewProps.BORDER_WIDTH, "", "setBorderLeftWidth", "value", "setBorderRightWidth", "setBorderTopWidth", "setBorderBottomWidth", "setBorderStartWidth", "setBorderEndWidth", "setBorderColor", ViewProps.BORDER_COLOR, "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$ButtonViewGroup;Ljava/lang/Integer;)V", "setBorderLeftColor", "setBorderRightColor", "setBorderTopColor", "setBorderBottomColor", "setBorderStartColor", "setBorderEndColor", "setBorderBlockColor", "setBorderBlockEndColor", "setBorderBlockStartColor", "setBorderStyle", "borderStyle", "setOverflow", ViewProps.OVERFLOW, "setBorderRadiusInternal", "prop", "Lcom/facebook/react/uimanager/style/BorderRadiusProp;", "Lcom/facebook/react/bridge/Dynamic;", "setBorderRadius", "setBorderTopLeftRadius", "setBorderTopRightRadius", "setBorderBottomRightRadius", "setBorderBottomLeftRadius", "setBorderTopStartRadius", "setBorderTopEndRadius", "setBorderBottomStartRadius", "setBorderBottomEndRadius", "setBorderEndEndRadius", "setBorderEndStartRadius", "setBorderStartEndRadius", "setBorderStartStartRadius", "setRippleColor", "rippleColor", "setRippleRadius", "rippleRadius", "setExclusive", "exclusive", "setTouchSoundDisabled", "touchSoundDisabled", "setTapAnimationInDuration", "setTapAnimationOutDuration", "setLongPressDuration", "setLongPressAnimationOutDuration", "setNeedsOffscreenAlphaCompositing", "setDefaultOpacity", "defaultOpacity", "setActiveOpacity", "targetOpacity", "setDefaultScale", "defaultScale", "setActiveScale", "activeScale", "setUnderlayColor", "underlayColor", "setDefaultUnderlayOpacity", "defaultUnderlayOpacity", "setActiveUnderlayOpacity", "activeUnderlayOpacity", "setPointerEvents", ViewProps.POINTER_EVENTS, "onAfterUpdateTransaction", "getDelegate", "ButtonViewGroup", "Companion", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RNGestureHandlerButtonViewManager extends ViewGroupManager<ButtonViewGroup> implements RNGestureHandlerButtonManagerInterface<ButtonViewGroup> {
    public static final String REACT_CLASS = "RNGestureHandlerButton";
    private final ViewManagerDelegate<ButtonViewGroup> mDelegate;

    /* JADX INFO: compiled from: RNGestureHandlerButtonViewManager.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 _2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001_B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR*\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0014R\"\u0010%\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010\u0014R\"\u0010(\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#\"\u0004\b*\u0010\u0014R\"\u0010+\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0010R\"\u00100\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.\"\u0004\b2\u0010\u0010R\"\u00103\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.\"\u0004\b5\u0010\u0010R\"\u00106\u001a\u00020\r8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.\"\u0004\b8\u0010\u0010R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010;\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R\"\u0010C\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010;\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?R\"\u0010F\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010;\u001a\u0004\bG\u0010=\"\u0004\bH\u0010?R.\u0010I\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0016\u001a\u0004\bJ\u0010\u0018\"\u0004\bK\u0010\u001aR\"\u0010L\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010;\u001a\u0004\bM\u0010=\"\u0004\bN\u0010?R*\u0010P\u001a\u0002092\u0006\u0010O\u001a\u0002098\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010;\u001a\u0004\bQ\u0010=\"\u0004\bR\u0010?R\"\u0010S\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010!\u001a\u0004\bT\u0010#\"\u0004\bU\u0010\u0014R\"\u0010W\u001a\u00020V8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010]\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010!\u001a\u0004\b]\u0010#\"\u0004\b^\u0010\u0014¨\u0006`"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$ButtonViewGroup;", "Landroid/view/ViewGroup;", "Lcom/swmansion/gesturehandler/core/NativeViewGestureHandler$NativeViewGestureHandlerHook;", "Lcom/facebook/react/uimanager/ReactPointerEventsView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", ViewProps.OVERFLOW, "", "setOverflow", "(Ljava/lang/String;)V", "", "color", "setBackgroundColor", "(I)V", "", "pressed", "setPressed", "(Z)V", "rippleColor", "Ljava/lang/Integer;", "getRippleColor", "()Ljava/lang/Integer;", "setRippleColor", "(Ljava/lang/Integer;)V", "radius", "rippleRadius", "getRippleRadius", "setRippleRadius", "useForeground", "useDrawableOnForeground", "Z", "getUseDrawableOnForeground", "()Z", "setUseDrawableOnForeground", "useBorderlessDrawable", "getUseBorderlessDrawable", "setUseBorderlessDrawable", "exclusive", "getExclusive", "setExclusive", "tapAnimationInDuration", "I", "getTapAnimationInDuration", "()I", "setTapAnimationInDuration", "tapAnimationOutDuration", "getTapAnimationOutDuration", "setTapAnimationOutDuration", "longPressDuration", "getLongPressDuration", "setLongPressDuration", "longPressAnimationOutDuration", "getLongPressAnimationOutDuration", "setLongPressAnimationOutDuration", "", "activeOpacity", "F", "getActiveOpacity", "()F", "setActiveOpacity", "(F)V", "defaultOpacity", "getDefaultOpacity", "setDefaultOpacity", "activeScale", "getActiveScale", "setActiveScale", "defaultScale", "getDefaultScale", "setDefaultScale", "underlayColor", "getUnderlayColor", "setUnderlayColor", "activeUnderlayOpacity", "getActiveUnderlayOpacity", "setActiveUnderlayOpacity", "value", "defaultUnderlayOpacity", "getDefaultUnderlayOpacity", "setDefaultUnderlayOpacity", ViewProps.NEEDS_OFFSCREEN_ALPHA_COMPOSITING, "getNeedsOffscreenAlphaCompositing", "setNeedsOffscreenAlphaCompositing", "Lcom/facebook/react/uimanager/PointerEvents;", ViewProps.POINTER_EVENTS, "Lcom/facebook/react/uimanager/PointerEvents;", "getPointerEvents", "()Lcom/facebook/react/uimanager/PointerEvents;", "setPointerEvents", "(Lcom/facebook/react/uimanager/PointerEvents;)V", "isTouched", "setTouched", "Companion", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ButtonViewGroup extends ViewGroup implements NativeViewGestureHandler.NativeViewGestureHandlerHook, ReactPointerEventsView {
        private static ButtonViewGroup soundResponder;
        private static ButtonViewGroup touchResponder;
        public float activeOpacity;
        public float activeScale;
        public float activeUnderlayOpacity;
        public boolean clipChildrenToShape;
        public AnimatorSet currentAnimator;
        public float defaultOpacity;
        public float defaultScale;
        public float defaultUnderlayOpacity;
        public boolean exclusive;
        public boolean isPointerInsideBounds;
        public boolean isTouched;
        public int lastAction;
        public long lastEventTime;
        public int longPressAnimationOutDuration;
        public int longPressDuration;
        public boolean needBackgroundUpdate;
        public boolean needsOffscreenAlphaCompositing;
        public EncoderImpl$$ExternalSyntheticLambda1 pendingPressOut;
        public PointerEvents pointerEvents;
        public long pressInTimestamp;
        public boolean receivedKeyEvent;
        public Integer rippleColor;
        public Integer rippleRadius;
        public RippleDrawable selectableDrawable;
        public int tapAnimationInDuration;
        public int tapAnimationOutDuration;
        public Integer underlayColor;
        public PaintDrawable underlayDrawable;
        public boolean useBorderlessDrawable;
        public boolean useDrawableOnForeground;
        private static TypedValue resolveOutValue = new TypedValue();
        private static View.OnClickListener dummyClickListener = new RNGestureHandlerButtonViewManager$ButtonViewGroup$$ExternalSyntheticLambda1();

        public ButtonViewGroup(Context context) {
            super(context);
            this.exclusive = true;
            this.tapAnimationInDuration = 50;
            this.tapAnimationOutDuration = 100;
            this.longPressDuration = -1;
            this.longPressAnimationOutDuration = -1;
            this.activeOpacity = 1.0f;
            this.defaultOpacity = 1.0f;
            this.activeScale = 1.0f;
            this.defaultScale = 1.0f;
            this.pointerEvents = PointerEvents.AUTO;
            this.lastEventTime = -1L;
            this.lastAction = -1;
            setOnClickListener(dummyClickListener);
            setClickable(true);
            setFocusable(true);
            this.needBackgroundUpdate = true;
            setClipChildren(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void animatePressOut$lambda$1(ButtonViewGroup buttonViewGroup, long j2) {
            buttonViewGroup.pendingPressOut = null;
            buttonViewGroup.animateTo(buttonViewGroup.defaultOpacity, buttonViewGroup.defaultScale, buttonViewGroup.defaultUnderlayOpacity, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void dummyClickListener$lambda$0(View view) {
        }

        public static boolean isChildTouched(Sequence sequence) {
            Iterator it = sequence.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view instanceof ButtonViewGroup) {
                    ButtonViewGroup buttonViewGroup = (ButtonViewGroup) view;
                    if (buttonViewGroup.isTouched || buttonViewGroup.isPressed()) {
                        return true;
                    }
                }
                if ((view instanceof ViewGroup) && isChildTouched(ViewGroupKt.getChildren((ViewGroup) view))) {
                    return true;
                }
            }
            return false;
        }

        public static /* synthetic */ boolean isChildTouched$default(ButtonViewGroup buttonViewGroup, Sequence sequence, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                sequence = ViewGroupKt.getChildren(buttonViewGroup);
            }
            buttonViewGroup.getClass();
            return isChildTouched(sequence);
        }

        @Override // com.swmansion.gesturehandler.core.NativeViewGestureHandler.NativeViewGestureHandlerHook
        public final void afterGestureEnd(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (touchResponder == this) {
                touchResponder = null;
                soundResponder = this;
            }
            this.isTouched = false;
        }

        public final void animatePressOut() {
            EncoderImpl$$ExternalSyntheticLambda1 encoderImpl$$ExternalSyntheticLambda1 = this.pendingPressOut;
            if (encoderImpl$$ExternalSyntheticLambda1 != null) {
                getHandler().removeCallbacks(encoderImpl$$ExternalSyntheticLambda1);
            }
            long j2 = this.tapAnimationInDuration;
            int i2 = this.tapAnimationOutDuration;
            long j3 = i2;
            long j4 = this.longPressDuration;
            int i3 = this.longPressAnimationOutDuration;
            if (i3 >= 0) {
                i2 = i3;
            }
            long j5 = i2;
            long jUptimeMillis = SystemClock.uptimeMillis() - this.pressInTimestamp;
            if (j4 >= 0 && jUptimeMillis >= j4) {
                animateTo(this.defaultOpacity, this.defaultScale, this.defaultUnderlayOpacity, j5);
                return;
            }
            if (jUptimeMillis >= j2) {
                animateTo(this.defaultOpacity, this.defaultScale, this.defaultUnderlayOpacity, j3);
                return;
            }
            if (((long) 2) * jUptimeMillis >= j3) {
                animateTo(this.defaultOpacity, this.defaultScale, this.defaultUnderlayOpacity, jUptimeMillis);
                return;
            }
            long j6 = j2 - jUptimeMillis;
            animateTo(this.activeOpacity, this.activeScale, this.activeUnderlayOpacity, j6);
            EncoderImpl$$ExternalSyntheticLambda1 encoderImpl$$ExternalSyntheticLambda2 = new EncoderImpl$$ExternalSyntheticLambda1(1, j3, this);
            this.pendingPressOut = encoderImpl$$ExternalSyntheticLambda2;
            getHandler().postDelayed(encoderImpl$$ExternalSyntheticLambda2, (long) (ValueAnimator.getDurationScale() * j6));
        }

        public final void animateTo(float f2, float f3, float f4, long j2) {
            boolean z2 = (this.activeOpacity == 1.0f && this.defaultOpacity == 1.0f) ? false : true;
            boolean z3 = (this.activeScale == 1.0f && this.defaultScale == 1.0f) ? false : true;
            boolean z4 = (this.activeUnderlayOpacity == this.defaultUnderlayOpacity || this.underlayDrawable == null) ? false : true;
            if (z2 || z3 || z4) {
                AnimatorSet animatorSet = this.currentAnimator;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.currentAnimator = null;
                float durationScale = (long) (j2 * ValueAnimator.getDurationScale());
                Display display = getDisplay();
                if (durationScale < (display != null ? ExtensionsKt.getMinimumFrameTime(display) : 16.0f)) {
                    if (z2) {
                        setAlpha(f2);
                    }
                    if (z3) {
                        setScaleX(f3);
                        setScaleY(f3);
                    }
                    if (z4) {
                        PaintDrawable paintDrawable = this.underlayDrawable;
                        Intrinsics.checkNotNull(paintDrawable);
                        paintDrawable.setAlpha((int) (f4 * 255));
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (z2) {
                    arrayList.add(ObjectAnimator.ofFloat(this, "alpha", f2));
                }
                if (z3) {
                    arrayList.add(ObjectAnimator.ofFloat(this, "scaleX", f3));
                    arrayList.add(ObjectAnimator.ofFloat(this, "scaleY", f3));
                }
                if (z4) {
                    PaintDrawable paintDrawable2 = this.underlayDrawable;
                    Intrinsics.checkNotNull(paintDrawable2);
                    arrayList.add(ObjectAnimator.ofInt(paintDrawable2, "alpha", (int) (f4 * 255)));
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.setDuration(j2);
                animatorSet2.setInterpolator(new FastOutSlowInInterpolator());
                animatorSet2.start();
                this.currentAnimator = animatorSet2;
            }
        }

        public final void applyStartAnimationState() {
            if (this.activeOpacity != 1.0f || this.defaultOpacity != 1.0f) {
                setAlpha(this.defaultOpacity);
            }
            if (this.activeScale != 1.0f || this.defaultScale != 1.0f) {
                setScaleX(this.defaultScale);
                setScaleY(this.defaultScale);
            }
            PaintDrawable paintDrawable = this.underlayDrawable;
            if (paintDrawable != null) {
                paintDrawable.setAlpha((int) (this.defaultUnderlayOpacity * 255));
            }
        }

        @Override // com.swmansion.gesturehandler.core.NativeViewGestureHandler.NativeViewGestureHandlerHook
        public final boolean canBegin(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            boolean z2 = false;
            if (event.getAction() != 3 && event.getAction() != 1 && event.getActionMasked() != 6) {
                if (!isChildTouched$default(this, null, 1, null)) {
                    ButtonViewGroup buttonViewGroup = touchResponder;
                    if (buttonViewGroup == null) {
                        touchResponder = this;
                    } else if (!this.exclusive) {
                        if (!(buttonViewGroup != null ? buttonViewGroup.exclusive : false)) {
                        }
                    } else if (buttonViewGroup == this) {
                    }
                    z2 = true;
                }
                if (z2) {
                    this.isTouched = true;
                }
            }
            return z2;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void dispatchDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            PaintDrawable paintDrawable = this.underlayDrawable;
            if (paintDrawable != null) {
                canvas.save();
                BackgroundStyleApplicator.clipToPaddingBox(this, canvas);
                paintDrawable.setBounds(0, 0, getWidth(), getHeight());
                paintDrawable.draw(canvas);
                canvas.restore();
            }
            RippleDrawable rippleDrawable = this.selectableDrawable;
            if (rippleDrawable != null) {
                if (!this.useBorderlessDrawable) {
                    canvas.save();
                    BackgroundStyleApplicator.clipToPaddingBox(this, canvas);
                }
                rippleDrawable.setBounds(0, 0, getWidth(), getHeight());
                rippleDrawable.draw(canvas);
                if (!this.useBorderlessDrawable) {
                    canvas.restore();
                }
            }
            if (!this.clipChildrenToShape) {
                super.dispatchDraw(canvas);
                return;
            }
            canvas.save();
            BackgroundStyleApplicator.clipToPaddingBox(this, canvas);
            super.dispatchDraw(canvas);
            canvas.restore();
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void dispatchDrawableHotspotChanged(float f2, float f3) {
        }

        @Override // android.view.View
        public final void drawableHotspotChanged(float f2, float f3) {
            ButtonViewGroup buttonViewGroup = touchResponder;
            if (buttonViewGroup == null || buttonViewGroup == this) {
                super.drawableHotspotChanged(f2, f3);
                RippleDrawable rippleDrawable = this.selectableDrawable;
                if (rippleDrawable != null) {
                    rippleDrawable.setHotspot(f2, f3);
                }
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            RippleDrawable rippleDrawable = this.selectableDrawable;
            if (rippleDrawable == null || !rippleDrawable.isStateful()) {
                return;
            }
            rippleDrawable.setState(getDrawableState());
        }

        @Override // com.facebook.react.uimanager.ReactPointerEventsView
        public final PointerEvents getPointerEvents() {
            return this.pointerEvents;
        }

        @Override // android.view.View
        public final boolean hasOverlappingRendering() {
            return this.needsOffscreenAlphaCompositing;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            EncoderImpl$$ExternalSyntheticLambda1 encoderImpl$$ExternalSyntheticLambda1 = this.pendingPressOut;
            if (encoderImpl$$ExternalSyntheticLambda1 != null) {
                getHandler().removeCallbacks(encoderImpl$$ExternalSyntheticLambda1);
            }
            this.pendingPressOut = null;
            AnimatorSet animatorSet = this.currentAnimator;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.currentAnimator = null;
            applyStartAnimationState();
            if (touchResponder == this) {
                touchResponder = null;
            }
            if (soundResponder == this) {
                soundResponder = null;
            }
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(info);
            Object tag = getTag(R.id.react_test_id);
            if (tag instanceof String) {
                info.setViewIdResourceName((String) tag);
            }
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (super.onInterceptTouchEvent(event)) {
                return true;
            }
            onTouchEvent(event);
            return isPressed();
        }

        @Override // android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
            this.receivedKeyEvent = true;
            return super.onKeyUp(i2, keyEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        }

        @Override // android.view.View
        public final void onSizeChanged(int i2, int i3, int i4, int i5) {
            super.onSizeChanged(i2, i3, i4, i5);
            this.needBackgroundUpdate = true;
            updateBackground();
        }

        /* JADX WARN: Code duplicated, block: B:30:0x005a  */
        /* JADX WARN: Code duplicated, block: B:31:0x005c  */
        /* JADX WARN: Code duplicated, block: B:69:0x00be  */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x007c, code lost:
        
            if (r1 != 6) goto L70;
         */
        @Override // android.view.View
        @android.annotation.SuppressLint({"ClickableViewAccessibility"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onTouchEvent(android.view.MotionEvent r9) {
            /*
                r8 = this;
                java.lang.String r0 = "event"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                long r0 = r9.getEventTime()
                int r2 = r9.getAction()
                com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager$ButtonViewGroup r3 = com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.ButtonViewGroup.touchResponder
                r4 = 0
                if (r3 == 0) goto L29
                if (r3 == r8) goto L29
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                boolean r3 = r3.exclusive
                if (r3 == 0) goto L29
                boolean r9 = r8.isPressed()
                if (r9 == 0) goto L24
                r8.setPressed(r4)
            L24:
                r8.lastEventTime = r0
                r8.lastAction = r2
                return r4
            L29:
                int r3 = r9.getAction()
                r5 = 3
                if (r3 != r5) goto L39
                com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager$ButtonViewGroup r3 = com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.ButtonViewGroup.touchResponder
                if (r3 != r8) goto L39
                r3 = 0
                com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.ButtonViewGroup.touchResponder = r3
                com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.ButtonViewGroup.soundResponder = r8
            L39:
                long r6 = r8.lastEventTime
                int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r3 != 0) goto L47
                int r3 = r8.lastAction
                if (r3 != r2) goto L47
                if (r2 != r5) goto L46
                goto L47
            L46:
                return r4
            L47:
                r8.lastEventTime = r0
                r8.lastAction = r2
                boolean r0 = super.onTouchEvent(r9)
                if (r0 == 0) goto Lc0
                boolean r1 = r8.exclusive
                r2 = 1
                if (r1 == 0) goto L5e
                com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager$ButtonViewGroup r1 = com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.ButtonViewGroup.touchResponder
                if (r1 != r8) goto L5c
            L5a:
                r1 = r2
                goto L69
            L5c:
                r1 = r4
                goto L69
            L5e:
                com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager$ButtonViewGroup r1 = com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.ButtonViewGroup.touchResponder
                if (r1 == 0) goto L65
                boolean r1 = r1.exclusive
                goto L66
            L65:
                r1 = r4
            L66:
                if (r1 != 0) goto L5c
                goto L5a
            L69:
                if (r1 == 0) goto Lc0
                int r1 = r9.getActionMasked()
                if (r1 == 0) goto Lbe
                if (r1 == r2) goto Lbb
                r3 = 2
                if (r1 == r3) goto L7f
                if (r1 == r5) goto Lbb
                r9 = 5
                if (r1 == r9) goto Lbe
                r9 = 6
                if (r1 == r9) goto Lbb
                goto Lc0
            L7f:
                float r1 = r9.getX()
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 < 0) goto Lab
                float r1 = r9.getY()
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 < 0) goto Lab
                float r1 = r9.getX()
                int r3 = r8.getWidth()
                float r3 = (float) r3
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 >= 0) goto Lab
                float r9 = r9.getY()
                int r1 = r8.getHeight()
                float r1 = (float) r1
                int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                if (r9 >= 0) goto Lab
                r4 = r2
            Lab:
                boolean r9 = r8.isPointerInsideBounds
                if (r4 == r9) goto Lc0
                r8.isPointerInsideBounds = r4
                if (r4 == 0) goto Lb7
                r8.setPressed(r2)
                return r0
            Lb7:
                r8.animatePressOut()
                return r0
            Lbb:
                r8.isPointerInsideBounds = r4
                return r0
            Lbe:
                r8.isPointerInsideBounds = r2
            Lc0:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.ButtonViewGroup.onTouchEvent(android.view.MotionEvent):boolean");
        }

        @Override // android.view.View
        public final boolean performClick() {
            if (!isChildTouched$default(this, null, 1, null)) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (ExtensionsKt.isScreenReaderOn(context)) {
                    RNGestureHandlerRootView.INSTANCE.getClass();
                    RNGestureHandlerRootView rNGestureHandlerRootViewFindGestureHandlerRootView = RNGestureHandlerRootView.Companion.findGestureHandlerRootView(this);
                    if (rNGestureHandlerRootViewFindGestureHandlerRootView != null) {
                        rNGestureHandlerRootViewFindGestureHandlerRootView.activateNativeHandlers(this);
                    }
                } else if (this.receivedKeyEvent) {
                    RNGestureHandlerRootView.INSTANCE.getClass();
                    RNGestureHandlerRootView rNGestureHandlerRootViewFindGestureHandlerRootView2 = RNGestureHandlerRootView.Companion.findGestureHandlerRootView(this);
                    if (rNGestureHandlerRootViewFindGestureHandlerRootView2 != null) {
                        rNGestureHandlerRootViewFindGestureHandlerRootView2.activateNativeHandlers(this);
                    }
                    this.receivedKeyEvent = false;
                }
                if (soundResponder == this) {
                    if (touchResponder == this) {
                        touchResponder = null;
                        soundResponder = this;
                    }
                    soundResponder = null;
                    return super.performClick();
                }
            }
            return false;
        }

        public final void setActiveOpacity(float f2) {
            this.activeOpacity = f2;
        }

        public final void setActiveScale(float f2) {
            this.activeScale = f2;
        }

        public final void setActiveUnderlayOpacity(float f2) {
            this.activeUnderlayOpacity = f2;
        }

        @Override // android.view.View
        public void setBackgroundColor(int color) {
            BackgroundStyleApplicator.setBackgroundColor(this, Integer.valueOf(color));
        }

        public final void setDefaultOpacity(float f2) {
            this.defaultOpacity = f2;
        }

        public final void setDefaultScale(float f2) {
            this.defaultScale = f2;
        }

        public final void setDefaultUnderlayOpacity(float f2) {
            this.defaultUnderlayOpacity = f2;
            this.needBackgroundUpdate = true;
        }

        public final void setExclusive(boolean z2) {
            this.exclusive = z2;
        }

        public final void setLongPressAnimationOutDuration(int i2) {
            this.longPressAnimationOutDuration = i2;
        }

        public final void setLongPressDuration(int i2) {
            this.longPressDuration = i2;
        }

        public final void setNeedsOffscreenAlphaCompositing(boolean z2) {
            this.needsOffscreenAlphaCompositing = z2;
        }

        public final void setOverflow(String overflow) {
            this.clipChildrenToShape = Intrinsics.areEqual(overflow, ViewProps.HIDDEN);
            invalidate();
        }

        public void setPointerEvents(PointerEvents pointerEvents) {
            Intrinsics.checkNotNullParameter(pointerEvents, "<set-?>");
            this.pointerEvents = pointerEvents;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0017  */
        @Override // android.view.View
        public void setPressed(boolean pressed) {
            boolean z2;
            ButtonViewGroup buttonViewGroup;
            if (!this.exclusive) {
                ButtonViewGroup buttonViewGroup2 = touchResponder;
                z2 = (buttonViewGroup2 == null || !buttonViewGroup2.exclusive) && !isChildTouched$default(this, null, 1, null);
            }
            if (!pressed || touchResponder == this || z2) {
                this.isTouched = pressed;
                super.setPressed(pressed);
                if (pressed) {
                    EncoderImpl$$ExternalSyntheticLambda1 encoderImpl$$ExternalSyntheticLambda1 = this.pendingPressOut;
                    if (encoderImpl$$ExternalSyntheticLambda1 != null) {
                        getHandler().removeCallbacks(encoderImpl$$ExternalSyntheticLambda1);
                        this.pendingPressOut = null;
                    }
                    this.pressInTimestamp = SystemClock.uptimeMillis();
                    buttonViewGroup = this;
                    buttonViewGroup.animateTo(this.activeOpacity, this.activeScale, this.activeUnderlayOpacity, this.tapAnimationInDuration);
                } else {
                    buttonViewGroup = this;
                    buttonViewGroup.animatePressOut();
                }
            } else {
                buttonViewGroup = this;
            }
            if (pressed || touchResponder != buttonViewGroup) {
                return;
            }
            buttonViewGroup.isTouched = false;
        }

        public final void setRippleColor(Integer num) {
            this.rippleColor = num;
            this.needBackgroundUpdate = true;
        }

        public final void setRippleRadius(Integer num) {
            this.rippleRadius = num;
            this.needBackgroundUpdate = true;
        }

        public final void setTapAnimationInDuration(int i2) {
            this.tapAnimationInDuration = i2;
        }

        public final void setTapAnimationOutDuration(int i2) {
            this.tapAnimationOutDuration = i2;
        }

        public final void setTouched(boolean z2) {
            this.isTouched = z2;
        }

        public final void setUnderlayColor(Integer num) {
            this.underlayColor = num;
            this.needBackgroundUpdate = true;
        }

        public final void setUseBorderlessDrawable(boolean z2) {
            this.useBorderlessDrawable = z2;
        }

        public final void setUseDrawableOnForeground(boolean z2) {
            this.useDrawableOnForeground = z2;
            this.needBackgroundUpdate = true;
        }

        @Override // com.swmansion.gesturehandler.core.NativeViewGestureHandler.NativeViewGestureHandlerHook
        public final boolean shouldBeginWithRecordedHandlers(List<? extends GestureHandler> recorded, NativeViewGestureHandler handler) {
            Intrinsics.checkNotNullParameter(recorded, "recorded");
            Intrinsics.checkNotNullParameter(handler, "handler");
            List<? extends GestureHandler> list = recorded;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            for (GestureHandler gestureHandler : list) {
                if (!gestureHandler.shouldRecognizeSimultaneously(handler) && !handler.shouldRecognizeSimultaneously(gestureHandler) && !Intrinsics.areEqual(gestureHandler.view, this) && !(gestureHandler instanceof HoverGestureHandler)) {
                    return false;
                }
            }
            return true;
        }

        public final void updateBackground() {
            ColorStateList colorStateList;
            RippleDrawable rippleDrawable;
            if (this.needBackgroundUpdate) {
                this.needBackgroundUpdate = false;
                setForeground(null);
                Integer num = this.rippleColor;
                if (num != null && num.intValue() == 0) {
                    rippleDrawable = null;
                } else {
                    int[][] iArr = {new int[]{android.R.attr.state_enabled}};
                    Integer num2 = this.rippleRadius;
                    Integer num3 = this.rippleColor;
                    if (num3 != null) {
                        Intrinsics.checkNotNull(num3);
                        colorStateList = new ColorStateList(iArr, new int[]{num3.intValue()});
                    } else {
                        getContext().getTheme().resolveAttribute(android.R.attr.colorControlHighlight, resolveOutValue, true);
                        colorStateList = new ColorStateList(iArr, new int[]{resolveOutValue.data});
                    }
                    rippleDrawable = new RippleDrawable(colorStateList, null, this.useBorderlessDrawable ? null : new ShapeDrawable(new RectShape()));
                    if (num2 != null) {
                        rippleDrawable.setRadius((int) PixelUtil.toPixelFromDIP(num2.intValue()));
                    }
                }
                Integer num4 = this.underlayColor;
                PaintDrawable paintDrawable = new PaintDrawable(num4 != null ? num4.intValue() : -16777216);
                paintDrawable.setAlpha((int) (this.defaultUnderlayOpacity * 255));
                this.underlayDrawable = paintDrawable;
                paintDrawable.setCallback(this);
                if (!this.useDrawableOnForeground || rippleDrawable == null) {
                    this.selectableDrawable = rippleDrawable;
                    if (rippleDrawable != null) {
                        rippleDrawable.setCallback(this);
                    }
                } else {
                    setForeground(rippleDrawable);
                    this.selectableDrawable = null;
                }
                applyStartAnimationState();
            }
        }

        @Override // android.view.View
        public final boolean verifyDrawable(Drawable who) {
            Intrinsics.checkNotNullParameter(who, "who");
            return super.verifyDrawable(who) || Intrinsics.areEqual(who, this.underlayDrawable) || Intrinsics.areEqual(who, this.selectableDrawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RNGestureHandlerButtonViewManager() {
        super(null, 1, 0 == true ? 1 : 0);
        this.mDelegate = new RNGestureHandlerButtonManagerDelegate(this);
    }

    private final void setBorderRadiusInternal(ButtonViewGroup view, BorderRadiusProp prop, Dynamic value) {
        BackgroundStyleApplicator.setBorderRadius(view, prop, LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, value, false, 2, null));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ButtonViewGroup createViewInstance(ThemedReactContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ButtonViewGroup(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ViewManagerDelegate<ButtonViewGroup> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ButtonViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterUpdateTransaction(view);
        view.updateBackground();
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "activeOpacity")
    public void setActiveOpacity(ButtonViewGroup view, float targetOpacity) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setActiveOpacity(targetOpacity);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "activeScale")
    public void setActiveScale(ButtonViewGroup view, float activeScale) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setActiveScale(activeScale);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "activeUnderlayOpacity")
    public void setActiveUnderlayOpacity(ButtonViewGroup view, float activeUnderlayOpacity) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setActiveUnderlayOpacity(activeUnderlayOpacity);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @ReactProp(name = ViewProps.BACKGROUND_COLOR)
    public void setBackgroundColor(ButtonViewGroup view, int backgroundColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBackgroundColor(view, Integer.valueOf(backgroundColor));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BLOCK_COLOR)
    public void setBorderBlockColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.BLOCK, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BLOCK_END_COLOR)
    public void setBorderBlockEndColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.BLOCK_END, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BLOCK_START_COLOR)
    public void setBorderBlockStartColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.BLOCK_START, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BOTTOM_COLOR)
    public void setBorderBottomColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.BOTTOM, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BOTTOM_END_RADIUS)
    public void setBorderBottomEndRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_BOTTOM_END_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BOTTOM_LEFT_RADIUS)
    public void setBorderBottomLeftRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_BOTTOM_LEFT_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BOTTOM_RIGHT_RADIUS)
    public void setBorderBottomRightRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_BOTTOM_RIGHT_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BOTTOM_START_RADIUS)
    public void setBorderBottomStartRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_BOTTOM_START_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_BOTTOM_WIDTH)
    public void setBorderBottomWidth(ButtonViewGroup view, float value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.BOTTOM, Float.valueOf(value));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_COLOR)
    public void setBorderColor(ButtonViewGroup view, Integer borderColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.ALL, borderColor);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_END_COLOR)
    public void setBorderEndColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.END, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_END_END_RADIUS)
    public void setBorderEndEndRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_END_END_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_END_START_RADIUS)
    public void setBorderEndStartRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_END_START_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_END_WIDTH)
    public void setBorderEndWidth(ButtonViewGroup view, float value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.END, Float.valueOf(value));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_LEFT_COLOR)
    public void setBorderLeftColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.LEFT, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_LEFT_WIDTH)
    public void setBorderLeftWidth(ButtonViewGroup view, float value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.LEFT, Float.valueOf(value));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_RADIUS)
    public void setBorderRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_RIGHT_COLOR)
    public void setBorderRightColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.RIGHT, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_RIGHT_WIDTH)
    public void setBorderRightWidth(ButtonViewGroup view, float value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.RIGHT, Float.valueOf(value));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_START_COLOR)
    public void setBorderStartColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.START, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_START_END_RADIUS)
    public void setBorderStartEndRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_START_END_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_START_START_RADIUS)
    public void setBorderStartStartRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_START_START_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_START_WIDTH)
    public void setBorderStartWidth(ButtonViewGroup view, float value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.START, Float.valueOf(value));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "borderStyle")
    public void setBorderStyle(ButtonViewGroup view, String borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderStyle(view, borderStyle == null ? null : BorderStyle.INSTANCE.fromString(borderStyle));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_TOP_COLOR)
    public void setBorderTopColor(ButtonViewGroup view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.TOP, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_TOP_END_RADIUS)
    public void setBorderTopEndRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_TOP_END_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_TOP_LEFT_RADIUS)
    public void setBorderTopLeftRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_TOP_LEFT_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_TOP_RIGHT_RADIUS)
    public void setBorderTopRightRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_TOP_RIGHT_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_TOP_START_RADIUS)
    public void setBorderTopStartRadius(ButtonViewGroup view, Dynamic value) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        setBorderRadiusInternal(view, BorderRadiusProp.BORDER_TOP_START_RADIUS, value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_TOP_WIDTH)
    public void setBorderTopWidth(ButtonViewGroup view, float value) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.TOP, Float.valueOf(value));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_WIDTH)
    public void setBorderWidth(ButtonViewGroup view, float borderWidth) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.ALL, Float.valueOf(borderWidth));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "borderless")
    public void setBorderless(ButtonViewGroup view, boolean useBorderlessDrawable) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setUseBorderlessDrawable(useBorderlessDrawable);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "defaultOpacity")
    public void setDefaultOpacity(ButtonViewGroup view, float defaultOpacity) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDefaultOpacity(defaultOpacity);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "defaultScale")
    public void setDefaultScale(ButtonViewGroup view, float defaultScale) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDefaultScale(defaultScale);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "defaultUnderlayOpacity")
    public void setDefaultUnderlayOpacity(ButtonViewGroup view, float defaultUnderlayOpacity) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDefaultUnderlayOpacity(defaultUnderlayOpacity);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "enabled")
    public void setEnabled(ButtonViewGroup view, boolean enabled) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setEnabled(enabled);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "exclusive")
    public void setExclusive(ButtonViewGroup view, boolean exclusive) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setExclusive(exclusive);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "foreground")
    @TargetApi(23)
    public void setForeground(ButtonViewGroup view, boolean useDrawableOnForeground) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setUseDrawableOnForeground(useDrawableOnForeground);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "longPressAnimationOutDuration")
    public void setLongPressAnimationOutDuration(ButtonViewGroup view, int value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLongPressAnimationOutDuration(value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "longPressDuration")
    public void setLongPressDuration(ButtonViewGroup view, int value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLongPressDuration(value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.NEEDS_OFFSCREEN_ALPHA_COMPOSITING)
    public void setNeedsOffscreenAlphaCompositing(ButtonViewGroup view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNeedsOffscreenAlphaCompositing(value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.OVERFLOW)
    public void setOverflow(ButtonViewGroup view, String overflow) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOverflow(overflow);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.POINTER_EVENTS)
    public void setPointerEvents(ButtonViewGroup view, String pointerEvents) {
        PointerEvents pointerEvents2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (pointerEvents != null) {
            switch (pointerEvents) {
                case "box-none":
                    pointerEvents2 = PointerEvents.BOX_NONE;
                    break;
                case "box-only":
                    pointerEvents2 = PointerEvents.BOX_ONLY;
                    break;
                case "auto":
                    pointerEvents2 = PointerEvents.AUTO;
                    break;
                case "none":
                    pointerEvents2 = PointerEvents.NONE;
                    break;
                default:
                    pointerEvents2 = PointerEvents.AUTO;
                    break;
            }
        } else {
            pointerEvents2 = PointerEvents.AUTO;
        }
        view.setPointerEvents(pointerEvents2);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "rippleColor")
    public void setRippleColor(ButtonViewGroup view, Integer rippleColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setRippleColor(rippleColor);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "rippleRadius")
    public void setRippleRadius(ButtonViewGroup view, int rippleRadius) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setRippleRadius(Integer.valueOf(rippleRadius));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "tapAnimationInDuration")
    public void setTapAnimationInDuration(ButtonViewGroup view, int value) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (value <= 0) {
            value = 0;
        }
        view.setTapAnimationInDuration(value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "tapAnimationOutDuration")
    public void setTapAnimationOutDuration(ButtonViewGroup view, int value) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (value <= 0) {
            value = 0;
        }
        view.setTapAnimationOutDuration(value);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "touchSoundDisabled")
    public void setTouchSoundDisabled(ButtonViewGroup view, boolean touchSoundDisabled) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSoundEffectsEnabled(!touchSoundDisabled);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "underlayColor")
    public void setUnderlayColor(ButtonViewGroup view, Integer underlayColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setUnderlayColor(underlayColor);
    }
}
