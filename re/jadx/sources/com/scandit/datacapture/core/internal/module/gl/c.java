package com.scandit.datacapture.core.internal.module.gl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 com.scandit.datacapture.core.internal.module.gl.c[], still in use, count: 1, list:
  (r0v5 com.scandit.datacapture.core.internal.module.gl.c[]) from 0x00cd: INVOKE (r0v5 com.scandit.datacapture.core.internal.module.gl.c[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes19.dex */
public final class c {
    /* JADX INFO: Fake field, exist only in values array */
    EGL_SUCCESS(12288, "The last function succeeded without error."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_NOT_INITIALIZED(12289, "EGL is not initialized, or could not be initialized, for the specified EGL display connection."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_ACCESS(12290, "EGL cannot access a requested resource (for example a context is bound in another thread)."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_ALLOC(12291, "EGL failed to allocate resources for the requested operation."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_ATTRIBUTE(12292, "An unrecognized attribute or attribute value was passed in the attribute list."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_CONFIG(12293, "An EGLConfig argument does not name a valid EGL frame buffer configuration."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_CONTEXT(12294, "An EGLContext argument does not name a valid EGL rendering context."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_CURRENT_SURFACE(12295, "The current surface of the calling thread is a window, pixel buffer or pixmap that is no longer valid."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_DISPLAY(12296, "An EGLDisplay argument does not name a valid EGL display connection."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_MATCH(12297, "Arguments are inconsistent (for example, a valid context requires buffers not supplied by a valid surface)."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_NATIVE_PIXMAP(12298, "A NativePixmapType argument does not refer to a valid native pixmap."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_NATIVE_WINDOW(12299, "A NativeWindowType argument does not refer to a valid native window."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_PARAMETER(12300, "One or more argument values are invalid."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_BAD_SURFACE(12301, "An EGLSurface argument does not name a valid surface (window, pixel buffer or pixmap) configured for GL rendering."),
    /* JADX INFO: Fake field, exist only in values array */
    EGL_CONTEXT_LOST(12302, "A power management event has occurred. The application must destroy all contexts and reinitialise OpenGL ES state and objects to continue rendering.");


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6271c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6274b;

    static {
        EnumEntriesKt.enumEntries(cVarArr);
        f6271c = new b();
    }

    public c(int i2, String str) {
        super(str, i);
        this.f6273a = i2;
        this.f6274b = str;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f6272d.clone();
    }
}
