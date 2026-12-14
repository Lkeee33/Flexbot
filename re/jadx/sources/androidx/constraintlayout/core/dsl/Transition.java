package androidx.constraintlayout.core.dsl;

import a.C0742g$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes13.dex */
public class Transition {
    private String mConstraintSetEnd;
    private String mConstraintSetStart;
    private String mId;
    private OnSwipe mOnSwipe = null;
    final int UNSET = -1;
    private final int DEFAULT_DURATION = 400;
    private final float DEFAULT_STAGGER = 0.0f;
    private int mDefaultInterpolator = 0;
    private String mDefaultInterpolatorString = null;
    private int mDefaultInterpolatorID = -1;
    private int mDuration = 400;
    private float mStagger = 0.0f;
    private KeyFrames mKeyFrames = new KeyFrames();

    public Transition(String str, String str2) {
        this.mId = null;
        this.mConstraintSetEnd = null;
        this.mConstraintSetStart = null;
        this.mId = "default";
        this.mConstraintSetStart = str;
        this.mConstraintSetEnd = str2;
    }

    public Transition(String str, String str2, String str3) {
        this.mId = null;
        this.mConstraintSetEnd = null;
        this.mConstraintSetStart = null;
        this.mId = str;
        this.mConstraintSetStart = str2;
        this.mConstraintSetEnd = str3;
    }

    public String getId() {
        return this.mId;
    }

    public void setDuration(int i2) {
        this.mDuration = i2;
    }

    public void setFrom(String str) {
        this.mConstraintSetStart = str;
    }

    public void setId(String str) {
        this.mId = str;
    }

    public void setKeyFrames(Keys keys) {
        this.mKeyFrames.add(keys);
    }

    public void setOnSwipe(OnSwipe onSwipe) {
        this.mOnSwipe = onSwipe;
    }

    public void setStagger(float f2) {
        this.mStagger = f2;
    }

    public void setTo(String str) {
        this.mConstraintSetEnd = str;
    }

    public String toJson() {
        return toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mId);
        sb.append(":{\nfrom:'");
        sb.append(this.mConstraintSetStart);
        sb.append("',\nto:'");
        String strM = G$$ExternalSyntheticOutline0.m(sb, this.mConstraintSetEnd, "',\n");
        if (this.mDuration != 400) {
            strM = ExifInterface$$ExternalSyntheticOutline0.m(",\n", this.mDuration, C0742g$$ExternalSyntheticOutline0.m(strM, "duration:"));
        }
        if (this.mStagger != 0.0f) {
            strM = D$$ExternalSyntheticOutline1.m(C0742g$$ExternalSyntheticOutline0.m(strM, "stagger:"), ",\n", this.mStagger);
        }
        if (this.mOnSwipe != null) {
            StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(strM);
            sbM.append(this.mOnSwipe.toString());
            strM = sbM.toString();
        }
        StringBuilder sbM2 = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(strM);
        sbM2.append(this.mKeyFrames.toString());
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(sbM2.toString(), "},\n");
    }
}
