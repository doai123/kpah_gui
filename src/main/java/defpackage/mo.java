package defpackage;

import java.util.Random;
import java.util.Vector;

/* loaded from: KPAH_225.jar:mo.class */
public abstract class mo {
    public static int[] a = {3, 3, 3, 3, 4, 4, 5, 6, 7, 8, 8};
    protected static final byte[] b = {-2, 2, 20, -20};
    protected static final byte[] c = {-30, -30, -30, -30};
    protected static final byte[] d = {-2, 2, -8, 8};
    protected static final byte[] e = {-10, -30, -10, -10};
    private static byte[] f = {-2, 2, -14, 14};
    private static byte[] g = {-2, -28, -10, -10};
    private static byte[] h = {-10, 10, 10, -10};
    private static byte[] i = {-30, -26, -30, -30};
    private static byte[] j = {-30, -15, 0, 15, 30, 15, 0, -15};
    private static byte[] k = {0, 13, 20, 13, 0, -13, -20, -13};

    public void a(hw hwVar) {
        if (hwVar.ap == null) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) -1;
        }
        hwVar.O = (byte) 4;
    }

    public void a(bb bbVar) {
    }

    public void a(Vector vector) {
    }

    public void b(Vector vector) {
    }

    public int a() {
        return 1;
    }

    public void a(int i2) {
    }

    public static void a(hw hwVar, int i2) {
        if (hwVar.av == 20) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
            return;
        }
        if (hwVar.av == 17 || hwVar.av == 16 || hwVar.av == 18 || hwVar.av == 19) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
            return;
        }
        if (hwVar.av == 15 || hwVar.av == 14) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
            return;
        }
        if (hwVar.av == 13 || hwVar.av == 12) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
            return;
        }
        hwVar.O = (byte) 4;
        hwVar.ay = (short) 4;
        if (hwVar.av < 6) {
            abm.b(hwVar.cL - (20 - hwVar.av), hwVar.cM - 4, 4);
            abm.b(hwVar.cL + (20 - hwVar.av), hwVar.cM - 4, 4);
            abm.b(hwVar.cL, (hwVar.cM - 4) + (20 - hwVar.av), 4);
            if (i2 == 1) {
                acv.s.C = 20;
                abm.b(hwVar.ap.cL - (20 - hwVar.av), hwVar.ap.cM - 4, 4);
                abm.b(hwVar.ap.cL + (20 - hwVar.av), hwVar.ap.cM - 4, 4);
                abm.b(hwVar.ap.cL, (hwVar.ap.cM - 4) - (20 - hwVar.av), 4);
                abm.b(hwVar.ap.cL, (hwVar.ap.cM - 4) + (20 - hwVar.av), 4);
            }
        }
        if (hwVar.av % 3 == 0) {
            abm.a(hwVar.cL + h[hwVar.D], hwVar.cM + i[hwVar.D], 11);
        }
    }

    public final void a(hw hwVar, boolean z, int i2, int i3) {
        a(hwVar, i3);
        if (hwVar.av == 13) {
            Random random = new Random(System.currentTimeMillis());
            int i4 = 0;
            int i5 = 0;
            if (z) {
                int iNextInt = random.nextInt() % 20;
                i4 = iNextInt;
                i5 = iNextInt;
            }
            if ((hwVar.D == 0 || hwVar.D == 1) && z) {
                i5 = 0;
            } else {
                i4 = 0;
            }
            if (hwVar.ap != null) {
                if (hwVar.ap.cG == 1) {
                    if (hwVar.bB == 0) {
                        abm.a(hwVar.ap.cL + i4, (hwVar.ap.cM - 10) + i5, 11);
                        ((bb) hwVar.ap).a_();
                    } else if (hwVar.bB == 2) {
                        abm.a(hwVar.ap.cL + i4, (hwVar.ap.cM - 10) + i5, 12);
                        ((bb) hwVar.ap).l();
                    }
                }
                hwVar.ap.u = 2;
            }
            if (i3 == 0) {
                abm.b((hwVar.ap.cL - 10) + i4, (hwVar.ap.cM - 25) + i5, 14);
                abm.b(hwVar.ap.cL + 10 + i4, (hwVar.ap.cM - 25) + i5, 14);
                abm.b(hwVar.ap.cL + i4, ((hwVar.ap.cM - 25) - 10) + i5, 14);
            }
            if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                acv.s.a(new StringBuffer("-").append(hwVar.aM / i2).toString(), 0, hwVar.ap.cL, hwVar.ap.cM - 15, -1, -2);
            }
            if (hwVar.bB == 0 || hwVar.bB >= zp.d.length) {
                return;
            }
            acv.s.a(zp.d[hwVar.bB], 0, hwVar.ap.cL, hwVar.ap.cM - 15, 2, -2);
        }
    }

    public static void b(hw hwVar) {
        if (hwVar.av == 15) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
            return;
        }
        if (hwVar.av == 14 || hwVar.av == 13) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
            return;
        }
        if (hwVar.av == 12 || hwVar.av == 11) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
            return;
        }
        if (hwVar.av == 10 || hwVar.av == 9) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
            return;
        }
        if (hwVar.av % 5 == 0) {
            abm.a(hwVar.cL + f[hwVar.D], hwVar.cM + g[hwVar.D], 16);
        }
        if (hwVar.av % 7 == 0) {
            abm.b(((hwVar.cL + f[hwVar.D]) + 30) - hwVar.av, hwVar.cM + g[hwVar.D], 17);
            abm.b(((hwVar.cL + f[hwVar.D]) - 30) + hwVar.av, hwVar.cM + g[hwVar.D], 17);
            abm.b(hwVar.cL + f[hwVar.D], ((hwVar.cM + g[hwVar.D]) + 30) - hwVar.av, 17);
            abm.b(hwVar.cL + f[hwVar.D], ((hwVar.cM + g[hwVar.D]) - 30) + hwVar.av, 17);
        }
        hwVar.O = (byte) 4;
        hwVar.ay = (short) 4;
    }

    public static void c(hw hwVar) {
        if (hwVar.av == 16) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
            return;
        }
        if (hwVar.av >= 14 && hwVar.av < 16) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
            return;
        }
        if (hwVar.av == 13 || hwVar.av == 12) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
            return;
        }
        if (hwVar.av == 11 || hwVar.av == 10) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
            return;
        }
        if (hwVar.av < 4) {
            abm.a(hwVar.cL + j[hwVar.av], (hwVar.cM - 10) + k[hwVar.av], 15);
        } else if (hwVar.av < 8) {
            abm.b(hwVar.cL + j[hwVar.av], (hwVar.cM - 10) + k[hwVar.av], 15);
        }
        hwVar.O = (byte) 4;
        hwVar.ay = (short) 4;
    }

    public static void d(hw hwVar) {
        if (hwVar.av == 8) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
            return;
        }
        if (hwVar.av >= 6 && hwVar.av < 8) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
            return;
        }
        if (hwVar.av == 5 || hwVar.av == 4) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
        } else if (hwVar.av == 3 || hwVar.av == 2) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
        } else {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
    }

    public static void e(hw hwVar) {
        if (hwVar.av == 8) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
            return;
        }
        if (hwVar.av == 7 || hwVar.av == 6) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
            return;
        }
        if (hwVar.av == 5 || hwVar.av == 4) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
        } else if (hwVar.av == 3 || hwVar.av == 2) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
        } else {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
    }
}
