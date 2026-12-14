package androidx.constraintlayout.core.dsl;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class KeyPositions extends Keys {
    private int[] mFrames;
    private String[] mTarget;
    private String mTransitionEasing = null;
    private Type mPositionType = null;
    private float[] mPercentWidth = null;
    private float[] mPercentHeight = null;
    private float[] mPercentX = null;
    private float[] mPercentY = null;

    public enum Type {
        CARTESIAN,
        SCREEN,
        PATH
    }

    public KeyPositions(int i2, String... strArr) {
        this.mFrames = null;
        this.mTarget = strArr;
        int[] iArr = new int[i2];
        this.mFrames = iArr;
        float length = 100.0f / (iArr.length + 1);
        int i3 = 0;
        while (true) {
            int[] iArr2 = this.mFrames;
            if (i3 >= iArr2.length) {
                return;
            }
            iArr2[i3] = (int) ((i3 * length) + length);
            i3++;
        }
    }

    public int[] getFrames() {
        return this.mFrames;
    }

    public float[] getPercentHeight() {
        return this.mPercentHeight;
    }

    public float[] getPercentWidth() {
        return this.mPercentWidth;
    }

    public float[] getPercentX() {
        return this.mPercentX;
    }

    public float[] getPercentY() {
        return this.mPercentY;
    }

    public Type getPositionType() {
        return this.mPositionType;
    }

    public String[] getTarget() {
        return this.mTarget;
    }

    public String getTransitionEasing() {
        return this.mTransitionEasing;
    }

    public void setFrames(int... iArr) {
        this.mFrames = iArr;
    }

    public void setPercentHeight(float... fArr) {
        this.mPercentHeight = fArr;
    }

    public void setPercentWidth(float... fArr) {
        this.mPercentWidth = fArr;
    }

    public void setPercentX(float... fArr) {
        this.mPercentX = fArr;
    }

    public void setPercentY(float... fArr) {
        this.mPercentY = fArr;
    }

    public void setPositionType(Type type) {
        this.mPositionType = type;
    }

    public void setTransitionEasing(String str) {
        this.mTransitionEasing = str;
    }

    public String toString() {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("KeyPositions:{\n");
        append(sbM, TypedValues.AttributesType.S_TARGET, this.mTarget);
        sbM.append("frame:");
        sbM.append(Arrays.toString(this.mFrames));
        sbM.append(",\n");
        if (this.mPositionType != null) {
            sbM.append("type:'");
            sbM.append(this.mPositionType);
            sbM.append("',\n");
        }
        append(sbM, "easing", this.mTransitionEasing);
        append(sbM, "percentX", this.mPercentX);
        append(sbM, "percentX", this.mPercentY);
        append(sbM, "percentWidth", this.mPercentWidth);
        append(sbM, "percentHeight", this.mPercentHeight);
        sbM.append("},\n");
        return sbM.toString();
    }
}
