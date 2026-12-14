package org.objectweb.asm;

import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.value.Keyframe;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes21.dex */
public abstract class FieldVisitor implements AnimatableValue {
    public final /* synthetic */ int $r8$classId;
    public Object fv;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FieldVisitor(Object obj) {
        this(Collections.singletonList(new Keyframe(obj)));
        this.$r8$classId = 1;
    }

    public FieldVisitor(List list) {
        this.$r8$classId = 1;
        this.fv = list;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public List getKeyframes() {
        return (List) this.fv;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    public boolean isStatic() {
        List list = (List) this.fv;
        return list.isEmpty() || (list.size() == 1 && ((Keyframe) list.get(0)).isStatic());
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 1:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.fv;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
