package defpackage;

import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:az.class */
public final class az extends af {
    private byte cB;
    private byte cC;
    private int cD;
    private int cE;
    private int dl;
    private int dm;
    private int dn;

    /* renamed from: do, reason: not valid java name */
    private int f0do;
    private int dp;
    private int dq;
    private int dr;
    private int ds;
    private int dt;
    private int du;
    private int dv;
    private int dx;
    private int dy;
    private short dz;
    private short dA;
    private short dB;
    private byte dC;
    private byte dD;
    private vh dG;
    private boolean dH;
    private byte dK;
    public static Hashtable Y = new Hashtable();
    private int dL;
    private int dM;
    private int dN;
    private int[] dO;
    private int[] dP;
    private int dw = 6;
    private Vector dE = new Vector();
    private Vector dF = new Vector();
    private byte dI = 0;
    private byte dJ = 0;
    private int dQ = 0;

    static {
        byte[] bArr = {2, 1, 0, 2, 0, 1};
    }

    public az(vh vhVar, int i) {
        this.dy = i;
        this.dG = vhVar;
        this.ds = vhVar.cL;
        this.dt = vhVar.cM;
        this.cL = vhVar.cL;
        this.cM = vhVar.cM;
        this.cD = vhVar.cL;
        this.cE = vhVar.cM;
        this.du = 48;
        ((af) this).b = (short) 0;
        this.dx = 4;
        this.I = (short) (vhVar.p() - 1);
        this.cW = (byte) 0;
        this.cB = (byte) 0;
        this.dD = (byte) 0;
        this.dz = (short) 30;
        this.dp = yi.a(200, 250);
        this.cG = (byte) 12;
        this.cH = vhVar.cH;
    }

