class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int maxarea = 0;
        int n = heights.length;
        for(int i = 0; i <= heights.length; i++){
        while(!st.isEmpty() &&  (i == n || heights[st.peek()] >= heights[i])){
            int height = heights[st.pop()];
            int right = i;
            int left = st.isEmpty() ? -1 : st.peek();
            int width = right - left - 1;
            maxarea = Math.max(maxarea,width * height);
        }
        if(i < n){
            st.push(i);
        }
        }
         return maxarea;
    }
}
