// 3947. Maximum Number of Items From Sale II
// https://leetcode.com/problems/maximum-number-of-items-from-sale-ii
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n+1];

        int minPrice = Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            freq[items[i][0]]++;
            minPrice = Math.min(minPrice, items[i][1]);
        }

        // Calculate total divisible item types for each factor
        int[] count = new int[n+1];

        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j+=i){
                count[i] += freq[j];
            }
        }

        // Store price and available free opportunities
        int[][] arr = new int[n][2];

        for(int i=0;i<n;i++){
            int factor = items[i][0];

            arr[i][0] = items[i][1];
            arr[i][1] = count[factor] - 1;
        }

        Arrays.sort(arr, (a,b) -> Integer.compare(a[0], b[0]));

        long remaining = budget;
        long ans = 0;

        // Buy bonus-generating copies first
        for(int i=0;i<n;i++){
            int price = arr[i][0];
            int free = arr[i][1];

            if(price >= 2L * minPrice)
                break;

            long take = Math.min((long)free, remaining / price);

            ans += 2 * take;
            remaining -= take * price;
        }

        // Buy normal copies using remaining budget
        ans += remaining / minPrice;

        return (int)ans;
	}
}

// TLE
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n+1];

        // Count frequency of each factor
        for(int i=0;i<n;i++){
            freq[items[i][0]]++;
        }

        // Find minimum price
        int minPrice = Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            minPrice = Math.min(minPrice, items[i][1]);
        }

        // Calculate number of free item types
        int[][] arr = new int[n][2];

        for(int i=0;i<n;i++){
            int factor = items[i][0];

            int count = 0;

            for(int j=factor;j<=n;j+=factor){
                count += freq[j];
            }

            // Exclude the item itself
            count--;

            arr[i][0] = items[i][1];
            arr[i][1] = count;
        }

        // Sort by price
        Arrays.sort(arr, (a,b) -> Integer.compare(a[0], b[0]));

        long remaining = budget;
        long bonus = 0;

        // Purchase beneficial bonus-generating items
        for(int i=0;i<n;i++){
            int price = arr[i][0];
            int free = arr[i][1];

            // No benefit in purchasing these bonus opportunities
            if(price >= 2L * minPrice)
                break;

            // Maximum copies we can purchase
            long take = Math.min((long)free, remaining / price);

            bonus += take;
            remaining -= take * price;
        }

        // Spend remaining budget on cheapest item
        long ans = 2 * bonus + remaining / minPrice;

        return (int)ans;
	}
}