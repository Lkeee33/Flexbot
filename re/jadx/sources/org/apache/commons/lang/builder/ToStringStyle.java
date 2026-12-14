package org.apache.commons.lang.builder;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.lang.ClassUtils;
import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.SystemUtils;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes20.dex */
public abstract class ToStringStyle implements Serializable {
    public static final ToStringStyle DEFAULT_STYLE = new DefaultToStringStyle();
    public static final ToStringStyle MULTI_LINE_STYLE = new MultiLineToStringStyle();
    public static final ToStringStyle NO_FIELD_NAMES_STYLE = new NoFieldNameToStringStyle();
    public static final ToStringStyle SHORT_PREFIX_STYLE = new ShortPrefixToStringStyle();
    public static final ToStringStyle SIMPLE_STYLE = new SimpleToStringStyle();
    private static final ThreadLocal REGISTRY = new ThreadLocal();
    public boolean useFieldNames = true;
    public boolean useClassName = true;
    public boolean useShortClassName = false;
    public boolean useIdentityHashCode = true;
    public String contentStart = "[";
    public String contentEnd = "]";
    public boolean fieldSeparatorAtStart = false;
    public String fieldSeparator = ",";

    public static final class DefaultToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;
    }

    public static final class MultiLineToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        public MultiLineToStringStyle() {
            this.contentStart = "[";
            StringBuffer stringBuffer = new StringBuffer();
            String str = SystemUtils.LINE_SEPARATOR;
            stringBuffer.append(str);
            stringBuffer.append("  ");
            String string = stringBuffer.toString();
            this.fieldSeparator = string == null ? "" : string;
            this.fieldSeparatorAtStart = true;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str);
            stringBuffer2.append("]");
            String string2 = stringBuffer2.toString();
            this.contentEnd = string2 != null ? string2 : "";
        }
    }

    public static final class NoFieldNameToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        public NoFieldNameToStringStyle() {
            this.useFieldNames = false;
        }
    }

    public static final class ShortPrefixToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        public ShortPrefixToStringStyle() {
            this.useShortClassName = true;
            this.useIdentityHashCode = false;
        }
    }

    public static final class SimpleToStringStyle extends ToStringStyle {
        private static final long serialVersionUID = 1;

        public SimpleToStringStyle() {
            this.useClassName = false;
            this.useIdentityHashCode = false;
            this.useFieldNames = false;
            this.contentStart = "";
            this.contentEnd = "";
        }
    }

    public static Map getRegistry() {
        return (Map) REGISTRY.get();
    }

    public static boolean isRegistered(Object obj) {
        Map registry = getRegistry();
        return registry != null && registry.containsKey(obj);
    }

    public static void register(Object obj) {
        if (obj != null) {
            Map registry = getRegistry();
            if (registry == null) {
                registry = new WeakHashMap();
                REGISTRY.set(registry);
            }
            registry.put(obj, null);
        }
    }

    public static void unregister(Object obj) {
        Map registry;
        if (obj == null || (registry = getRegistry()) == null) {
            return;
        }
        registry.remove(obj);
        if (registry.isEmpty()) {
            REGISTRY.set(null);
        }
    }

    public final void append(StringBuffer stringBuffer, String str, Object obj) {
        if (this.useFieldNames && str != null) {
            stringBuffer.append(str);
            stringBuffer.append("=");
        }
        if (obj == null) {
            stringBuffer.append("<null>");
        } else {
            appendInternal(stringBuffer, obj, true);
        }
        stringBuffer.append(this.fieldSeparator);
    }

    public final void appendInternal(StringBuffer stringBuffer, Object obj, boolean z2) {
        if (isRegistered(obj) && !(obj instanceof Number) && !(obj instanceof Boolean) && !(obj instanceof Character)) {
            ObjectUtils.identityToString(stringBuffer, obj);
            return;
        }
        register(obj);
        try {
            if (obj instanceof Collection) {
                if (z2) {
                    stringBuffer.append((Collection) obj);
                } else {
                    appendSummarySize(stringBuffer, ((Collection) obj).size());
                }
            } else if (!(obj instanceof Map)) {
                int i2 = 0;
                if (obj instanceof long[]) {
                    if (z2) {
                        long[] jArr = (long[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < jArr.length) {
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(jArr[i2]);
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((long[]) obj).length);
                    }
                } else if (obj instanceof int[]) {
                    if (z2) {
                        int[] iArr = (int[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < iArr.length) {
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(iArr[i2]);
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((int[]) obj).length);
                    }
                } else if (obj instanceof short[]) {
                    if (z2) {
                        short[] sArr = (short[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < sArr.length) {
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append((int) sArr[i2]);
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((short[]) obj).length);
                    }
                } else if (obj instanceof byte[]) {
                    if (z2) {
                        byte[] bArr = (byte[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < bArr.length) {
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append((int) bArr[i2]);
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((byte[]) obj).length);
                    }
                } else if (obj instanceof char[]) {
                    if (z2) {
                        char[] cArr = (char[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < cArr.length) {
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(cArr[i2]);
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((char[]) obj).length);
                    }
                } else if (obj instanceof double[]) {
                    if (z2) {
                        double[] dArr = (double[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < dArr.length) {
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(dArr[i2]);
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((double[]) obj).length);
                    }
                } else if (obj instanceof float[]) {
                    if (z2) {
                        float[] fArr = (float[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < fArr.length) {
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(fArr[i2]);
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((float[]) obj).length);
                    }
                } else if (obj instanceof boolean[]) {
                    if (z2) {
                        boolean[] zArr = (boolean[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < zArr.length) {
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(zArr[i2]);
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((boolean[]) obj).length);
                    }
                } else if (obj.getClass().isArray()) {
                    if (z2) {
                        Object[] objArr = (Object[]) obj;
                        stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
                        while (i2 < objArr.length) {
                            Object obj2 = objArr[i2];
                            if (i2 > 0) {
                                stringBuffer.append(",");
                            }
                            if (obj2 == null) {
                                stringBuffer.append("<null>");
                            } else {
                                appendInternal(stringBuffer, obj2, true);
                            }
                            i2++;
                        }
                        stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
                    } else {
                        appendSummarySize(stringBuffer, ((Object[]) obj).length);
                    }
                } else if (z2) {
                    stringBuffer.append(obj);
                } else {
                    stringBuffer.append("<");
                    stringBuffer.append(ClassUtils.getShortClassName(obj.getClass()));
                    stringBuffer.append(">");
                }
            } else if (z2) {
                stringBuffer.append((Map) obj);
            } else {
                appendSummarySize(stringBuffer, ((Map) obj).size());
            }
        } finally {
            unregister(obj);
        }
    }

    public final void appendSummarySize(StringBuffer stringBuffer, int i2) {
        stringBuffer.append("<size=");
        stringBuffer.append(i2);
        stringBuffer.append(">");
    }
}
