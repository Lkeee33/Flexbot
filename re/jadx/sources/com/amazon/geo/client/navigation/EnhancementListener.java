package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class EnhancementListener {

    public static final class CppProxy extends EnhancementListener {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j2) {
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native void native_onAddHazardCue(long j2, String str, ECSafetyCue eCSafetyCue);

        private native void native_onAddUtterance(long j2, String str, AddUtteranceEnhancement addUtteranceEnhancement);

        private native void native_onEditUtterance(long j2, String str, EditUtteranceEnhancement editUtteranceEnhancement);

        private native void native_onRemoveUtterance(long j2, String str, RemoveUtteranceEnhancement removeUtteranceEnhancement);

        private native void native_onTripSummary(long j2, String str, TripSummaryEnhancement tripSummaryEnhancement);

        @Override // com.amazon.geo.client.navigation.EnhancementListener
        public void onAddHazardCue(String str, ECSafetyCue eCSafetyCue) {
            native_onAddHazardCue(this.nativeRef, str, eCSafetyCue);
        }

        @Override // com.amazon.geo.client.navigation.EnhancementListener
        public void onAddUtterance(String str, AddUtteranceEnhancement addUtteranceEnhancement) {
            native_onAddUtterance(this.nativeRef, str, addUtteranceEnhancement);
        }

        @Override // com.amazon.geo.client.navigation.EnhancementListener
        public void onEditUtterance(String str, EditUtteranceEnhancement editUtteranceEnhancement) {
            native_onEditUtterance(this.nativeRef, str, editUtteranceEnhancement);
        }

        @Override // com.amazon.geo.client.navigation.EnhancementListener
        public void onRemoveUtterance(String str, RemoveUtteranceEnhancement removeUtteranceEnhancement) {
            native_onRemoveUtterance(this.nativeRef, str, removeUtteranceEnhancement);
        }

        @Override // com.amazon.geo.client.navigation.EnhancementListener
        public void onTripSummary(String str, TripSummaryEnhancement tripSummaryEnhancement) {
            native_onTripSummary(this.nativeRef, str, tripSummaryEnhancement);
        }
    }

    public abstract void onAddHazardCue(String str, ECSafetyCue eCSafetyCue);

    public abstract void onAddUtterance(String str, AddUtteranceEnhancement addUtteranceEnhancement);

    public abstract void onEditUtterance(String str, EditUtteranceEnhancement editUtteranceEnhancement);

    public abstract void onRemoveUtterance(String str, RemoveUtteranceEnhancement removeUtteranceEnhancement);

    public abstract void onTripSummary(String str, TripSummaryEnhancement tripSummaryEnhancement);
}
