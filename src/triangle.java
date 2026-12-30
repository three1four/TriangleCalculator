class Triangle {
    final double rad2Deg = 180 / Math.PI;
    final double deg2Rad = Math.PI / 180;
    private static final double EPS = 1e-10;
    public double aA, aB, aC, sA, sB, sC, area;
    public double aA2=0, aB2=0, aC2=0, sA2=0, sB2=0, sC2=0, area2;

    public Triangle(double A, double B, double C, double a, double b, double c) {
        this.aA = A;
        this.aB = B;
        this.aC = C;
        this.sA = a;
        this.sB = b;
        this.sC = c;
    }
    public String start() {
        int numAngles = 0;
        int numSides = 0;
        for (double angle : new double[]{aA, aB, aC}) {
            if (!Double.isFinite(angle) || angle < 0 || angle >= 180) {
                return "Not a triangle";
            }
            if (angle > 0) numAngles++;
        }
        for (double side : new double[]{sA, sB, sC}) {
            if (!Double.isFinite(side) || side < 0) return "Invalid side length";
            if (side > 0) numSides++;
        }

        if (numSides == 0) return "Need at least one side";
        if (numAngles + numSides < 3) return "Not enough information";

        if (numAngles >= 2) { // ASA or AAS
            if (aA == 0) aA = 180 - aB - aC;
            if (aB == 0) aB = 180 - aA - aC;
            if (aC == 0) aC = 180 - aA - aB;
            if (Math.min(aA, Math.min(aB, aC)) <= 0 ||
                    Math.abs(aA + aB + aC - 180) > EPS) return "Not a triangle";
            lawSin();
        } else if (numSides == 3) { // SSS
            if (sA + sB <= sC || sA + sC <= sB || sB + sC <= sA) {
                return "Not a triangle";
            }
            lawCos();
        } else if (!ambiCase()) { // SSA or SAS
            return "No solution";
        }

        area = findArea(sA, sB, sC);
        String first = describe(aA, aB, aC, sA, sB, sC, area);
        if (aA2 == 0) return first;

        area2 = findArea(sA2, sB2, sC2);
        return "Triangle 1\n" + first + "\nTriangle 2\n"
                + describe(aA2, aB2, aC2, sA2, sB2, sC2, area2);
    }

    private void lawCos() {
        aA = findCosAngle(sA, sB, sC);
        aB = findCosAngle(sB, sA, sC);
        aC = findCosAngle(sC, sB, sA);
        findArea(sA, sB, sC);

    }
    private void lawSin() {
        if (sA != 0) {
            sB = findSinSide(sA, aB, aA);
            sC = findSinSide(sA, aC, aA);
        } else if (sC != 0) {
            sA = findSinSide(sC, aA, aC);
            sB = findSinSide(sC, aB, aC);
        } else if (sB != 0) {
            sA = findSinSide(sB, aA, aB);
            sC = findSinSide(sB, aC, aB);
        }
    }
    private boolean ambiCase() {
        double[] angles = {aA, aB, aC};
        double[] sides = {sA, sB, sC};
        int known = aA != 0 ? 0 : (aB != 0 ? 1 : 2);
        int other = (known + 1) % 3;
        int missing = (known + 2) % 3;

        if (sides[known] == 0) { // SAS: the angle is between the two sides.
            sides[known] = findCosSide(sides[other], sides[missing], angles[known]);
            sA = sides[0];
            sB = sides[1];
            sC = sides[2];
            lawCos();
            return true;
        }

        // SSA: put the second supplied side at index "other".
        if (sides[other] == 0) {
            other = missing;
            missing = (known + 1) % 3;
        }

        double ratio = sides[other] * sin(deg2Rad * (angles[known] ))
                / sides[known];
        if (ratio > 1 + 1e-14) return false;
        // A right angle has no distinct supplementary solution.
        if (Math.abs(1 - ratio) < 1e-14) ratio = 1;

        angles[other] = rad2Deg * (asin((ratio)));
        angles[missing] = 180 - angles[known] - angles[other];
        if (angles[missing] <= EPS) return false;
        sides[missing] = findSinSide(sides[known], angles[missing], angles[known]);
        aA = angles[0];
        aB = angles[1];
        aC = angles[2];
        sA = sides[0];
        sB = sides[1];
        sC = sides[2];

        // sin(x) == sin(180 - x). Keep the second triangle only if it fits.
        double supplement = 180 - angles[other];
        double remaining = 180 - angles[known] - supplement;
        if (angles[other] < 90 && remaining > EPS) {
            angles[other] = supplement;
            angles[missing] = remaining;
            sides[missing] = findSinSide(sides[known], remaining, angles[known]);
            aA2 = angles[0];
            aB2 = angles[1];
            aC2 = angles[2];
            sA2 = sides[0];
            sB2 = sides[1];
            sC2 = sides[2];
        }
        return true;
    }
    private double findCosSide(double b, double c, double A) {
        return Math.sqrt(b * b + c * c - 2 * b * c * Math.cos(deg2Rad * (A)));
    }
    private double findCosAngle(double s1, double s2, double s3) {
        return round(rad2Deg * (Math.acos((square(s1) - square(s2) - square(s3)) / (-2 * s2 * s3))) ) ;
    }
    private double findSinSide(double s1, double a1, double a2) {
        return round(((s1 * (rad2Deg * sin(deg2Rad * a1))) / (rad2Deg * sin(deg2Rad * a2))) ) ;

    }
    private double findArea(double a, double b, double c) {
        double s = 0.5 * (a + b + c);
        return round(Math.sqrt(s * (s - a) * (s - b) * (s - c)));
    }
    private double square(double x) {return x * x;}

    private double round(double x) {
        return Math.round(x * 100d)/100d;

    }
    private double asin(double x) {return Math.asin(x);}
    private double sin(double x) {return Math.sin(x);}

    // Round only for display, keeping both results within the text area.
    private String describe(double A, double B, double C, double a, double b, double c, double area) {
        return String.format(java.util.Locale.US,
                """
                        Angle A: %.2f
                        Angle B: %.2f
                        Angle C: %.2f
                        Side A: %.2f
                        Side B: %.2f
                        Side C: %.2f
                        Area: %.2f""",
                A, B, C, a, b, c, area);
    }
}
