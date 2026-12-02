public class DataCleaner {

    // ---------- Task 1: duplicates ----------
    public boolean rowsEqual(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
                if (!a[i].equals(b[i])) {
                    return false; // Found a mismatch
                }
        }
        return true;
    }

    public String[][] removeDuplicates(String[][] rows) {
        if (rows == null || rows.length == 0) {
            return new String[0][0];
        }
        boolean[] keep = new boolean[rows.length];
        int count = 0;
        for (int i = 0; i < rows.length; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < i; j++) {
                if (rowsEqual(rows[i], rows[j])) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                keep[i] = true;
                count++;
            }
        }

        int rowsIndex = 0;

        for (int i = 0; i < rows.length; i++) {
            if (keep[i]) {
                rows[rowsIndex] = rows[i];
                rowsIndex++;
            }
        }

        return rows;
    }

    // ---------- Task 2: formatting ----------
    public String fixDate(String date) {
        if (date == null) return "";
        date = date.trim();
        if (date.contains("/")) {
            String[] parts = date.split("/");
            if (parts.length == 3) {
                return parts[2] + "-" + parts[1] + "-" + parts[0];
            }
        }
        return date;
    }

    public double parseHeightCm(String height) {
        if (height == null) return -1;
        height = height.trim().toLowerCase();
        try {
            double val = -1;
            if (height.endsWith("cm")) {
                String numStr = height.replace("cm", "").trim();
                val = Double.parseDouble(numStr);
            } else if (height.endsWith("m")) {
                String numStr = height.replace("m", "").trim();
                val = Double.parseDouble(numStr) * 100.0;
            } else if (height.endsWith("ft")) {
                String numStr = height.replace("ft", "").trim();
                val = Double.parseDouble(numStr) * 30.48;
            } else {
                val = Double.parseDouble(height);
            }
            return Math.round(val * 10) / 10.0;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public double parseSteps(String steps) {
        if (steps == null) return -1;
        steps = steps.trim().replace(",", "").replace(" ", "");
        if (steps.isEmpty()) return -1;
        try {
            return Double.parseDouble(steps);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ---------- Task 3: incorrect data ----------
    public String fixLabel(String label) {
        if (label == null) return "";
        label = label.trim().toLowerCase();
        if (label.equals("yes") || label.equals("y") || label.equals("1") || label.equals("true") || label.equals("yse")) {
            label = "yes";
        } else if (label.equals("no") || label.equals("n") || label.equals("0") || label.equals("false")) {
            label = "no";
        }
        return label;
    }

    public double parseAge(String age) {
        if (age == null) return -1;
        age = age.trim();
        if (age.isEmpty()) return -1;
        try {
            double a = Double.parseDouble(age);
            if (a >= 10 && a <= 25) {
                return a;
            }
        } catch (NumberFormatException e) {}
        return -1;
    }

    public double parseSleep(String sleep) {
        if (sleep == null) return -1;
        sleep = sleep.trim();
        if (sleep.isEmpty()) return -1;
        try {
            double s = Double.parseDouble(sleep);
            if (s >= 0 && s <= 24) {
                return s;
            }
        } catch (NumberFormatException e) {}
        return -1;
    }

    // ---------- Helpers ----------
    public void sort(double[] x) {
        boolean swapped = true;
        while (swapped) {
            swapped = false;
            for (int i = 0; i < x.length - 1; i++) {
                if (x[i] > x[i + 1]) {
                    double temp = x[i];
                    x[i] = x[i + 1];
                    x[i + 1] = temp;
                    swapped = true;
                }
            }
        }
    }

    public double medianOfRange(double[] sorted, int start, int end) {
        int length = end - start + 1;
        if (length <= 0) return 0.0;
        int mid = start + length / 2;
        if (length % 2 == 1) {
            return sorted[mid];
        } else {
            return (sorted[mid - 1] + sorted[mid]) / 2.0;
        }
    }

    // ---------- Task 4: outliers ----------
    public void capOutliers(double[] x) {

        //i give up

    }

    // ---------- Task 5: missing data ----------
    public void imputeMedian(double[] x) {
        int count = 0;
        for (double v : x) {
            if (v!=-1) count++;
        }

        double[] valid = new double[count];
        int idx = 0;
        for (double v:x) {
            if (v != -1) {
                valid[idx++] = v;
            }
        }

        sort(valid);
        double median = medianOfRange(valid, 0, valid.length - 1);

        for (int i = 0; i < x.length; i++) {
            if (x[i] == -1) {
                x[i] = median;
            }
        }
    }

    // ---------- Task 6: scaling ----------
    public double[] normalize(double[] x) {
        double min = x[0];
        double max = x[0];
        for (double v : x) {
            if (v < min) min = v;
            if (v > max) max = v;
        }

        double[] normalized = new double[x.length];
        for (int i = 0; i < x.length; i++) {
            if (max == min) {
                normalized[i] = 0.0;
            } else {
                normalized[i] = (x[i] - min) / (max - min);
            }
        }
        return normalized;
        }

    }