package org.apache.commons.lang.builder;

import org.apache.commons.lang.ClassUtils;

/* JADX INFO: loaded from: classes20.dex */
public class ToStringBuilder {
    private static volatile ToStringStyle defaultStyle = ToStringStyle.DEFAULT_STYLE;
    public final StringBuffer buffer;
    public final Object object;
    public final ToStringStyle style;

    public ToStringBuilder(Object obj, ToStringStyle toStringStyle) {
        toStringStyle = toStringStyle == null ? getDefaultStyle() : toStringStyle;
        StringBuffer stringBuffer = new StringBuffer(512);
        this.buffer = stringBuffer;
        this.style = toStringStyle;
        this.object = obj;
        if (obj == null) {
            toStringStyle.getClass();
            return;
        }
        if (toStringStyle.useClassName) {
            ToStringStyle.register(obj);
            if (toStringStyle.useShortClassName) {
                stringBuffer.append(ClassUtils.getShortClassName(obj.getClass()));
            } else {
                stringBuffer.append(obj.getClass().getName());
            }
        }
        if (toStringStyle.useIdentityHashCode) {
            ToStringStyle.register(obj);
            stringBuffer.append('@');
            stringBuffer.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        stringBuffer.append(toStringStyle.contentStart);
        if (toStringStyle.fieldSeparatorAtStart) {
            stringBuffer.append(toStringStyle.fieldSeparator);
        }
    }

    public static ToStringStyle getDefaultStyle() {
        return defaultStyle;
    }

    public static String reflectionToString(Object obj) {
        return ReflectionToStringBuilder.toString(obj);
    }

    public static String reflectionToString(Object obj, ToStringStyle toStringStyle) {
        return ReflectionToStringBuilder.toString(obj, toStringStyle);
    }

    public static String reflectionToString(Object obj, ToStringStyle toStringStyle, boolean z2) {
        return ReflectionToStringBuilder.toString(obj, toStringStyle, z2, false, null);
    }

    public static String reflectionToString(Object obj, ToStringStyle toStringStyle, boolean z2, Class cls) {
        return ReflectionToStringBuilder.toString(obj, toStringStyle, z2, false, cls);
    }

    public static void setDefaultStyle(ToStringStyle toStringStyle) {
        if (toStringStyle == null) {
            throw new IllegalArgumentException("The style must not be null");
        }
        defaultStyle = toStringStyle;
    }

    public String toString() {
        ToStringStyle toStringStyle = this.style;
        StringBuffer stringBuffer = this.buffer;
        Object obj = this.object;
        if (obj == null) {
            toStringStyle.getClass();
            stringBuffer.append("<null>");
        } else {
            toStringStyle.getClass();
            int length = stringBuffer.length();
            int length2 = toStringStyle.fieldSeparator.length();
            if (length > 0 && length2 > 0 && length >= length2) {
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        stringBuffer.setLength(length - length2);
                        break;
                    }
                    if (stringBuffer.charAt((length - 1) - i2) != toStringStyle.fieldSeparator.charAt((length2 - 1) - i2)) {
                        break;
                    }
                    i2++;
                }
            }
            stringBuffer.append(toStringStyle.contentEnd);
            ToStringStyle.unregister(obj);
        }
        return stringBuffer.toString();
    }
}
