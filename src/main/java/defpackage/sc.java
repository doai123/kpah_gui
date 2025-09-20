package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:sc.class */
public final class sc extends hw {
    public static gd[][] a;
    public boolean b;
    public boolean c;
    public boolean d;
    private boolean dl;
    private boolean dm;
    public byte e;
    public static Vector f = new Vector();
    public static Vector g = new Vector();
    public static Vector h = new Vector();
    public static Vector i = new Vector();
    public static ub[] l;
    public static short[] m;
    public short o;
    public short p;
    public short q;
    public short[] s;
    public short Y;
    public int cB;
    public int cC;
    public Vector j = new Vector();
    public Vector k = new Vector();
    public boolean n = false;
    public int r = 0;
    public String cD = "";
    public boolean cE = false;

    public final void Q() {
        if (a != null) {
            return;
        }
        a = new gd[2][5];
        for (int i2 = 0; i2 < 5; i2++) {
            a[0][i2] = new gd();
            a[1][i2] = new gd();
        }
        if (hw.aT[1] > 0) {
            a[0][0].a(1, false);
        }
        if (hw.aT[2] > 0) {
            a[0][1].a(2, false);
        }
        a[0][2].a(0, false);
        a[0][3].a(1);
        a[0][4].a(4);
        a[1][3].a(1);
        a[1][4].a(4);
        byte[] bArrA = aai.a("nqshQuickSlot");
        if (bArrA != null) {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrA));
            try {
                if (dataInputStream.readUTF().equals(acv.s.t.an)) {
                    for (int i3 = 0; i3 < a.length; i3++) {
                        for (int i4 = 0; i4 < a[i3].length; i4++) {
                            gd gdVar = a[i3][i4];
                            gdVar.a = dataInputStream.readUnsignedByte();
                            byte b = dataInputStream.readByte();
                            gdVar.b = dataInputStream.readBoolean();
                            if (gdVar.a == 2) {
                                gdVar.a(b);
                            } else {
                                gdVar.a(b, gdVar.b);
                            }
                            abj.Y = dataInputStream.readByte();
                        }
                    }
                    dataInputStream.close();
                }
            } catch (IOException unused) {
            }
        }
    }

    public final String R() {
        return new StringBuffer(String.valueOf(this.aS / 10)).append(".").append(this.aS % 10).append("%").toString();
    }

    public static void a(xz xzVar) {
        for (int i2 = 0; i2 < hw.bx.size(); i2++) {
            if (((xz) hw.bx.elementAt(i2)).b.equals(xzVar.b)) {
                return;
            }
        }
        hw.bx.addElement(xzVar);
    }

    public static String b(short s) {
        for (int i2 = 0; i2 < hw.bx.size(); i2++) {
            if (((xz) hw.bx.elementAt(i2)).a == s) {
                String str = ((xz) hw.bx.elementAt(i2)).b;
                hw.bx.removeElementAt(i2);
                return str;
            }
        }
        return "";
    }

    @Override // defpackage.hw, defpackage.ap, defpackage.vh
    public final void b() throws NumberFormatException, IOException {
        super.b();
        if (!this.S && this.s != null) {
            if (yg.d(this.cL - this.aw) <= 3 && yg.d(this.cM - this.ax) <= 3) {
                int length = (this.s.length - 1) - this.r;
                while (true) {
                    if (length < 0) {
                        break;
                    }
                    if (this.s[length] > 0) {
                        byte b = (byte) (abj.aW + (this.s[length] >> 8));
                        byte b2 = (byte) (abj.aX + (this.s[length] & 255));
                        if (abj.aa != 2 && ((this.D == 1 || ls.m) && acv.s.b((b << 4) + this.I, (b2 << 4) + this.I, this.D))) {
                            this.s = null;
                            this.r = 0;
                        } else if (acv.s.a((b << 4) + this.I, (b2 << 4) + this.I)) {
                            this.s = null;
                        } else {
                            b((short) ((b << 4) + this.I), (short) ((b2 << 4) + this.I));
                            acv.s.b((short) ((b << 4) + this.I), (short) ((b2 << 4) + this.I));
                            this.s[length] = -1;
                            this.r++;
                        }
                    } else {
                        if (length == 0) {
                            this.s = null;
                            this.r = 0;
                            break;
                        }
                        length--;
                    }
                }
            }
            this.dl = false;
        }
        if (!this.cE && System.currentTimeMillis() - abj.ay >= 0) {
            abj.ay = System.currentTimeMillis() + abj.ax;
            this.cE = true;
            go.a().h(this.cL, this.cM);
        }
        if (!acv.a.hasPointerEvents() || abj.aa == 2) {
            return;
        }
        if (this.dm && !this.dl && this.cW == 1) {
            short s = 0;
            short s2 = 0;
            if (this.D == 2) {
                s = -32;
            } else if (this.D == 3) {
                s = 32;
            }
            if (this.D == 0) {
                s2 = 32;
            } else if (this.D == 1) {
                s2 = -32;
            }
            if ((Math.abs(this.cL - this.p) >= 16 || Math.abs(this.cM - this.q) >= 16) && acv.s.b(this.cL + s, this.cM + s2, this.D)) {
                this.s = null;
                this.dl = true;
                return;
            }
        }
        if (this.cW == 1) {
            this.dm = true;
        } else {
            this.dm = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String[] i(int i2) {
        String[] strArr = null;
        if (hw.aT[i2] != -1) {
            if (hw.aT[i2] != 0) {
                if (nu.e().m()) {
                    byte[] bArr = {new byte[]{1, 5}, new byte[]{1, 2}, new byte[]{3, 4, 5, 6}, new byte[]{0, 1}, new byte[]{0, 3}};
                    String string = new StringBuffer("MP mất: ").append(qz.b(i2, hw.aT[i2])).toString();
                    switch (this.aP) {
                        case 0:
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    String[] strArr2 = new String[6];
                                    strArr = strArr2;
                                    strArr2[0] = "Gây tác hại lại 1 phần";
                                    strArr[1] = "sức công cho đối thủ";
                                    strArr[2] = new StringBuffer("Thời gian: ").append((int) qz.g[bArr[this.aP][i2 - 4] ? 1 : 0][hw.aT[i2]]).append("s").toString();
                                    strArr[3] = new StringBuffer("Tỷ lệ: ").append((int) qz.f[this.aP][i2][hw.aT[i2]]).append("%").toString();
                                    strArr[4] = string;
                                    strArr[5] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                                    break;
                                }
                            } else {
                                String[] strArr3 = new String[4];
                                strArr = strArr3;
                                strArr3[0] = "Đánh xuyên giáp";
                                strArr[1] = new StringBuffer("Tỷ lệ thành công: ").append((int) qz.f[this.aP][i2][hw.aT[i2]]).append("%").toString();
                                strArr[2] = string;
                                strArr[3] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                                break;
                            }
                            break;
                        case 1:
                            if (i2 != 5) {
                                if (i2 == 4) {
                                    String[] strArr4 = new String[4];
                                    strArr = strArr4;
                                    strArr4[0] = new StringBuffer("Phòng thủ tăng: ").append(qz.a(i2, hw.aT[i2])).append("%").toString();
                                    strArr[1] = new StringBuffer("Thời gian: ").append((int) qz.g[bArr[this.aP][i2 - 4] ? 1 : 0][hw.aT[i2]]).append("s").toString();
                                    strArr[2] = string;
                                    strArr[3] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                                    break;
                                }
                            } else {
                                String[] strArr5 = new String[4];
                                strArr = strArr5;
                                strArr5[0] = "Tăng sức tấn công";
                                strArr[1] = "của bản thân";
                                strArr[2] = new StringBuffer("Tỷ lệ tăng: ").append(qz.a(i2, hw.aT[i2])).append("%").toString();
                                strArr[3] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                                break;
                            }
                            break;
                        case 2:
                            if (i2 != 5) {
                                if (i2 != 4) {
                                    if (i2 != 6) {
                                        if (i2 == 7) {
                                            String[] strArr6 = new String[7];
                                            strArr = strArr6;
                                            strArr6[0] = "Khiên MP";
                                            strArr[1] = "Chuyển 1 lượng hao tổn";
                                            strArr[2] = "HP sang MP";
                                            strArr[3] = new StringBuffer("Tỷ lệ chuyển: ").append(qz.a(i2, hw.aT[i2])).append("%").toString();
                                            strArr[4] = new StringBuffer("Thời gian: ").append((int) qz.g[bArr[this.aP][i2 - 4] ? 1 : 0][hw.aT[i2]]).append("s").toString();
                                            strArr[5] = string;
                                            strArr[6] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                                            break;
                                        }
                                    } else {
                                        String[] strArr7 = new String[4];
                                        strArr = strArr7;
                                        strArr7[0] = "Hồi sinh";
                                        strArr[1] = new StringBuffer("HP hồi phục: ").append(qz.a(i2, hw.aT[i2])).append("%").toString();
                                        strArr[2] = string;
                                        strArr[3] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                                        break;
                                    }
                                } else {
                                    String[] strArr8 = new String[4];
                                    strArr = strArr8;
                                    strArr8[0] = new StringBuffer("MP + HP tăng: ").append(qz.a(i2, hw.aT[i2])).append(" %").toString();
                                    strArr[1] = new StringBuffer("Thời gian: ").append((int) qz.g[bArr[this.aP][i2 - 4] ? 1 : 0][hw.aT[i2]]).append("s").toString();
                                    strArr[2] = string;
                                    strArr[3] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                                    break;
                                }
                            } else {
                                String[] strArr9 = new String[4];
                                strArr = strArr9;
                                strArr9[0] = "Tăng tinh thần";
                                strArr[1] = "của bản thân";
                                strArr[2] = new StringBuffer("Tỷ lệ tăng: ").append(qz.a(i2, hw.aT[i2])).append("%").toString();
                                strArr[3] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                                break;
                            }
                            break;
                        case 3:
                            if (i2 != 5) {
                                if (i2 == 4) {
                                    String[] strArr10 = new String[6];
                                    strArr = strArr10;
                                    strArr10[0] = "Gây choáng cho";
                                    strArr[1] = "đối phương";
                                    strArr[2] = "Thời gian: 5s";
                                    strArr[3] = new StringBuffer("Tỷ lệ gây choáng: ").append(qz.a(i2, hw.aT[i2])).append("%").toString();
                                    strArr[4] = string;
                                    strArr[5] = n(i2);
                                    break;
                                }
                            } else {
                                String[] strArr11 = new String[4];
                                strArr = strArr11;
                                strArr11[0] = "Tăng sức phòng thủ";
                                strArr[1] = "của bản thân";
                                strArr[2] = new StringBuffer("Tỷ lệ tăng: ").append(qz.a(i2, hw.aT[i2])).append("%").toString();
                                strArr[3] = n(i2);
                                break;
                            }
                            break;
                        case 4:
                            if (i2 != 5) {
                                if (i2 == 4) {
                                    String[] strArr12 = new String[5];
                                    strArr = strArr12;
                                    strArr12[0] = "Tẩm độc vào tên: ";
                                    strArr[1] = new StringBuffer("Độc tính: ").append(qz.a(i2, hw.aT[i2])).toString();
                                    strArr[2] = new StringBuffer("Thời gian: ").append(qz.a(i2, hw.aT[i2])).append("s").toString();
                                    strArr[3] = string;
                                    strArr[4] = n(i2);
                                    break;
                                }
                            } else {
                                String[] strArr13 = new String[3];
                                strArr = strArr13;
                                strArr13[0] = "Tăng độc tính sử dụng";
                                strArr[1] = new StringBuffer("Tỷ lệ tăng: ").append(qz.a(i2, hw.aT[i2])).append("%").toString();
                                strArr[2] = n(i2);
                                break;
                            }
                            break;
                    }
                } else {
                    String[] strArr14 = new String[5];
                    strArr = strArr14;
                    strArr14[0] = new StringBuffer("Thời gian đánh: ").append(qz.a((byte) i2, (int) hw.aT[i2])).append(" ms").toString();
                    strArr[1] = new StringBuffer(String.valueOf(qz.a[this.aP][i2])).append(qz.a(i2, hw.aT[i2])).append("%").toString();
                    strArr[2] = new StringBuffer("Phạm vi: ").append(qz.a((byte) i2)).toString();
                    strArr[3] = new StringBuffer("MP mất: ").append(qz.b(i2, hw.aT[i2])).toString();
                    strArr[4] = hw.aT[i2] < 9 ? new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString() : "";
                }
            } else {
                String[] strArr15 = new String[2];
                strArr = strArr15;
                strArr15[0] = "Chưa học kỹ năng này";
                strArr[1] = n(i2);
            }
        } else {
            String[] strArr16 = new String[2];
            strArr = strArr16;
            strArr16[0] = "Chưa học kỹ năng này";
            strArr[1] = new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][1]).toString();
        }
        return strArr;
    }

    private static String n(int i2) {
        return new StringBuffer("Lv yêu cầu: ").append((int) qz.b[i2][hw.aT[i2]]).toString();
    }

    public final boolean c(int i2, int i3) {
        short s = this.cL;
        if (i2 != 0) {
            if (!ls.a(this.cL + i2, this.cM - 16, 2) && !ls.a(this.cL, this.cM - 16, 2)) {
                b(s, (short) (this.cM - 16));
                return true;
            }
            if (ls.a(this.cL + i2, this.cM + 16, 2) || ls.a(this.cL, this.cM + 16, 2)) {
                return false;
            }
            b(s, (short) (this.cM + 16));
            return true;
        }
        if (i3 == 0) {
            return false;
        }
        if (!ls.a(this.cL - 16, this.cM + i3, 2) && !ls.a(this.cL - 16, this.cM, 2)) {
            b((short) (this.cL - 16), this.cM);
            return true;
        }
        if (ls.a(this.cL + 16, this.cM + i3, 2) || ls.a(this.cL + 16, this.cM, 2)) {
            return false;
        }
        b((short) (this.cL + 16), this.cM);
        return true;
    }
}
