package com.bugsnag.android.ndk;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: OpaqueValue.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/bugsnag/android/ndk/OpaqueValue;", "", "", "json", "Ljava/lang/String;", "getJson", "()Ljava/lang/String;", "Companion", "bugsnag-plugin-android-ndk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OpaqueValue {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final int INITIAL_BUFFER_SIZE = 256;
    private static final int MAX_NDK_STRING_LENGTH = 64;
    private static final int US_ASCII_MAX_CODEPOINT = 127;
    public final String json;

    /* JADX INFO: compiled from: OpaqueValue.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bugsnag/android/ndk/OpaqueValue$Companion;", "", "<init>", "()V", "", "INITIAL_BUFFER_SIZE", "I", "MAX_NDK_STRING_LENGTH", "US_ASCII_MAX_CODEPOINT", "bugsnag-plugin-android-ndk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
        
            if (r2.length < 64) goto L21;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object makeSafe(java.lang.Object r7) {
            /*
                boolean r0 = r7 instanceof java.lang.Boolean
                if (r0 == 0) goto L5
                return r7
            L5:
                boolean r0 = r7 instanceof java.lang.Number
                if (r0 == 0) goto La
                return r7
            La:
                boolean r0 = r7 instanceof java.lang.String
                r1 = 0
                if (r0 == 0) goto L3d
                r2 = r7
                java.lang.String r2 = (java.lang.String) r2
                int r3 = r2.length()
                r4 = 64
                if (r3 < r4) goto L1b
                goto L3d
            L1b:
                r3 = r1
            L1c:
                int r5 = r2.length()
                if (r3 >= r5) goto L3c
                char r5 = r2.charAt(r3)
                r6 = 127(0x7f, float:1.78E-43)
                if (r5 > r6) goto L2d
                int r3 = r3 + 1
                goto L1c
            L2d:
                java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8
                byte[] r2 = r2.getBytes(r3)
                java.lang.String r3 = "this as java.lang.String).getBytes(charset)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                int r2 = r2.length
                if (r2 >= r4) goto L3d
            L3c:
                return r7
            L3d:
                r2 = 0
                if (r0 != 0) goto L4e
                boolean r0 = r7 instanceof java.util.Map
                if (r0 != 0) goto L4e
                boolean r0 = r7 instanceof java.util.Collection
                if (r0 != 0) goto L4e
                boolean r0 = r7 instanceof java.lang.Object[]
                if (r0 == 0) goto L4d
                goto L4e
            L4d:
                return r2
            L4e:
                com.bugsnag.android.ndk.OpaqueValue r0 = new com.bugsnag.android.ndk.OpaqueValue
                java.io.StringWriter r3 = new java.io.StringWriter
                r4 = 256(0x100, float:3.59E-43)
                r3.<init>(r4)
                com.bugsnag.android.JsonStream r4 = new com.bugsnag.android.JsonStream     // Catch: java.lang.Throwable -> L6a
                r4.<init>(r3)     // Catch: java.lang.Throwable -> L6a
                r4.value(r7, r1)     // Catch: java.lang.Throwable -> L6a
                kotlin.io.CloseableKt.closeFinally(r3, r2)
                java.lang.String r7 = r3.toString()
                r0.<init>(r7)
                return r0
            L6a:
                r7 = move-exception
                throw r7     // Catch: java.lang.Throwable -> L6c
            L6c:
                r0 = move-exception
                kotlin.io.CloseableKt.closeFinally(r3, r7)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bugsnag.android.ndk.OpaqueValue.Companion.makeSafe(java.lang.Object):java.lang.Object");
        }
    }

    public OpaqueValue(String str) {
        this.json = str;
    }

    @JvmStatic
    public static final Object makeSafe(Object obj) {
        INSTANCE.getClass();
        return Companion.makeSafe(obj);
    }

    public final String getJson() {
        return this.json;
    }
}
