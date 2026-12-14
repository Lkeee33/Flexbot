package com.amazon.rabbit.android.presentation.reactnative;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PioneerLauncher.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle;", "", "componentName", "", "<init>", "(Ljava/lang/String;)V", "getComponentName", "()Ljava/lang/String;", "requiresSharedHost", "", "getRequiresSharedHost", "()Z", "MFRemote", "MFLocal", "Monolith", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle$MFLocal;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle$MFRemote;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle$Monolith;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PioneerBundle {
    public static final int $stable = 0;
    private final String componentName;

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle$MFLocal;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle;", "<init>", "()V", "requiresSharedHost", "", "getRequiresSharedHost", "()Z", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MFLocal extends PioneerBundle {
        public static final int $stable = 0;
        public static final MFLocal INSTANCE = new MFLocal();
        private static final boolean requiresSharedHost = true;

        private MFLocal() {
            super("PioneerMFLocal", null);
        }

        @Override // com.amazon.rabbit.android.presentation.reactnative.PioneerBundle
        public boolean getRequiresSharedHost() {
            return requiresSharedHost;
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle$MFRemote;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle;", "<init>", "()V", "requiresSharedHost", "", "getRequiresSharedHost", "()Z", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MFRemote extends PioneerBundle {
        public static final int $stable = 0;
        public static final MFRemote INSTANCE = new MFRemote();
        private static final boolean requiresSharedHost = true;

        private MFRemote() {
            super("PioneerMFRemote", null);
        }

        @Override // com.amazon.rabbit.android.presentation.reactnative.PioneerBundle
        public boolean getRequiresSharedHost() {
            return requiresSharedHost;
        }
    }

    /* JADX INFO: compiled from: PioneerLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle$Monolith;", "Lcom/amazon/rabbit/android/presentation/reactnative/PioneerBundle;", "<init>", "()V", "requiresSharedHost", "", "getRequiresSharedHost", "()Z", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Monolith extends PioneerBundle {
        public static final int $stable = 0;
        public static final Monolith INSTANCE = new Monolith();
        private static final boolean requiresSharedHost = false;

        private Monolith() {
            super("App", null);
        }

        @Override // com.amazon.rabbit.android.presentation.reactnative.PioneerBundle
        public boolean getRequiresSharedHost() {
            return requiresSharedHost;
        }
    }

    private PioneerBundle(String str) {
        this.componentName = str;
    }

    public /* synthetic */ PioneerBundle(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public abstract boolean getRequiresSharedHost();
}
