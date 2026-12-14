package net.sf.scuba.data;

/* JADX INFO: loaded from: classes20.dex */
public enum Gender {
    MALE { // from class: net.sf.scuba.data.Gender.1
        @Override // net.sf.scuba.data.Gender
        public int toInt() {
            return 1;
        }
    },
    FEMALE { // from class: net.sf.scuba.data.Gender.2
        @Override // net.sf.scuba.data.Gender
        public int toInt() {
            return 2;
        }
    },
    UNKNOWN { // from class: net.sf.scuba.data.Gender.3
        @Override // net.sf.scuba.data.Gender
        public int toInt() {
            return 255;
        }
    },
    UNSPECIFIED { // from class: net.sf.scuba.data.Gender.4
        @Override // net.sf.scuba.data.Gender
        public int toInt() {
            return 0;
        }
    };

    public static Gender getInstance(int i2) {
        for (Gender gender : values()) {
            if (gender.toInt() == i2) {
                return gender;
            }
        }
        return UNKNOWN;
    }

    public abstract int toInt();
}
