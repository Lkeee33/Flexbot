package com.facebook.react.internal.featureflags;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.soloader.SoLoader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: ReactNativeFeatureFlagsCxxInterop.kt */
/* JADX INFO: loaded from: classes4.dex */
@DoNotStrip
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bA\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\t\u0010\u0007\u001a\u00020\u0005H\u0087 J\t\u0010\b\u001a\u00020\u0005H\u0087 J\t\u0010\t\u001a\u00020\u0005H\u0087 J\t\u0010\n\u001a\u00020\u0005H\u0087 J\t\u0010\u000b\u001a\u00020\u0005H\u0087 J\t\u0010\f\u001a\u00020\u0005H\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 J\t\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u000f\u001a\u00020\u0005H\u0087 J\t\u0010\u0010\u001a\u00020\u0005H\u0087 J\t\u0010\u0011\u001a\u00020\u0005H\u0087 J\t\u0010\u0012\u001a\u00020\u0005H\u0087 J\t\u0010\u0013\u001a\u00020\u0005H\u0087 J\t\u0010\u0014\u001a\u00020\u0005H\u0087 J\t\u0010\u0015\u001a\u00020\u0005H\u0087 J\t\u0010\u0016\u001a\u00020\u0005H\u0087 J\t\u0010\u0017\u001a\u00020\u0005H\u0087 J\t\u0010\u0018\u001a\u00020\u0005H\u0087 J\t\u0010\u0019\u001a\u00020\u0005H\u0087 J\t\u0010\u001a\u001a\u00020\u0005H\u0087 J\t\u0010\u001b\u001a\u00020\u0005H\u0087 J\t\u0010\u001c\u001a\u00020\u0005H\u0087 J\t\u0010\u001d\u001a\u00020\u0005H\u0087 J\t\u0010\u001e\u001a\u00020\u0005H\u0087 J\t\u0010\u001f\u001a\u00020\u0005H\u0087 J\t\u0010 \u001a\u00020\u0005H\u0087 J\t\u0010!\u001a\u00020\u0005H\u0087 J\t\u0010\"\u001a\u00020\u0005H\u0087 J\t\u0010#\u001a\u00020\u0005H\u0087 J\t\u0010$\u001a\u00020\u0005H\u0087 J\t\u0010%\u001a\u00020\u0005H\u0087 J\t\u0010&\u001a\u00020\u0005H\u0087 J\t\u0010'\u001a\u00020\u0005H\u0087 J\t\u0010(\u001a\u00020\u0005H\u0087 J\t\u0010)\u001a\u00020\u0005H\u0087 J\t\u0010*\u001a\u00020\u0005H\u0087 J\t\u0010+\u001a\u00020\u0005H\u0087 J\t\u0010,\u001a\u00020\u0005H\u0087 J\t\u0010-\u001a\u00020\u0005H\u0087 J\t\u0010.\u001a\u00020\u0005H\u0087 J\t\u0010/\u001a\u00020\u0005H\u0087 J\t\u00100\u001a\u00020\u0005H\u0087 J\t\u00101\u001a\u00020\u0005H\u0087 J\t\u00102\u001a\u00020\u0005H\u0087 J\t\u00103\u001a\u00020\u0005H\u0087 J\t\u00104\u001a\u00020\u0005H\u0087 J\t\u00105\u001a\u00020\u0005H\u0087 J\t\u00106\u001a\u00020\u0005H\u0087 J\t\u00107\u001a\u00020\u0005H\u0087 J\t\u00108\u001a\u00020\u0005H\u0087 J\t\u00109\u001a\u00020\u0005H\u0087 J\t\u0010:\u001a\u00020\u0005H\u0087 J\t\u0010;\u001a\u00020\u0005H\u0087 J\t\u0010<\u001a\u00020\u0005H\u0087 J\t\u0010=\u001a\u00020\u0005H\u0087 J\t\u0010>\u001a\u00020\u0005H\u0087 J\t\u0010?\u001a\u00020\u0005H\u0087 J\t\u0010@\u001a\u00020\u0005H\u0087 J\t\u0010A\u001a\u00020\u0005H\u0087 J\t\u0010B\u001a\u00020\u0005H\u0087 J\t\u0010C\u001a\u00020\u0005H\u0087 J\t\u0010D\u001a\u00020\u0005H\u0087 J\t\u0010E\u001a\u00020\u0005H\u0087 J\t\u0010F\u001a\u00020GH\u0087 J\t\u0010H\u001a\u00020\u0005H\u0087 J\t\u0010I\u001a\u00020\u0005H\u0087 J\t\u0010J\u001a\u00020\u0005H\u0087 J\t\u0010K\u001a\u00020\u0005H\u0087 J\t\u0010L\u001a\u00020\u0005H\u0087 J\t\u0010M\u001a\u00020\u0005H\u0087 J\t\u0010N\u001a\u00020\u0005H\u0087 J\t\u0010O\u001a\u00020\u0005H\u0087 J\t\u0010P\u001a\u00020\u0005H\u0087 J\t\u0010Q\u001a\u00020\u0005H\u0087 J\t\u0010R\u001a\u00020\u0005H\u0087 J\t\u0010S\u001a\u00020\u0005H\u0087 J\t\u0010T\u001a\u00020\u0005H\u0087 J\t\u0010U\u001a\u00020\u0005H\u0087 J\t\u0010V\u001a\u00020\u0005H\u0087 J\t\u0010W\u001a\u00020\u0005H\u0087 J\t\u0010X\u001a\u00020\u0005H\u0087 J\t\u0010Y\u001a\u00020\u0005H\u0087 J\t\u0010Z\u001a\u00020\u0005H\u0087 J\t\u0010[\u001a\u00020GH\u0087 J\t\u0010\\\u001a\u00020GH\u0087 J\t\u0010]\u001a\u00020GH\u0087 J\u0011\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u0001H\u0087 J\t\u0010a\u001a\u00020_H\u0087 J\u0013\u0010b\u001a\u0004\u0018\u00010c2\u0006\u0010`\u001a\u00020\u0001H\u0087 ¨\u0006d"}, d2 = {"Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;", "", "<init>", "()V", "commonTestFlag", "", "cdpInteractionMetricsEnabled", "cxxNativeAnimatedEnabled", "disableEarlyViewCommandExecution", "disableImageViewPreallocationAndroid", "disableMountItemReorderingAndroid", "disableOldAndroidAttachmentMetricsWorkarounds", "disableSubviewClippingAndroid", "disableTextLayoutManagerCacheAndroid", "disableViewPreallocationAndroid", "enableAccessibilityOrder", "enableAccumulatedUpdatesInRawPropsAndroid", "enableAndroidAntialiasedBorderRadiusClipping", "enableAndroidLinearText", "enableAndroidTextMeasurementOptimizations", "enableBridgelessArchitecture", "enableCppPropsIteratorSetter", "enableCustomFocusSearchOnClippedElementsAndroid", "enableDestroyShadowTreeRevisionAsync", "enableDoubleMeasurementFixAndroid", "enableEagerMainQueueModulesOnIOS", "enableEagerRootViewAttachment", "enableExclusivePropsUpdateAndroid", "enableFabricLogs", "enableFabricRenderer", "enableFontScaleChangesUpdatingLayout", "enableIOSTextBaselineOffsetPerLine", "enableIOSViewClipToPaddingBox", "enableImagePrefetchingAndroid", "enableImagePrefetchingJNIBatchingAndroid", "enableImagePrefetchingOnUiThreadAndroid", "enableImmediateUpdateModeForContentOffsetChanges", "enableImperativeFocus", "enableInteropViewManagerClassLookUpOptimizationIOS", "enableIntersectionObserverByDefault", "enableKeyEvents", "enableLayoutAnimationsOnAndroid", "enableLayoutAnimationsOnIOS", "enableMainQueueCoordinatorOnIOS", "enableModuleArgumentNSNullConversionIOS", "enableNativeCSSParsing", "enableNetworkEventReporting", "enablePreparedTextLayout", "enablePropsUpdateReconciliationAndroid", "enableSwiftUIBasedFilters", "enableViewCulling", "enableViewRecycling", "enableViewRecyclingForImage", "enableViewRecyclingForScrollView", "enableViewRecyclingForText", "enableViewRecyclingForView", "enableVirtualViewContainerStateExperimental", "enableVirtualViewDebugFeatures", "enableVirtualViewRenderState", "enableVirtualViewWindowFocusDetection", "enableWebPerformanceAPIsByDefault", "fixMappingOfEventPrioritiesBetweenFabricAndReact", "fixTextClippingAndroid15useBoundsForWidth", "fuseboxAssertSingleHostState", "fuseboxEnabledRelease", "fuseboxNetworkInspectionEnabled", "hideOffscreenVirtualViewsOnIOS", "overrideBySynchronousMountPropsAtMountingAndroid", "perfIssuesEnabled", "perfMonitorV2Enabled", "preparedTextCacheSize", "", "preventShadowTreeCommitExhaustion", "shouldPressibilityUseW3CPointerEventsForHover", "shouldResetClickableWhenRecyclingView", "shouldResetOnClickListenerWhenRecyclingView", "shouldSetEnabledBasedOnAccessibilityState", "shouldSetIsClickableByDefault", "shouldTriggerResponderTransferOnScrollAndroid", "skipActivityIdentityAssertionOnHostPause", "traceTurboModulePromiseRejectionsOnAndroid", "updateRuntimeShadowNodeReferencesOnCommit", "useAlwaysAvailableJSErrorHandling", "useFabricInterop", "useNativeViewConfigsInBridgelessMode", "useRawPropsJsiValue", "useShadowNodeStateOnClone", "useSharedAnimatedBackend", "useTraitHiddenOnAndroid", "useTurboModuleInterop", "useTurboModules", "viewCullingOutsetRatio", "virtualViewHysteresisRatio", "virtualViewPrerenderRatio", "override", "", "provider", "dangerouslyReset", "dangerouslyForceOverride", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactNativeFeatureFlagsCxxInterop {
    public static final ReactNativeFeatureFlagsCxxInterop INSTANCE = new ReactNativeFeatureFlagsCxxInterop();

    static {
        SoLoader.loadLibrary("react_featureflagsjni");
    }

    private ReactNativeFeatureFlagsCxxInterop() {
    }

    @JvmStatic
    @DoNotStrip
    public static final native boolean cdpInteractionMetricsEnabled();

    @JvmStatic
    @DoNotStrip
    public static final native boolean commonTestFlag();

    @JvmStatic
    @DoNotStrip
    public static final native boolean cxxNativeAnimatedEnabled();

    @JvmStatic
    @DoNotStrip
    public static final native String dangerouslyForceOverride(Object provider);

    @JvmStatic
    @DoNotStrip
    public static final native void dangerouslyReset();

    @JvmStatic
    @DoNotStrip
    public static final native boolean disableEarlyViewCommandExecution();

    @JvmStatic
    @DoNotStrip
    public static final native boolean disableImageViewPreallocationAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean disableMountItemReorderingAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean disableOldAndroidAttachmentMetricsWorkarounds();

    @JvmStatic
    @DoNotStrip
    public static final native boolean disableSubviewClippingAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean disableTextLayoutManagerCacheAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean disableViewPreallocationAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableAccessibilityOrder();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableAccumulatedUpdatesInRawPropsAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableAndroidAntialiasedBorderRadiusClipping();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableAndroidLinearText();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableAndroidTextMeasurementOptimizations();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableBridgelessArchitecture();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableCppPropsIteratorSetter();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableCustomFocusSearchOnClippedElementsAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableDestroyShadowTreeRevisionAsync();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableDoubleMeasurementFixAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableEagerMainQueueModulesOnIOS();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableEagerRootViewAttachment();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableExclusivePropsUpdateAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableFabricLogs();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableFabricRenderer();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableFontScaleChangesUpdatingLayout();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableIOSTextBaselineOffsetPerLine();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableIOSViewClipToPaddingBox();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableImagePrefetchingAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableImagePrefetchingJNIBatchingAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableImagePrefetchingOnUiThreadAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableImmediateUpdateModeForContentOffsetChanges();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableImperativeFocus();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableInteropViewManagerClassLookUpOptimizationIOS();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableIntersectionObserverByDefault();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableKeyEvents();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableLayoutAnimationsOnAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableLayoutAnimationsOnIOS();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableMainQueueCoordinatorOnIOS();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableModuleArgumentNSNullConversionIOS();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableNativeCSSParsing();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableNetworkEventReporting();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enablePreparedTextLayout();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enablePropsUpdateReconciliationAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableSwiftUIBasedFilters();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableViewCulling();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableViewRecycling();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableViewRecyclingForImage();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableViewRecyclingForScrollView();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableViewRecyclingForText();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableViewRecyclingForView();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableVirtualViewContainerStateExperimental();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableVirtualViewDebugFeatures();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableVirtualViewRenderState();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableVirtualViewWindowFocusDetection();

    @JvmStatic
    @DoNotStrip
    public static final native boolean enableWebPerformanceAPIsByDefault();

    @JvmStatic
    @DoNotStrip
    public static final native boolean fixMappingOfEventPrioritiesBetweenFabricAndReact();

    @JvmStatic
    @DoNotStrip
    public static final native boolean fixTextClippingAndroid15useBoundsForWidth();

    @JvmStatic
    @DoNotStrip
    public static final native boolean fuseboxAssertSingleHostState();

    @JvmStatic
    @DoNotStrip
    public static final native boolean fuseboxEnabledRelease();

    @JvmStatic
    @DoNotStrip
    public static final native boolean fuseboxNetworkInspectionEnabled();

    @JvmStatic
    @DoNotStrip
    public static final native boolean hideOffscreenVirtualViewsOnIOS();

    @JvmStatic
    @DoNotStrip
    public static final native void override(Object provider);

    @JvmStatic
    @DoNotStrip
    public static final native boolean overrideBySynchronousMountPropsAtMountingAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean perfIssuesEnabled();

    @JvmStatic
    @DoNotStrip
    public static final native boolean perfMonitorV2Enabled();

    @JvmStatic
    @DoNotStrip
    public static final native double preparedTextCacheSize();

    @JvmStatic
    @DoNotStrip
    public static final native boolean preventShadowTreeCommitExhaustion();

    @JvmStatic
    @DoNotStrip
    public static final native boolean shouldPressibilityUseW3CPointerEventsForHover();

    @JvmStatic
    @DoNotStrip
    public static final native boolean shouldResetClickableWhenRecyclingView();

    @JvmStatic
    @DoNotStrip
    public static final native boolean shouldResetOnClickListenerWhenRecyclingView();

    @JvmStatic
    @DoNotStrip
    public static final native boolean shouldSetEnabledBasedOnAccessibilityState();

    @JvmStatic
    @DoNotStrip
    public static final native boolean shouldSetIsClickableByDefault();

    @JvmStatic
    @DoNotStrip
    public static final native boolean shouldTriggerResponderTransferOnScrollAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean skipActivityIdentityAssertionOnHostPause();

    @JvmStatic
    @DoNotStrip
    public static final native boolean traceTurboModulePromiseRejectionsOnAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean updateRuntimeShadowNodeReferencesOnCommit();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useAlwaysAvailableJSErrorHandling();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useFabricInterop();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useNativeViewConfigsInBridgelessMode();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useRawPropsJsiValue();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useShadowNodeStateOnClone();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useSharedAnimatedBackend();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useTraitHiddenOnAndroid();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useTurboModuleInterop();

    @JvmStatic
    @DoNotStrip
    public static final native boolean useTurboModules();

    @JvmStatic
    @DoNotStrip
    public static final native double viewCullingOutsetRatio();

    @JvmStatic
    @DoNotStrip
    public static final native double virtualViewHysteresisRatio();

    @JvmStatic
    @DoNotStrip
    public static final native double virtualViewPrerenderRatio();
}
