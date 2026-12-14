package com.amazon.lastmile.assignworkflowdatamodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeAssignWorkflowDataModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "AssignWorkflowDataModule";

    public NativeAssignWorkflowDataModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void clearConfigurations();

    @DoNotStrip
    @ReactMethod
    public abstract void getAllConfigurations(Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getAssignWorkflowConfig();

    @DoNotStrip
    @ReactMethod
    public abstract void getConfigurationForCurrentSchedule(Promise promise);

    @Override // com.facebook.react.bridge.BaseJavaModule
    @DoNotStrip
    public final Map<String, Object> getConstants() {
        Map<String, Object> typedExportedConstants = getTypedExportedConstants();
        if (ReactBuildConfig.DEBUG || ReactBuildConfig.IS_INTERNAL_BUILD) {
            HashSet hashSet = new HashSet(Arrays.asList("WORKFLOW_TYPE_AUTO_ASSIGN", "WORKFLOW_TYPE_DEFAULT", "WORKFLOW_TYPE_MANUAL", "WORKFLOW_TYPE_PUBR", "WORKFLOW_TYPE_UNIFIED_AUTO_ASSIGN"));
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet(typedExportedConstants.keySet());
            hashSet3.removeAll(hashSet);
            hashSet3.removeAll(hashSet2);
            if (!hashSet3.isEmpty()) {
                throw new IllegalStateException(String.format("Native Module Flow doesn't declare constants: %s", hashSet3));
            }
            hashSet.removeAll(typedExportedConstants.keySet());
            if (!hashSet.isEmpty()) {
                throw new IllegalStateException(String.format("Native Module doesn't fill in constants: %s", hashSet));
            }
        }
        return typedExportedConstants;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    public abstract Map<String, Object> getTypedExportedConstants();

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean readRouteConfirmed(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void saveRouteConfirmed(String str);

    @DoNotStrip
    @ReactMethod
    public abstract void saveWaitingTimeoutTimestamp(double d2);

    @DoNotStrip
    @ReactMethod
    public abstract void setConfigurations(String str);
}
