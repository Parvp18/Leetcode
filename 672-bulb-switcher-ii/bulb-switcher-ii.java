import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<Integer> current = new HashSet<>();
        current.add((1 << n) - 1);

        for (int p = 0; p < presses; p++) {
            Set<Integer> next = new HashSet<>();

            for (int state : current) {
                next.add(state ^ ((1 << n) - 1));

                int even = 0, odd = 0, third = 0;

                for (int i = 0; i < n; i++) {
                    int bit = 1 << i;

                    if ((i + 1) % 2 == 0) even |= bit;
                    else odd |= bit;

                    if (i % 3 == 0) third |= bit;
                }

                next.add(state ^ even);
                next.add(state ^ odd);
                next.add(state ^ third);
            }

            current = next;
        }

        return current.size();
    }
}