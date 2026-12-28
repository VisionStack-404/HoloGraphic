class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Calculate existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        int count = 0;
        int coveredUntil = -1;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            // Existing or additional bulb already covers this position
            if (active > 0 || i <= coveredUntil) {
                continue;
            }

            // Place additional bulb as far right as possible
            int pos = Math.min(n - 1, i + 1);

            count++;

            // This bulb covers [pos-1, pos+1]
            coveredUntil = pos + 1;
        }

        return count;
    }
}