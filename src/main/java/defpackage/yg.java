package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:yg.class */
public final class yg {
    private static short[] a = {0, 18, 36, 54, 71, 89, 107, 125, 143, 160, 178, 195, 213, 230, 248, 265, 282, 299, 316, 333, 350, 367, 384, 400, 416, 433, 449, 465, 481, 496, 512, 527, 543, 558, 573, 587, 602, 616, 630, 644, 658, 672, 685, 698, 711, 724, 737, 749, 761, 773, 784, 796, 807, 818, 828, 839, 849, 859, 868, 878, 887, 896, 904, 912, 920, 928, 935, 943, 949, 956, 962, 968, 974, 979, 984, 989, 994, 998, 1002, 1005, 1008, 1011, 1014, 1016, 1018, 1020, 1022, 1023, 1023, 1024, 1024};
    private static short[] b = new short[91];
    private static int[] c = new int[91];

    /* JADX WARN: Multi-variable type inference failed */
    static {
        for (int i = 0; i <= 90; i++) {
            b[i] = a[90 - i];
            if (b[i] == 0) {
                c[i] = Integer.MAX_VALUE;
            } else {
                c[i] = (a[i] << 10) / b[i];
            }
        }
        String[] strArr = {new String[]{"áàảãạăắằẳẵặâấầẩẫậ", "éèẻẽẹêếềểễệ", "íìỉĩị", "óòỏõọôốồổỗộ", "ơớờởỡợ", "úùủũụưứừửữự", "ýỳỷỹỵ"}, new String[]{"a", "e", "i", "o", "o", "u", "y"}};
    }

    public static final int a(int i) {
        return (i < 0 || i >= 90) ? (i < 90 || i >= 180) ? (i < 180 || i >= 270) ? -a[360 - i] : -a[i - 180] : a[180 - i] : a[i];
    }

    public static final int b(int i) {
        return (i < 0 || i >= 90) ? (i < 90 || i >= 180) ? (i < 180 || i >= 270) ? b[360 - i] : -b[i - 180] : -b[180 - i] : b[i];
    }

    public static final int a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (i != 0) {
            int iAbs = Math.abs((i2 << 10) / i);
            int i6 = 0;
            while (true) {
                if (i6 > 90) {
                    i5 = 0;
                    break;
                }
                if (c[i6] >= iAbs) {
                    i5 = i6;
                    break;
                }
                i6++;
            }
            i4 = i5;
            if (i2 >= 0 && i < 0) {
                i4 = 180 - i4;
            }
            if (i2 < 0 && i < 0) {
                i4 += 180;
            }
            if (i2 < 0 && i >= 0) {
                i3 = 360 - i4;
            }
            return i4;
        }
        i3 = i2 > 0 ? 90 : 270;
        i4 = i3;
        return i4;
    }

    public static final int c(int i) {
        if (i >= 360) {
            i -= 360;
        }
        if (i < 0) {
            i += 360;
        }
        return i;
    }

    public static int a(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = ((i - i3) * (i - i3)) + ((i2 - i4) * (i2 - i4));
        if (i6 <= 0) {
            return 0;
        }
        int i7 = (i6 + 1) / 2;
        do {
            i5 = i7;
            i7 = (i7 / 2) + (i6 / (i7 * 2));
        } while (Math.abs(i5 - i7) > 1);
        return i7;
    }

    public static boolean a(vh vhVar, vh vhVar2) {
        return Math.abs(vhVar.cL - vhVar2.cL) < (acv.m / 2) + 100 && Math.abs(vhVar.cM - vhVar2.cM) < (acv.m / 2) + 100;
    }

    public static void a(Vector vector) {
        a(vector, 0, vector.size() - 1);
    }

    private static void a(Vector vector, int i, int i2) {
        if (i2 - i <= 0) {
            return;
        }
        try {
            int iA = a(vector, i, i2, ((vh) vector.elementAt(i2)).e_());
            a(vector, i, iA - 1);
            a(vector, iA + 1, i2);
        } catch (Exception unused) {
        }
    }

    private static int a(Vector vector, int i, int i2, int i3) {
        int i4 = i - 1;
        int i5 = i2;
        while (true) {
            try {
                i4++;
                if (((vh) vector.elementAt(i4)).e_() >= i3) {
                    while (i5 > 0) {
                        i5--;
                        if (((vh) vector.elementAt(i5)).e_() <= i3) {
                            break;
                        }
                    }
                    if (i4 >= i5) {
                        break;
                    }
                    b(vector, i4, i5);
                }
            } catch (Exception unused) {
            }
        }
        b(vector, i4, i2);
        return i4;
    }

    private static void b(Vector vector, int i, int i2) {
        Object objElementAt = vector.elementAt(i2);
        if (((vh) vector.elementAt(i2)).e_() != ((vh) vector.elementAt(i)).e_()) {
            vector.setElementAt(vector.elementAt(i), i2);
            vector.setElementAt(objElementAt, i);
        }
    }

    public static int d(int i) {
        return i > 0 ? i : -i;
    }

    public static short b(vh vhVar, vh vhVar2) {
        try {
            return d(vhVar.cL - vhVar2.cL) < d(vhVar.cM - vhVar2.cM) ? vhVar2.cM > vhVar.cM ? (short) 0 : (short) 1 : vhVar2.cL < vhVar.cL ? (short) 2 : (short) 3;
        } catch (Exception unused) {
            return (short) 0;
        }
    }

    public static String[] a(String str, String str2) {
        Vector vector = new Vector();
        int iIndexOf = str.indexOf(str2);
        while (true) {
            int i = iIndexOf;
            if (i < 0) {
                break;
            }
            vector.addElement(str.substring(0, i));
            String strSubstring = str.substring(i + str2.length());
            str = strSubstring;
            iIndexOf = strSubstring.indexOf(str2);
        }
        vector.addElement(str);
        String[] strArr = new String[vector.size()];
        if (vector.size() > 0) {
            for (int i2 = 0; i2 < vector.size(); i2++) {
                strArr[i2] = (String) vector.elementAt(i2);
            }
        }
        return strArr;
    }

    public static int b(int i, int i2, int i3, int i4) {
        return yi.b(i, i3, i2, i4);
    }
}
