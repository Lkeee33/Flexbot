package org.webrtc;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda6;

/* JADX INFO: loaded from: classes21.dex */
public class Size {
    public int height;
    public int width;

    public Size(int i2, int i3) {
        this.width = i2;
        this.height = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.width == size.width && this.height == size.height;
    }

    public int hashCode() {
        return (this.width * 65537) + 1 + this.height;
    }

    public String toString() {
        return Transition$$ExternalSyntheticLambda6.m(this.width, this.height, "x");
    }
}
