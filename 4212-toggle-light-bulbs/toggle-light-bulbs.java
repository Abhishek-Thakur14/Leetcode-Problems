class Solution {
    /**
     * Toggles light bulbs based on the given list of bulb indices.
     * Each time a bulb's index appears, its state is flipped (on/off).
     * Returns the indices of all bulbs that end up in the "on" state.
     *
     * @param bulbs the list of bulb indices to toggle
     * @return a list of indices whose bulbs are switched on
     */
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // state[i] represents the on/off status of bulb i (0 = off, 1 = on).
        // Index range is fixed to [0, 100], hence size 101.
        int[] state = new int[101];

        // Flip the state for every occurrence of a bulb index.
        // XOR with 1 toggles between 0 and 1.
        for (int index : bulbs) {
            state[index] ^= 1;
        }

        // Collect all bulb indices that are currently switched on.
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < state.length; ++i) {
            if (state[i] == 1) {
                result.add(i);
            }
        }

        return result;
    }
}
