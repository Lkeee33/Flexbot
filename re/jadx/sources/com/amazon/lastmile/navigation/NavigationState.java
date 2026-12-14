package com.amazon.lastmile.navigation;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.ui.tooling.ComposeViewAdapter$$ExternalSyntheticLambda5;
import coil3.network.okhttp.OkHttpNetworkFetcher$$ExternalSyntheticLambda2;
import com.amazon.safeguard.speeding.Speeding$$ExternalSyntheticLambda2;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: NavigationState.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \t2\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState;", "", "Initializing", "Ready", "Break", "Selected", "Navigating", "Arriving", "ParkedAtStop", "Companion", "Lcom/amazon/lastmile/navigation/NavigationState$Arriving;", "Lcom/amazon/lastmile/navigation/NavigationState$Break;", "Lcom/amazon/lastmile/navigation/NavigationState$Initializing;", "Lcom/amazon/lastmile/navigation/NavigationState$Navigating;", "Lcom/amazon/lastmile/navigation/NavigationState$ParkedAtStop;", "Lcom/amazon/lastmile/navigation/NavigationState$Ready;", "Lcom/amazon/lastmile/navigation/NavigationState$Selected;", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public interface NavigationState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\n\u0010\r\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Arriving;", "Lcom/amazon/lastmile/navigation/NavigationState;", "stopId", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStopId", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$navigation_service_public_release", "$serializer", "Companion", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Arriving implements NavigationState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String stopId;

        /* JADX INFO: compiled from: NavigationState.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Arriving$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/navigation/NavigationState$Arriving;", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Arriving> serializer() {
                return NavigationState$Arriving$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Arriving(int i2, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i2 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i2, 1, NavigationState$Arriving$$serializer.INSTANCE.getDescriptor());
            }
            this.stopId = str;
        }

        public Arriving(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            this.stopId = stopId;
        }

        public static /* synthetic */ Arriving copy$default(Arriving arriving, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = arriving.stopId;
            }
            return arriving.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final Arriving copy(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            return new Arriving(stopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Arriving) && Intrinsics.areEqual(this.stopId, ((Arriving) other).stopId);
        }

        public final String getStopId() {
            return this.stopId;
        }

        public int hashCode() {
            return this.stopId.hashCode();
        }

        public String toString() {
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Arriving: stop Id ", this.stopId);
        }
    }

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004¨\u0006\u000e"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Break;", "Lcom/amazon/lastmile/navigation/NavigationState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Break implements NavigationState {
        public static final Break INSTANCE = new Break();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Speeding$$ExternalSyntheticLambda2(7));

        private Break() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.amazon.lastmile.navigation.NavigationState.Break", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Break);
        }

        public int hashCode() {
            return 350275930;
        }

        public final KSerializer<Break> serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "Break";
        }
    }

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/navigation/NavigationState;", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<NavigationState> serializer() {
            return new SealedClassSerializer("com.amazon.lastmile.navigation.NavigationState", Reflection.getOrCreateKotlinClass(NavigationState.class), new KClass[]{Reflection.getOrCreateKotlinClass(Arriving.class), Reflection.getOrCreateKotlinClass(Break.class), Reflection.getOrCreateKotlinClass(Initializing.class), Reflection.getOrCreateKotlinClass(Navigating.class), Reflection.getOrCreateKotlinClass(ParkedAtStop.class), Reflection.getOrCreateKotlinClass(Ready.class), Reflection.getOrCreateKotlinClass(Selected.class)}, new KSerializer[]{NavigationState$Arriving$$serializer.INSTANCE, new ObjectSerializer("com.amazon.lastmile.navigation.NavigationState.Break", Break.INSTANCE, new Annotation[0]), new ObjectSerializer("com.amazon.lastmile.navigation.NavigationState.Initializing", Initializing.INSTANCE, new Annotation[0]), NavigationState$Navigating$$serializer.INSTANCE, NavigationState$ParkedAtStop$$serializer.INSTANCE, new ObjectSerializer("com.amazon.lastmile.navigation.NavigationState.Ready", Ready.INSTANCE, new Annotation[0]), NavigationState$Selected$$serializer.INSTANCE}, new Annotation[0]);
        }
    }

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004¨\u0006\u000e"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Initializing;", "Lcom/amazon/lastmile/navigation/NavigationState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Initializing implements NavigationState {
        public static final Initializing INSTANCE = new Initializing();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ComposeViewAdapter$$ExternalSyntheticLambda5(6));

        private Initializing() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.amazon.lastmile.navigation.NavigationState.Initializing", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initializing);
        }

        public int hashCode() {
            return -1362245742;
        }

        public final KSerializer<Initializing> serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "Initializing";
        }
    }

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\n\u0010\r\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Navigating;", "Lcom/amazon/lastmile/navigation/NavigationState;", "stopId", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStopId", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$navigation_service_public_release", "$serializer", "Companion", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Navigating implements NavigationState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String stopId;

        /* JADX INFO: compiled from: NavigationState.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Navigating$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/navigation/NavigationState$Navigating;", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Navigating> serializer() {
                return NavigationState$Navigating$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Navigating(int i2, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i2 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i2, 1, NavigationState$Navigating$$serializer.INSTANCE.getDescriptor());
            }
            this.stopId = str;
        }

        public Navigating(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            this.stopId = stopId;
        }

        public static /* synthetic */ Navigating copy$default(Navigating navigating, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = navigating.stopId;
            }
            return navigating.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final Navigating copy(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            return new Navigating(stopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Navigating) && Intrinsics.areEqual(this.stopId, ((Navigating) other).stopId);
        }

        public final String getStopId() {
            return this.stopId;
        }

        public int hashCode() {
            return this.stopId.hashCode();
        }

        public String toString() {
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Navigating: stop Id ", this.stopId);
        }
    }

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\n\u0010\r\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$ParkedAtStop;", "Lcom/amazon/lastmile/navigation/NavigationState;", "stopId", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStopId", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$navigation_service_public_release", "$serializer", "Companion", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class ParkedAtStop implements NavigationState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String stopId;

        /* JADX INFO: compiled from: NavigationState.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$ParkedAtStop$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/navigation/NavigationState$ParkedAtStop;", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<ParkedAtStop> serializer() {
                return NavigationState$ParkedAtStop$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ParkedAtStop(int i2, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i2 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i2, 1, NavigationState$ParkedAtStop$$serializer.INSTANCE.getDescriptor());
            }
            this.stopId = str;
        }

        public ParkedAtStop(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            this.stopId = stopId;
        }

        public static /* synthetic */ ParkedAtStop copy$default(ParkedAtStop parkedAtStop, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = parkedAtStop.stopId;
            }
            return parkedAtStop.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final ParkedAtStop copy(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            return new ParkedAtStop(stopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParkedAtStop) && Intrinsics.areEqual(this.stopId, ((ParkedAtStop) other).stopId);
        }

        public final String getStopId() {
            return this.stopId;
        }

        public int hashCode() {
            return this.stopId.hashCode();
        }

        public String toString() {
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("ParkedAtStop: stop Id ", this.stopId);
        }
    }

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004¨\u0006\u000e"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Ready;", "Lcom/amazon/lastmile/navigation/NavigationState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Ready implements NavigationState {
        public static final Ready INSTANCE = new Ready();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new OkHttpNetworkFetcher$$ExternalSyntheticLambda2(5));

        private Ready() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.amazon.lastmile.navigation.NavigationState.Ready", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Ready);
        }

        public int hashCode() {
            return 364661246;
        }

        public final KSerializer<Ready> serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "Ready";
        }
    }

    /* JADX INFO: compiled from: NavigationState.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\n\u0010\r\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Selected;", "Lcom/amazon/lastmile/navigation/NavigationState;", "stopId", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStopId", "()Ljava/lang/String;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$navigation_service_public_release", "$serializer", "Companion", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Selected implements NavigationState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String stopId;

        /* JADX INFO: compiled from: NavigationState.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/navigation/NavigationState$Selected$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/navigation/NavigationState$Selected;", "navigation-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Selected> serializer() {
                return NavigationState$Selected$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Selected(int i2, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i2 & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i2, 1, NavigationState$Selected$$serializer.INSTANCE.getDescriptor());
            }
            this.stopId = str;
        }

        public Selected(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            this.stopId = stopId;
        }

        public static /* synthetic */ Selected copy$default(Selected selected, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = selected.stopId;
            }
            return selected.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final Selected copy(String stopId) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            return new Selected(stopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Selected) && Intrinsics.areEqual(this.stopId, ((Selected) other).stopId);
        }

        public final String getStopId() {
            return this.stopId;
        }

        public int hashCode() {
            return this.stopId.hashCode();
        }

        public String toString() {
            return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Selected: stop Id ", this.stopId);
        }
    }
}
