package com.callstack.repack;

import com.facebook.fbreact.specs.NativeScriptManagerSpec;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScriptManagerSpec.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/callstack/repack/ScriptManagerSpec;", "Lcom/facebook/fbreact/specs/NativeScriptManagerSpec;", "context", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "callstack_repack_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ScriptManagerSpec extends NativeScriptManagerSpec {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScriptManagerSpec(ReactApplicationContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
