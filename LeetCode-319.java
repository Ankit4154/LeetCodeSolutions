// 319. Bulb Switcher
// https://leetcode.com/problems/bulb-switcher
class Solution {
    public int bulbSwitch(int n) {
// 1 [on, on, on, on, on, on, on, on, on]
// [on, off, on, off, on, off, on, off, on]
// [on, off, off, off, on, on, on, off, off]
// [on, off, off, on, on, on, on, on, off]
// [on, off, off, on, off, on, on, on, off]
// [on, off, off, on, off, off, on, on, off]
// [on, off, off, on, off, off, off, on, off]
// [on, off, off, on, off, off, off, off, off]
// 9 [on, off, off, on, off, off, off, off, on] 
		return (int)Math.sqrt(n);
    }
}