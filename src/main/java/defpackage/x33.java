package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:x33.class */
public final class x33 extends Thread implements gj {
    public static int d;
    public static String[] b = {"OFF", "ON"};
    public static boolean e;

    public static String b() {
        return new StringBuffer("Khóa 20% : ").append(b[d]).toString();
    }

    @Override // defpackage.gj
    public final void a() {
        int i = d + 1;
        d = i;
        if (i >= b.length) {
            d = 0;
        }
        acv.u.c = 3;
        if (d == 1) {
            start();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        while (d != 0 && d < b.length) {
            switch (d) {
                case 1:
                    if (abbb.zz == 3) {
                        hr.s = abbb.k;
                        hr.r = abbb.q;
                        go.a().a(hr.r.i, (int) abbb.zz, (int) hr.s.a, hr.s.d ? 1 : 0);
                        yb.a(200L);
                        abbb.h = abbb.q.B;
                        String string = "";
                        int n = hr.r.H.size();
                        for (int i2 = 5; i2 < n; i2++) {
                            zu object = (zu) hr.r.H.elementAt(i2);
                            String string3 = new StringBuffer(String.valueOf(String.valueOf(String.valueOf(object.a(hr.r.D))))).append(object.b()).append(object.a() ? "%" : "").toString();
                            String string2 = new StringBuffer(String.valueOf(String.valueOf(String.valueOf(string)))).append(ql.a(string3, String.valueOf((int) object.a(false)))).toString();
                            string = string2;
                            if (string2.indexOf("Tăng công: 20%") != -1 || string.indexOf("Tăng thủ ma: 20%") != -1 || string.indexOf("Tăng thủ vật: 20%") != -1 || string.indexOf("Tăng công: 21%") != -1 || string.indexOf("Tăng thủ ma: 21%") != -1 || string.indexOf("Tăng thủ vật: 21%") != -1) {
                                abbb.n = string;
                                d = 0;
                                abj.a("Ra rồi kia.........");
                            }
                        }
                    }
                    if (abbb.zz == 2) {
                        hr.s = abbb.k;
                        hr.r = abbb.q;
                        go.a().a(hr.r.i, (int) abbb.zz, (int) hr.s.a, hr.s.d ? 1 : 0);
                        yb.a(200L);
                        abbb.h = abbb.q.B;
                        String string4 = "";
                        int n2 = hr.r.H.size();
                        for (int i22 = 0; i22 < n2; i22++) {
                            zu object2 = (zu) hr.r.H.elementAt(i22);
                            String string32 = new StringBuffer(String.valueOf(String.valueOf(String.valueOf(object2.a(hr.r.D))))).append(object2.b()).append(object2.a() ? "%" : "").toString();
                            String string5 = new StringBuffer(String.valueOf(String.valueOf(String.valueOf(string4)))).append(ql.a(string32, String.valueOf((int) object2.a(false)))).toString();
                            string4 = string5;
                            if (string5.indexOf("Tăng công: 20%") != -1 || string4.indexOf("Tăng thủ ma: 20%") != -1 || string4.indexOf("Tăng thủ vật: 20%") != -1 || string4.indexOf("Tăng công: 21%") != -1 || string4.indexOf("Tăng thủ ma: 21%") != -1 || string4.indexOf("Tăng thủ vật: 21%") != -1) {
                                abbb.n = string4;
                                d = 0;
                                abj.a("Ra rồi kia.........");
                            }
                        }
                    }
                    hr hr = new hr();
                    hr.a(abbb.zz, true);
                    try {
                        Thread.sleep(100L);
                        break;
                    } catch (Exception e2) {
                        break;
                    }
                    break;
            }
        }
    }

    public static void cinitclone() {
        d = 0;
        b = new String[]{"OFF", "ON"};
    }

    public static void clears() {
        d = 0;
        b = null;
        e = false;
    }
}
