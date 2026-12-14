package com.amazon.accesspointdxcore.model.common;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class Dimension {
    Length breadth;
    Length height;
    Length length;

    public Dimension(Length length, Length length2, Length length3) {
        if (length == null) {
            throw new NullPointerException("length is marked non-null but is null");
        }
        if (length2 == null) {
            throw new NullPointerException("breadth is marked non-null but is null");
        }
        if (length3 == null) {
            throw new NullPointerException("height is marked non-null but is null");
        }
        this.length = length;
        this.breadth = length2;
        this.height = length3;
    }

    public Length getBreadth() {
        return this.breadth;
    }

    public Length getHeight() {
        return this.height;
    }

    public Length getLength() {
        return this.length;
    }

    public String toString() {
        return "Dimension(length=" + getLength() + ", breadth=" + getBreadth() + ", height=" + getHeight() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