    @Override // defpackage.af, defpackage.hw, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        try {
            bk bkVar = (bk) Y.get(new StringBuffer().append(this.dy).toString());
            if (bkVar == null || bkVar == null) {
                return;
            }
            byte b = this.dD;
            if (this.cW == 2 && this.dH) {
                b = 3;
            }
            byte[] bArrA = bkVar.a(bkVar.a(this.dK, b, this.dI));
            Q();
            graphics.drawImage(abj.V, this.cL + bArrA[0], this.cM + bArrA[1], 0);
            if (this.cO == 0 || this.cN == 0) {
                this.cO = bkVar.a();
                this.cN = bkVar.b();
            }
            dh dhVarA = ko.a((short) (this.dy + 8700));
            if (dhVarA == null || dhVarA.a == null) {
                return;
            }
            bkVar.a(graphics, bkVar.a(this.dK, b, this.dI), this.cL, this.cM, this.dJ, dhVarA.a, this.dA);
        } catch (Exception unused) {
        }
    }

    private boolean Q() {
        bk bkVar = (bk) Y.get(new StringBuffer().append(this.dy).toString());
        return bkVar != null && bkVar.a <= -5;
    }

    private void c(int i, int i2) {
        this.dI = (byte) (this.cM > i2 ? 1 : 0);
        this.dJ = (byte) (this.cL - i > 0 ? 0 : 2);
        this.dJ = (byte) 0;
        if (((af) this).b == 3) {
            this.dJ = (byte) 2;
            return;
        }
        if (((af) this).b != 2) {
            if (((af) this).b == 0) {
                this.dI = (byte) 0;
            } else if (((af) this).b == 1) {
                this.dI = (byte) 1;
            }
        }
    }

    private void R() {
        int iAbs = Math.abs(this.cL - this.dL);
        int iAbs2 = Math.abs(this.cM - this.dM);
        if (iAbs <= this.I) {
            this.cL = (short) this.dL;
        }
        if (iAbs2 < this.I) {
            this.cM = (short) this.dM;
        }
        if (this.cL < this.dL) {
            this.cL = (short) (this.cL + this.I);
            ((af) this).b = (short) 3;
        } else if (this.cL > this.dL) {
            this.cL = (short) (this.cL - this.I);
            ((af) this).b = (short) 2;
        } else if (this.cM > this.dM) {
            this.cM = (short) (this.cM - this.I);
            ((af) this).b = (short) 1;
        } else if (this.cM < this.dM) {
            ((af) this).b = (short) 0;
            this.cM = (short) (this.cM + this.I);
        }
        this.dI = (byte) (this.dr > 0 ? 1 : 0);
        this.dJ = (byte) (this.dq > 0 ? 0 : 2);
        this.dJ = (byte) 0;
        if (((af) this).b == 3) {
            this.dJ = (byte) 2;
        } else if (((af) this).b != 2) {
            if (((af) this).b == 0) {
                this.dI = (byte) 0;
            } else if (((af) this).b == 1) {
                this.dI = (byte) 1;
            }
        }
        if (this.cW != 3) {
            if (this.dG.q() == 1 || this.dG.q() == 0) {
                this.dv += this.dw;
                if (this.dw > 0) {
                    ((af) this).b = (short) 3;
                }
                if (this.dw < 0) {
                    ((af) this).b = (short) 2;
                }
                if ((this.dv + this.dw < 48 || this.dw <= 0) && (this.dv + this.dw >= -48 || this.dw >= 0)) {
                    return;
                }
                this.dw = -this.dw;
            }
        }
    }

    @Override // defpackage.vh
    public final void a(Vector vector, byte b, short s, int[] iArr, int[] iArr2) {
        this.cW = (byte) 2;
        this.dF = vector;
        this.dB = s;
        this.dO = iArr;
        this.dP = iArr2;
    }

    @Override // defpackage.af, defpackage.hw, defpackage.ap, defpackage.vh
    public final void b() {
        try {
            if (this.dG == null || (this.dG != null && this.dG.cF)) {
                this.cF = true;
            }
            switch (this.cW) {
                case 0:
                    this.dx = 1;
                    if (this.cB == 1) {
                        if (this.f0do > this.dp || yi.n(16) == 0 || yg.b(this.cL + this.dq, this.cM + this.dr, this.ds, this.dt) >= this.du) {
                            this.f0do = 0;
                            this.cB = (byte) 0;
                            this.dD = (byte) 0;
                            this.dq = 0;
                            this.dr = 0;
                        }
                    } else if (this.cB == 0) {
                        this.dq = 0;
                        this.dr = 0;
                        if (this.f0do > this.dp / 2 || yi.n(12) == 0) {
                            this.f0do = 0;
                            this.cB = (byte) 1;
                            this.dD = (byte) 2;
                            ((af) this).b = (short) yi.n(4);
                            int i = this.dx;
                            int iO = yi.o(3);
                            if (yg.d(iO) > 1) {
                                i--;
                            }
                            switch (((af) this).b) {
                                case 0:
                                    this.dr = i;
                                    this.dq = iO;
                                    break;
                                case 1:
                                    this.dr = -i;
                                    this.dq = iO;
                                    break;
                                case 2:
                                    this.dr = iO;
                                    this.dq = -i;
                                    break;
                                case 3:
                                    this.dr = iO;
                                    this.dq = i;
                                    break;
                            }
                            if (this.dq == 0 && yi.n(3) == 0) {
                                this.f0do = 0;
                                this.cW = (byte) 0;
                                this.dq = 0;
                                this.dr = 0;
                                this.dD = (byte) 0;
                            }
                            if (this.dq > 0) {
                                ((af) this).b = (short) 3;
                            } else {
                                ((af) this).b = (short) 2;
                            }
                            this.dI = (byte) (this.dr > 0 ? 1 : 0);
                            this.dJ = (byte) (this.dq > 0 ? 0 : 2);
                            this.dJ = (byte) 0;
                            if (((af) this).b == 3) {
                                this.dJ = (byte) 2;
                            } else if (((af) this).b != 2) {
                                if (((af) this).b == 0) {
                                    this.dI = (byte) 0;
                                } else if (((af) this).b == 1) {
                                    this.dI = (byte) 1;
                                }
                            }
                            this.dD = (byte) 2;
                        }
                    }
                    if (this.dG != null) {
                        if (this.dG.o() == 1 && yg.b(this.cL, this.cM, this.dl, this.dn) > 40) {
                            this.cW = (byte) 1;
                        }
                        if (this.dG.o() == 0 && yg.b(this.cL, this.cM, this.dl, this.dn) > (this.du << 1)) {
                            this.cW = (byte) 3;
                            break;
                        }
                    } else {
                        int iB = yg.b(this.cL, this.cM, acv.s.t.cL, acv.s.t.cM);
                        if (iB < 80 && iB > 40 && yi.n(6) == 0) {
                            this.cW = (byte) 6;
                        }
                    }
                    break;
                case 1:
                    this.dD = (byte) 2;
                    this.dx = this.dG.p();
                    this.cB = (byte) 1;
                    if (this.dE.size() <= 0) {
                        this.dN++;
                        if (this.dN > 20) {
                            this.cW = (byte) 0;
                        }
                    }
                    if (yg.b(this.cD, this.cE, this.dl, this.dn) > 40) {
                        ec ecVar = new ec(this.dl, this.dn);
                        this.cD = this.dl;
                        this.cE = this.dn;
                        this.dE.addElement(ecVar);
                    } else if (yg.b(this.cL, this.cM, this.ds, this.dt) < 40) {
                        this.dE.removeAllElements();
                        this.cW = (byte) 4;
                    }
                    if (this.dE.size() > 0 && this.dE.elementAt(0) != null) {
                        this.dL = ((ec) this.dE.elementAt(0)).a;
                        this.dM = ((ec) this.dE.elementAt(0)).b;
                        c(this.dL, this.dM);
                        R();
                    }
                    break;
                case 2:
                    if (this.dF != null && this.dF.size() > 0) {
                        vh vhVar = (vh) this.dF.elementAt(0);
                        if (vhVar == null) {
                            this.cW = (byte) 1;
                            break;
                        } else {
                            if (yg.b(this.cL + this.I, this.cM + this.I, vhVar.cL, vhVar.cM) <= this.dz || this.dH || vhVar.L() <= 0) {
                                this.dH = true;
                            } else {
                                this.dL = vhVar.cL;
                                this.dM = vhVar.cM;
                                c(this.dL, this.dM);
                                R();
                                this.dD = (byte) 2;
                                if (this.dA < 40 && Q()) {
                                    this.dA = (short) (this.dA + 1);
                                }
                            }
                            if (this.dH) {
                                if (this.dA < 50 && Q()) {
                                    this.dA = (short) (this.dA + 10);
                                }
                                this.dm++;
                                if (this.dm > 6) {
                                    this.dm = 0;
                                    this.dH = false;
                                    this.cW = (byte) 4;
                                    for (int i2 = 0; i2 < this.dF.size(); i2++) {
                                        vh vhVar2 = (vh) this.dF.elementAt(i2);
                                        if (vhVar2 != null) {
                                            acv.s.a(new StringBuffer(String.valueOf(this.dO[i2])).toString(), 0, vhVar2.cL, vhVar2.cM - 15, 1, -2);
                                            vhVar2.b(this.dP[i2]);
                                            vhVar2.a(this.dB, vhVar2.cL, vhVar2.cM, 0L, false, false, false, 0, (byte) 0, (byte) 0);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    } else {
                        this.dm++;
                        this.dH = true;
                        if (this.dm > 6) {
                            this.dm = 0;
                            this.dH = false;
                            this.cW = (byte) 4;
                        }
                    }
                    break;
                case 3:
                    this.dx = this.dG.p();
                    this.dL = this.dG.cL;
                    this.dM = this.dG.cM;
                    c(this.dL, this.dM);
                    R();
                    if (yg.b(this.cL, this.cM, this.ds, this.dt) < 40 && this.dG.o() != 2) {
                        this.cW = (byte) 0;
                    }
                    this.dD = (byte) 2;
                    break;
                case 4:
                    this.dD = (byte) 0;
                    this.dq = 0;
                    this.dr = 0;
                    this.cB = (byte) 1;
                    if (this.dG == null) {
                        break;
                    } else if (this.dG.o() == 0) {
                        this.dE.removeAllElements();
                        this.cW = (byte) 0;
                        break;
                    } else if (this.dG.o() == 1 && yg.b(this.cL, this.cM, this.ds, this.dt) > 40) {
                        this.dE.removeAllElements();
                        this.cW = (byte) 1;
                    }
                    break;
                case 6:
                    this.dx = 3;
                    this.cW = (byte) 1;
                    this.dL = acv.s.t.cL;
                    this.dM = acv.s.t.cM;
                    R();
                    if (yg.b(this.cL, this.cM, this.dL, this.dM) < 40) {
                        this.cW = (byte) 0;
                        break;
                    }
                    break;
            }
            if (!this.dH && this.dA > 0) {
                this.dA = (short) (this.dA - 3);
                if (this.dA < 0) {
                    this.dA = (short) 0;
                }
            }
            if (acv.l % 2 == 0) {
                this.dC = (byte) ((this.dC + 1) % 3);
            }
            if (this.cW != 2) {
                this.cL = (short) (this.cL + this.dq);
                this.cM = (short) (this.cM + this.dr);
            }
            bk bkVar = (bk) Y.get(new StringBuffer().append(this.dy).toString());
            if (bkVar != null) {
                byte b = this.dD;
                if (this.cW == 2 && this.dH) {
                    b = 3;
                }
                this.dK = (byte) ((this.dK + 1) % bkVar.a(b, this.dI).a.length);
                if (this.dQ == 0) {
                    this.dQ = bkVar.a(3, this.dI).a.length;
                }
            }
            if (this.dG != null) {
                if (yg.b(this.cL, this.cM, this.dL, this.dM) <= 10 && this.dE.size() > 0) {
                    this.dE.removeElementAt(0);
                }
                this.ds = this.dG.cL;
                this.dt = this.dG.cM;
                this.dl = this.dG.cL;
                this.dn = this.dG.cM;
            }
            this.f0do++;
            if (this.cW != this.cC) {
                this.cC = this.cW;
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.af, defpackage.hw, defpackage.vh
    public final void a(short s, short s2) {
    }

    @Override // defpackage.vh
    public final boolean r() {
        return true;
    }
}
